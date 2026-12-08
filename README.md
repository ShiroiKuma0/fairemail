<div align="center">

<img src="app/src/main/res/mipmap-xxxhdpi/ic_launcher_round.png" width="120" alt="白い熊 FairEmail icon" />

# 白い熊 FairEmail

**A black-and-yellow FairEmail, tuned for the Huawei Mate XT tri-fold.**

A fork of [FairEmail](https://github.com/M66B/FairEmail) with **major additions**: a fully customisable black/yellow theme in which every colour is one of 180 settable roles, an app language picker with flags, a complete Japanese translation of the fork, per-role custom fonts and weights, a dedicated 白い熊 FairEmail UI page with one-tap export/import of everything including the mail store, a headless automation export plus a signature-pinned data door that lets a backup app take this app away with its mail, a whole-folder fetch with a live progress meter and a stop button, a folded two-line message subject, and every Pro feature unlocked.

Installs **side-by-side** with the official FairEmail (app id `shiroikuma.fairemail`).

**📥 Latest release: [`1.2343+002`](https://github.com/ShiroiKuma0/shiroikuma-fairemail/releases/latest)** — [all releases & APK downloads »](https://github.com/ShiroiKuma0/shiroikuma-fairemail/releases)

</div>

---

## 🎨 Custom black-and-yellow theme: 180 colour roles that reach everything

A new **Custom** theme — yellow text on a pure-black background — in which **every item has a colour role of its own: 180 roles in 22 sections**, from the background and the accent down to the dot of a switch that is off, the frame of a dialog and the text of a toast — and **each group of screens has its own set**, so the settings can be coloured apart from the message list. FairEmail's own screens are not rewritten; the theme lays the colours you set over the app's resources as each screen opens, so layouts, icons and shapes all follow (Android 11 and later). A role you have not touched follows its foundation colour, so two taps restyle the app and the rest fine-tune it.

---

## 🔤 Per-role custom fonts and weights

Pick a font file and a forced weight **independently for eight roles** — a Default that cascades to the rest, plus the message-list sender, subject and preview, the message-view subject, sender and body, and the app top-bar title. Weight is a real CSS 100–900 forced through `Typeface.create`, and unread rows get an automatic weight boost so they stay heavier than read mail. Empty roles fall back to the Default font, so one pick can restyle everything.

---

## 📦 One page for everything: 白い熊 FairEmail UI

A dedicated settings page — reachable by **long-pressing either toolbar hamburger**, left or right — gathers the whole fork. It is a **folding page with an index of chips on top**: one chip per section, each with its icon in a colour that says what the section is about; a tap jumps there, **a long-press drags the chip and the sections reorder to match**. Every section folds, and the page remembers what was open. The first section is the **app language**, with 日本語 and English pinned and a short list of well-translated languages with their flags. Then comes a **Kōjiki-style export/import of every settable item**: pick an export directory once and the page always greets you with your latest export; the panel exports and imports by category (accounts and identities, rules, contacts, local emails, templates, searches, notification channels, app settings, UI customization) and closes its whole chain in one tap on success. It replaces the stock Backup tab outright.

A backup is **one ZIP**, `shiroikuma-fairemail_<timestamp>.zip`, and inside it the export is still **stock-format JSON that even carries the font binaries** — so an unzipped backup remains importable by the official FairEmail, and the importer takes the ZIP, an older bare-JSON export, or a stock upstream backup alike. Ticking **local emails** (off by default, since a mail store can run to gigabytes) folds the whole message store into that same single file: bodies, raw MIME where it was downloaded, and every attachment payload. Restores match by account UUID and folder name, so mail lands on accounts that already exist, and a message already present is skipped rather than duplicated.

---

## 🤖 Headless automation export

The app answers an **intent contract** shared by 白い熊's sister apps, so one automation task can back the whole family up in a single run. An exported receiver takes `EXPORT_STATE`, `LIST_CATEGORIES` and `CANCEL_EXPORT`, runs the export with no Activity and no interaction, streams **progress with real counts** (`メール 1234/8942`, never a percentage), and replies with the path it wrote, the true byte length, a human-readable size and the category count. The category list states **which items start ticked**, so the caller's picker — redrawn from that reply every time — proposes what this app recommends rather than its whole footprint, and an export that names no items takes exactly that set. The **Automation export** switch ships **on**, so the app is on the batch out of the box; an authorization token is an optional extra you can ask callers for rather than the gate, and one sent when it is not required is ignored rather than refused.

A long export can be **called off from where it was started**: the cancel flips a flag the export tests at entry, account, message and block boundaries, so it unwinds at the next one instead of being torn down mid-write. Every backup, headless or from the panel, is written to `<name>.part` and renamed only once the archive is closed and complete — so a cancelled or failed export leaves the backup directory **exactly as it found it**, with no short archive to be mistaken for the latest good one.

---

## 🔐 A data door that survives a wiped phone

A second, separate surface lets a backup app take this app away **with its mail** and put it back on a clean phone. It is a `ContentProvider` rather than another broadcast, for one reason: a broadcast cannot tell you who sent it, and the caller is the party that names where the archive goes. Here the framework supplies the identity and it is checked three ways — an **exact package name** and never a prefix, the **uid the kernel reports**, and a **pinned signing certificate** — because a package name absent from a device is a name anyone can take, and a freshly wiped phone is exactly such a device.

The archive never crosses the call. The caller opens its own destination and passes a **file descriptor**; this app writes bytes into it and nothing else, so the backup app can rename, encrypt and checksum a file it owns from start to finish. The work runs in a foreground service with a wakelock, because a backgrounded app writing for minutes is frozen mid-stream on EMUI and would hand back a truncated archive underneath a success reply — the one failure indistinguishable from a good backup until the day you need it. Restore is **only** here and has no intent, because an import overwrites every account and every message.

The header the door answers with says plainly what a backup holds — including that the accounts category carries every account and identity password, and for an OAuth account the live token, in the clear — so you know which before you choose rather than after.

**A restore returns everything the archive holds.** Naming no categories means the whole archive, never a default set: the choice was already made when the backup was written, and re-applying a size preference at restore time is how a restore comes back quietly short. Mail bodies and attachments are **separate categories, both on by default**, so the weight can be left out without leaving the mail out — on a real backup the 1,088 bodies came to 45.0 MB and the 286 attachments to 46.3 MB. An attachment is only marked present once its payload has actually landed on disk; anything left behind is fetched from the server the first time you open it, rather than sitting there as a file the app thinks it has.

**A restore counts out loud, from the first byte to the last.** The transfer reports the bytes as they arrive, and the restore that follows keeps counting rather than falling silent at the point where the longer half of the work begins: one step per category, a line per account, and the mail store counted message by message — first as the index is read, then as each payload lands. Real numbers throughout, never a percentage, and never an invented total: where a length genuinely cannot be known — a descriptor that may be a pipe, an index read as a stream — the count climbs against no denominator rather than against a guess.

---

## 📥 Fetch an entire folder — and watch it happen

Stock FairEmail keeps only recent mail on the device and hides the way to get the rest behind an empty months field. Here **Fetch more/all messages** has an **Entire folder** box and an **Include subfolders (N)** box, so one tap pulls a whole folder tree onto the phone. While it runs, the folder row shows the stage and a live count — *Headers 1,240 / 18,532*, then the message texts — over a progress bar with a bordered **■ Stop** button, mirrored by an ongoing notification. Stop ends the run at the next batch of twenty, keeps everything already fetched, and halts every folder started with it.

---

## 📐 Folded two-line subject for the Mate XT

On the narrow folded-portrait state of the tri-fold, an optional mode lets the message-list subject wrap to **two lines with the received date riding the end of line two**, instead of clipping the subject to a single line. The break is measured at bind time (Android has no text float), so short subjects stay on one line and long ones reflow cleanly with the date tucked bottom-right.

---

## 🖤 Black-and-yellow, everywhere

The theme is carried all the way into the floating and chrome surfaces that usually stay grey: **dialogs and popup menus, dropdown spinners, snackbars, and push buttons** all become black with a yellow border, the navigation **drawer gets a yellow edge without dimming the content**, compose-field hints and separators are made legible and tunable, and the launcher wears a custom **black-and-yellow line-traced envelope** icon. Settings get the same treatment where it earns its keep: the app-language picker is lifted out of the middle of the Miscellaneous card into a **bordered accent panel at the top of the tab**, the one setting that page is usually opened for.

---

## 👆 Menus that show what can be pressed

Stock menus are columns of plain text, where an action looks no different from a label. Here every action row is an **outlined pill spanning the menu, with its icon inside and a › when it opens something**; destructive actions take the warning colour, checkable rows carry the theme's **outlined switch instead of a checkbox**, and the groups are parted by a line you can actually see. It reaches every long-press menu, submenu and toolbar ⋮ menu, and a long menu **uses the height of the screen before it scrolls**.

---

## 💊 Every button a pill, every icon a colour

Stock dialogs end in two bare words, and stock menus show a column of icons all in one colour. Here **every dialog and push button is an outlined pill, never filled** — the confirming button thick and bold, the others thin — and a dialog that deletes something wears a **red pill** on the button that does it. **Menu icons are coloured by what the row does**: green to synchronize and connect, blue for messages, light blue for contacts, orange to copy, move and share, rose to hide and mute, red to delete. The navigation menu follows, and all the colours are settable.

The same hand reaches the rest: **switches are outlined pills with a dot**, floating buttons are rings, toasts and long-press hints are framed panels, and on the settings tabs every switch, button and dropdown label carries an icon coloured by what it does. **Every string the fork adds is translated into Japanese.**

---

## 🧩 Side-by-side, with every Pro feature unlocked

The app id is renamed to `shiroikuma.fairemail` so it coexists with the official build, and it shows as **白い熊 FairEmail** on the home screen. Every Pro feature is unlocked unconditionally — the paid activation gate is removed at the source rather than worked around — and the purchase pitch is stripped from the Pro-features screen, leaving only the activated status and an export-settings shortcut. The fork is versioned as `1.<upstream>+<fork>`, with the fork build number zero padded to three digits (e.g. `1.2338+001`) so builds sort in build order, and the update check is taught to ignore the `+<fork>` suffix so it never falsely flags an "update" back to stock.

---

## Built on FairEmail

A fork of [FairEmail](https://github.com/M66B/FairEmail) by M66B (app id `shiroikuma.fairemail`, so it coexists with the official build). FairEmail is a fully featured, privacy-oriented, open-source email client; all of its mail handling, security and privacy work is upstream's. This fork only layers personal theming, typography and tri-fold ergonomics on top. The code remains under the **GPLv3**.

## Building

```bash
git clone https://github.com/ShiroiKuma0/shiroikuma-fairemail.git
cd fairemail
git checkout custom

export JAVA_HOME=/usr/lib/jvm/java-21-openjdk-amd64
export ANDROID_HOME=$HOME/android-sdk ANDROID_SDK_ROOT=$HOME/android-sdk
./gradlew :app:assembleGithubRelease
```

The signed release build needs a `keystore.properties` at the repo root pointing at your own keystore; the unsigned APK lands in `app/build/outputs/apk/github/release/`.
