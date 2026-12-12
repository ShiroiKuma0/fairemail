#!/usr/bin/env bash
# shiroikuma fork: raise the build counter and the version code, build the
# signed github release, verify it and copy it to ~/tmp under the name of the
# fork rules. Usage: tools/shiroikuma/build.sh [probe-string]
#   probe-string: a resource name the change added (default subject_lines_narrow)
# The raised numbers in gradle.properties are left for the next commit.
set -euo pipefail

root=$(git rev-parse --show-toplevel)
cd "$root"
probe=${1:-subject_lines_narrow}

export JAVA_HOME=${JAVA_HOME:-/usr/lib/jvm/java-21-openjdk-amd64}
export ANDROID_HOME=${ANDROID_HOME:-$HOME/android-sdk}
export ANDROID_SDK_ROOT=${ANDROID_SDK_ROOT:-$ANDROID_HOME}

props=gradle.properties
build=$(sed -n 's/^BUILD_NUMBER=//p' "$props")
code=$(sed -n 's/^FORK_VERSION_CODE=//p' "$props")
[[ $build =~ ^[0-9]+$ && $code =~ ^[0-9]+$ ]] || { echo "BUILD_NUMBER or FORK_VERSION_CODE missing in $props" >&2; exit 1; }
# SK_FIRST_BUILD=1: first build on a new base, keep the counter (already +000).
[[ ${SK_FIRST_BUILD:-0} == 1 ]] || build=$((build + 1))
code=$((code + 1))
upstream=$(sed -n 's/^def getVersionCode = { -> return \([0-9]*\) }$/\1/p' app/build.gradle)
[[ -n $upstream ]] || { echo "getVersionCode not found in app/build.gradle" >&2; exit 1; }
version=$(printf '1.%s+%03d' "$upstream" "$build")
target=~/tmp/shiroikuma-fairemail_${version}_arm64-v8a.apk
[[ ! -e $target ]] || { echo "$target exists already; never overwrite a build" >&2; exit 1; }

sed -i "s/^BUILD_NUMBER=.*/BUILD_NUMBER=$build/; s/^FORK_VERSION_CODE=.*/FORK_VERSION_CODE=$code/" "$props"
echo "Building $version (version code $code)"

log=$(mktemp -t fe-build.XXXXXX)
start=$(date +%s)
./gradlew clean :app:assembleGithubRelease 2>&1 | tee "$log"
if grep -qE 'error:|エラー:|FAILED' "$log"; then
    grep -nE 'error:|エラー:|FAILED' "$log" >&2
    echo "Build failed; log: $log" >&2
    exit 1
fi

apk=app/build/outputs/apk/github/release/FairEmail-v1.${upstream}a-github-release.apk
[[ -f $apk ]] || { echo "$apk missing" >&2; exit 1; }
(( $(stat -c %Y "$apk") >= start )) || { echo "$apk is older than this build" >&2; exit 1; }

aapt2=$(ls "$ANDROID_HOME"/build-tools/*/aapt2 | sort -V | tail -1)
badging=$("$aapt2" dump badging "$apk")
grep -q "package: name='shiroikuma.fairemail' versionCode='$code' versionName='$version'" <<<"$badging" \
    || { echo "badging does not show shiroikuma.fairemail $version ($code):" >&2; head -1 <<<"$badging" >&2; exit 1; }
grep -q "application-label:'白い熊 FairEmail'" <<<"$badging" || { echo "label is not 白い熊 FairEmail" >&2; exit 1; }
n=$(unzip -p "$apk" resources.arsc | strings | grep -c -- "$probe" || true)
(( n > 0 )) || { echo "probe '$probe' not found in resources.arsc" >&2; exit 1; }

mkdir -p ~/tmp
cp "$apk" "$target"
echo "Built and verified: $target"
