#!/usr/bin/env python3
"""Generates the colour roles of the Custom theme from the one table below.

Writes, relative to the repository root:

  app/src/main/java/eu/faircode/email/SkRoleTable.java   the role table
  app/src/main/res/values/colors_custom.xml              one colour resource per role
  app/src/main/res/values/strings_sk_roles.xml           English labels
  app/src/main/res/values-ja-rJP/strings_sk_roles.xml    Japanese labels

Run it after every change of the table:  python3 tools/shiroikuma/gen_roles.py

A role's default is a literal ("#RRGGBB" or "#AARRGGBB") or "=other_key": the
role then follows that other role until it is set by itself. The two primaries
are written once, here. The colour resources hold each role's computed default
and live in the default values/ only: a qualified copy would beat the values the
run-time loader lays over them.
"""
import os
import re
import shutil
import sys

YELLOW = "#FFFF00"
BLACK = "#000000"

# key, English, Japanese, icon drawable, section-icon colour role
SECTIONS = [
    ("foundation", "Foundation", "基本", "twotone_palette_24", "section_base"),
    ("buttons", "Buttons", "ボタン", "twotone_smart_button_24", "section_controls"),
    ("text", "Text", "テキスト", "twotone_text_format_24", "section_words"),
    ("bars", "Bars", "バー", "twotone_horizontal_rule_24", "section_frame"),
    ("dialogs", "Dialogs", "ダイアログ", "twotone_question_answer_24", "section_reach"),
    ("switches", "Switches", "スイッチ", "twotone_toggle_on_24", "section_controls"),
    ("lists", "Lists", "リスト", "twotone_list_24", "section_frame"),
    ("menus", "Menus", "メニュー", "twotone_more_24", "section_reach"),
    ("marks", "Check boxes and radio buttons", "チェックボックスとラジオボタン", "twotone_checklist_24", "section_controls"),
    ("fields", "Text fields", "入力欄", "twotone_edit_24", "section_words"),
    ("status", "Status marks", "状態の表示", "twotone_verified_24", "section_base"),
    ("toasts", "Toasts and hints", "トーストとヒント", "twotone_bolt_24", "section_flash"),
    ("page", "This page", "このページ", "twotone_article_24", "section_base"),
]

# section, key, default, English, Japanese
ROLES = [
    ("foundation", "background", BLACK, "Background", "背景"),
    ("foundation", "accent", YELLOW, "Accent", "アクセント"),
    ("foundation", "separator", "#665C00", "Separator lines", "区切り線"),
    ("foundation", "card_background", "=background", "Card background", "カードの背景"),
    ("foundation", "icon", "=text_primary", "Icons", "アイコン"),
    ("foundation", "ripple", "#4DFFFF00", "Press highlight", "押したときの強調"),
    ("foundation", "thumb", "#555555", "Scroll thumb", "スクロールのつまみ"),

    ("buttons", "button_frame", "=accent", "Button frame", "ボタンの枠"),
    ("buttons", "button_text", "=text_primary", "Button text", "ボタンの文字"),
    ("buttons", "button_main_frame", "=accent", "Main button frame", "主ボタンの枠"),
    ("buttons", "button_main_text", "=accent", "Main button text", "主ボタンの文字"),
    ("buttons", "button_delete", "=menu_delete", "Deleting button", "削除ボタン"),
    ("buttons", "button_ground", "=background", "Button ground", "ボタンの地"),
    ("buttons", "fab_frame", "=accent", "Floating button ring", "フローティングボタンの輪"),
    ("buttons", "fab_background", BLACK, "Floating button ground", "フローティングボタンの地"),
    ("buttons", "fab_foreground", "=accent", "Floating button icon", "フローティングボタンのアイコン"),

    ("text", "text_primary", YELLOW, "Primary text", "主な文字"),
    ("text", "text_secondary", "=text_primary", "Secondary text", "補助の文字"),
    ("text", "text_tertiary", "=text_primary", "Tertiary text", "第三の文字"),
    ("text", "hint", "#9A9000", "Hint text", "ヒントの文字"),
    ("text", "link", "#FFC107", "Links", "リンク"),
    ("text", "note", "#C8C800", "Explanations", "説明文"),
    ("text", "info_foreground", "=text_primary", "Info box text", "情報枠の文字"),
    ("text", "info_background", "#332E00", "Info box ground", "情報枠の地"),

    ("bars", "top_bar_background", "=background", "Top bar ground", "上部バーの地"),
    ("bars", "top_bar_text", "=text_primary", "Top bar text", "上部バーの文字"),
    ("bars", "top_bar_icons", "=text_primary", "Top bar icons", "上部バーのアイコン"),
    ("bars", "toolbar_border", "=accent", "Top bar border", "上部バーの境界線"),
    ("bars", "status_bar_background", "=background", "Status bar ground", "ステータスバーの地"),
    ("bars", "action_background", "=background", "Bottom bar ground", "下部バーの地"),
    ("bars", "bottom_action_icons", "=text_primary", "Bottom bar icons", "下部バーのアイコン"),
    ("bars", "bottom_action_icons_disabled", "#332E00", "Bottom bar icons, disabled", "下部バーのアイコン（無効）"),
    ("bars", "snackbar_ground", "=background", "Message bar ground", "メッセージバーの地"),
    ("bars", "snackbar_frame", "=accent", "Message bar frame", "メッセージバーの枠"),
    ("bars", "snackbar_text", "=text_primary", "Message bar text", "メッセージバーの文字"),
    ("bars", "snackbar_action", "=accent", "Message bar action", "メッセージバーの操作"),

    ("dialogs", "dialog_ground", "=background", "Dialog ground", "ダイアログの地"),
    ("dialogs", "dialog_frame", "=accent", "Dialog frame", "ダイアログの枠"),
    ("dialogs", "dialog_title", "=text_primary", "Dialog title", "ダイアログの題"),
    ("dialogs", "dialog_text", "=text_primary", "Dialog text", "ダイアログの文字"),
    ("dialogs", "dialog_list_item", "=text_primary", "Dialog list entries", "ダイアログのリスト項目"),
    ("dialogs", "dialog_button_frame", "=button_frame", "Dialog button frame", "ダイアログのボタンの枠"),
    ("dialogs", "dialog_button_text", "=accent", "Dialog button text", "ダイアログのボタンの文字"),

    ("switches", "switch_on_track", "=accent", "Switch on: outline", "スイッチ（オン）の輪郭"),
    ("switches", "switch_on_dot", "=switch_on_track", "Switch on: dot", "スイッチ（オン）の点"),
    ("switches", "switch_off_track", "#8C8C00", "Switch off: outline", "スイッチ（オフ）の輪郭"),
    ("switches", "switch_off_dot", "=switch_off_track", "Switch off: dot", "スイッチ（オフ）の点"),

    ("lists", "read", "=text_primary", "Read messages", "既読のメッセージ"),
    ("lists", "unread", "=text_primary", "Unread messages", "未読のメッセージ"),
    ("lists", "sender", "=text_primary", "Sender", "差出人"),
    ("lists", "highlight", "#7FFFE000", "Highlight", "強調表示"),
    ("lists", "bookmark", "=accent", "Bookmark", "しおり"),
    ("lists", "badge", "#F44336", "Count badge", "件数バッジ"),
    ("lists", "drawer_background", "=background", "Navigation menu ground", "ナビゲーションメニューの地"),
    ("lists", "drawer_text", "=text_primary", "Navigation menu text", "ナビゲーションメニューの文字"),
    ("lists", "drawer_frame", "=accent", "Navigation menu border", "ナビゲーションメニューの境界線"),

    ("menus", "menu_ground", "=background", "Menu ground", "メニューの地"),
    ("menus", "menu_frame", "=accent", "Menu frame", "メニューの枠"),
    ("menus", "menu_row_frame", "=accent", "Menu row frame", "メニュー項目の枠"),
    ("menus", "menu_label", "=text_primary", "Menu label", "メニューの文字"),
    ("menus", "menu_divider", "#B3B300", "Menu divider", "メニューの区切り線"),
    ("menus", "menu_view", "=accent", "Icon: view, open, settings", "アイコン：表示・開く・設定"),
    ("menus", "menu_connect", "#00A550", "Icon: connect, synchronize", "アイコン：接続・同期"),
    ("menus", "menu_message", "#0066FF", "Icon: write, reply", "アイコン：作成・返信"),
    ("menus", "menu_contact", "#00B0FF", "Icon: contact", "アイコン：連絡先"),
    ("menus", "menu_share", "#FF8000", "Icon: copy, share, export", "アイコン：コピー・共有・エクスポート"),
    ("menus", "menu_block", "#FF3D7F", "Icon: block, mute", "アイコン：ブロック・ミュート"),
    ("menus", "menu_delete", "#FF0000", "Icon: delete", "アイコン：削除"),

    ("marks", "check_on", "=accent", "Check box, ticked", "チェックボックス（選択）"),
    ("marks", "check_off", "=switch_off_track", "Check box, empty", "チェックボックス（未選択）"),
    ("marks", "radio_on", "=accent", "Radio button, chosen", "ラジオボタン（選択）"),
    ("marks", "radio_off", "=switch_off_track", "Radio button, empty", "ラジオボタン（未選択）"),

    ("fields", "field_text", "=text_primary", "Typed text", "入力した文字"),
    ("fields", "field_active", "=accent", "Active field and cursor", "入力中の欄とカーソル"),
    ("fields", "field_selection", "#66FFFF00", "Selected text", "選択した文字"),

    ("status", "warning", "#FF8000", "Warning", "警告"),
    ("status", "error", "#FF0000", "Error", "エラー"),
    ("status", "encrypt", "#00A550", "Encrypted", "暗号化"),
    ("status", "verified", "#00A550", "Verified", "検証済み"),
    ("status", "accept", "#00A550", "Accept", "承諾"),
    ("status", "decline", "#FF0000", "Decline", "辞退"),

    ("toasts", "toast_ground", "=background", "Toast ground", "トーストの地"),
    ("toasts", "toast_frame", "=accent", "Toast frame", "トーストの枠"),
    ("toasts", "toast_text", "=text_primary", "Toast text", "トーストの文字"),

    ("page", "page_heading", "=accent", "Section headings", "セクションの見出し"),
    ("page", "chip_frame", "=accent", "Index chip frame", "索引チップの枠"),
    ("page", "chip_text", "=text_primary", "Index chip text", "索引チップの文字"),
    ("page", "section_base", "=accent", "Section icon: the base", "セクションアイコン：基本"),
    ("page", "section_controls", "#00A550", "Section icon: controls", "セクションアイコン：操作部品"),
    ("page", "section_words", "#00B0FF", "Section icon: words", "セクションアイコン：言葉"),
    ("page", "section_frame", "#0066FF", "Section icon: the frame", "セクションアイコン：枠組み"),
    ("page", "section_reach", "#FF8000", "Section icon: reaching out", "セクションアイコン：外とのやりとり"),
    ("page", "section_warning", "#FF0000", "Section icon: warning", "セクションアイコン：警告"),
    ("page", "section_flash", "#FF3D7F", "Section icon: a brief flash", "セクションアイコン：一瞬の表示"),
]


# --- Item roles: one role per group of screens and colour attribute ---
#
# Upstream layouts name a colour attribute ("?attr/colorWarning"), and one
# attribute would be one role for the whole app. So that the screens can be
# coloured apart, each group of screens gets an attribute of its own per colour
# attribute its layouts use: "?attr/skc_<area>_<attribute>". The build rewrites
# a COPY of the layouts to name those (--rewrite, run by the Gradle task
# skItemRoles); the sources stay as upstream wrote them. Two generated theme
# overlays give the new attributes their meaning: under the Custom theme each
# points at an item role, which follows the role of the original attribute
# until it is set; under every other theme each is an alias of the original
# attribute, so those themes look as before.

# key, English, Japanese, icon, section-icon colour role
AREAS = [
    ("messages", "Screens: messages", "画面：メッセージ", "twotone_mail_24", "section_frame"),
    ("compose", "Screens: writing a message", "画面：メッセージの作成", "twotone_edit_24", "section_words"),
    ("accounts", "Screens: accounts and folders", "画面：アカウントとフォルダー", "twotone_account_circle_24", "section_base"),
    ("setup", "Screens: set-up", "画面：セットアップ", "twotone_build_24", "section_controls"),
    ("navigation", "Screens: main window and navigation", "画面：メイン画面とナビゲーション", "twotone_list_alt_24", "section_frame"),
    ("dialog", "Screens: dialogs", "画面：ダイアログ", "twotone_feedback_24", "section_reach"),
    ("settings", "Screens: settings", "画面：設定", "twotone_settings_24", "section_base"),
    ("tools", "Screens: rules, templates, contacts, logs", "画面：ルール・テンプレート・連絡先・ログ", "twotone_filter_alt_24", "section_controls"),
    ("other", "Screens: everything else", "画面：その他", "twotone_extension_24", "section_frame"),
]

# Layouts another process inflates, with the theme of the manifest and no
# overlay: they keep the attributes of upstream
SKIP = re.compile(r"^(widget|item_widget|notification|toast)")


def area_of(name):
    if "compose" in name:
        return "compose"
    if name.startswith(("item_message", "fragment_messages", "fragment_message", "include_message")):
        return "messages"
    if name.startswith("fragment_options"):
        return "settings"
    if name.startswith("dialog_"):
        return "dialog"
    if name.startswith(("item_nav", "activity_", "include_nav")):
        return "navigation"
    if name.startswith(("item_account", "fragment_accounts", "item_folder", "fragment_folder",
                        "item_identity", "fragment_identities")):
        return "accounts"
    if name.startswith(("fragment_setup", "fragment_account", "fragment_identity", "fragment_pop",
                        "fragment_oauth", "fragment_gmail", "fragment_quick", "include_setup")):
        return "setup"
    if any(t in name for t in ("rule", "answer", "contact", "operation", "log", "certificate")):
        return "tools"
    return "other"


REF = re.compile(r'"\?(android:)?attr/([A-Za-z]+)"')


def theme_map(root):
    """attribute (with its android: prefix) -> role key, from AppThemeCustom."""
    text = open(os.path.join(root, "app/src/main/res/values/styles.xml"), encoding="utf-8").read()
    block = re.search(r'<style name="AppThemeCustom".*?</style>', text, re.S).group(0)
    by_res = {res(r[1]): r[1] for r in ROLES}
    out = {}
    for name, target in re.findall(r'<item name="([A-Za-z:]+)">@color/(customColor[A-Za-z]+)</item>', block):
        if target in by_res:
            out[name] = by_res[target]
    return out


def layout_dirs(resdir):
    return sorted(d for d in os.listdir(resdir) if d == "layout" or d.startswith("layout-"))


def attr_name(area, android, name):
    return "skc_%s_%s%s" % (area, "a_" if android else "", name)


def scan(root):
    """Every (area, android?, attribute) the layouts use, with its base role."""
    mapping = theme_map(root)
    resdir = os.path.join(root, "app/src/main/res")
    found = {}
    for d in layout_dirs(resdir):
        for f in sorted(os.listdir(os.path.join(resdir, d))):
            if not f.endswith(".xml") or SKIP.match(f):
                continue
            text = open(os.path.join(resdir, d, f), encoding="utf-8").read()
            for android, name in REF.findall(text):
                full = (android or "") + name
                if full in mapping:
                    found[(area_of(f[:-4]), bool(android), name)] = mapping[full]
    return found


def rewrite(root, out):
    """Copies the resources to out/res with the layouts naming the item attributes."""
    mapping = theme_map(root)
    src = os.path.join(root, "app/src/main/res")
    dst = os.path.join(out, "res")
    if os.path.isdir(dst):
        shutil.rmtree(dst)
    shutil.copytree(src, dst)
    count = 0
    for d in layout_dirs(dst):
        for f in sorted(os.listdir(os.path.join(dst, d))):
            if not f.endswith(".xml") or SKIP.match(f):
                continue
            path = os.path.join(dst, d, f)
            text = open(path, encoding="utf-8").read()
            area = area_of(f[:-4])

            def repl(m):
                full = (m.group(1) or "") + m.group(2)
                if full not in mapping:
                    return m.group(0)
                return '"?attr/%s"' % attr_name(area, bool(m.group(1)), m.group(2))

            new, n = REF.subn(repl, text)
            if new != text:
                count += n
                with open(path, "w", encoding="utf-8") as fh:
                    fh.write(new)
    print("rewrote the layouts into %s" % dst)


def camel(key):
    return "".join(p[:1].upper() + p[1:] for p in key.split("_"))


def res(key):
    return "customColor" + camel(key)


def esc(text):
    return text.replace("&", "&amp;").replace("<", "&lt;").replace("'", "\\'")


def main():
    root = os.path.dirname(os.path.dirname(os.path.dirname(os.path.abspath(__file__))))
    if len(sys.argv) == 3 and sys.argv[1] == "--rewrite":
        return rewrite(root, sys.argv[2])

    # The item roles join the table: a section per group of screens, before
    # the section of the page itself
    items = scan(root)
    base = {r[1]: r for r in ROLES}
    at = [s[0] for s in SECTIONS].index("page")
    for i, a in enumerate(AREAS):
        SECTIONS.insert(at + i, ("i_" + a[0], a[1], a[2], a[3], a[4]))
    item_attrs = []
    for area in [a[0] for a in AREAS]:
        for (ar, android, name), role in sorted(items.items()):
            if ar != area:
                continue
            key = "i_%s_%s%s" % (area, "a_" if android else "", re.sub(r"(?<!^)([A-Z])", r"_\1", name).lower())
            ROLES.append(("i_" + area, key, "=" + role, base[role][3], base[role][4]))
            item_attrs.append((attr_name(area, android, name), key, ("android:" if android else "") + name))
    by_key = {r[1]: r for r in ROLES}
    assert len(by_key) == len(ROLES), "duplicate role key"
    sections = {s[0] for s in SECTIONS}

    def literal(key, depth=0):
        assert depth < 16, "cycle at " + key
        d = by_key[key][2]
        return literal(d[1:], depth + 1) if d.startswith("=") else d

    for section, key, default, en, ja in ROLES:
        assert section in sections, section
        if default.startswith("="):
            assert default[1:] in by_key, default
    for s in SECTIONS:
        assert s[4] in by_key, s[4]

    def argb(lit):
        h = lit[1:]
        if len(h) == 6:
            h = "FF" + h
        return "0x" + h.upper()

    java = ["package eu.faircode.email;", "",
            "// GENERATED by tools/shiroikuma/gen_roles.py - do not edit by hand.", "",
            "final class SkRoleTable {",
            "    private SkRoleTable() {",
            "    }", "",
            "    static final CustomThemeColors.Section[] SECTIONS = new CustomThemeColors.Section[]{"]
    for key, en, ja, icon, colour in SECTIONS:
        java.append('            new CustomThemeColors.Section("%s", R.string.sk_sec_%s, R.drawable.%s, R.color.%s),'
                    % (key, key, icon, res(colour)))
    java += ["    };", "",
             "    static final CustomThemeColors.Entry[] ROLES = new CustomThemeColors.Entry[]{"]
    for section, key, default, en, ja in ROLES:
        parent = "R.color." + res(default[1:]) if default.startswith("=") else "0"
        java.append('            new CustomThemeColors.Entry("%s", "custom_color_%s", R.string.sk_role_%s, R.color.%s, %s, %s),'
                    % (section, key, key, res(key), parent, argb(literal(key))))
    java += ["    };", "}", ""]

    colors = ['<?xml version="1.0" encoding="utf-8"?>',
              "<!-- GENERATED by tools/shiroikuma/gen_roles.py - do not edit by hand.",
              "     One colour resource per role of the Custom theme, holding the role's",
              "     computed default. The values the user sets are laid over these at run",
              "     time. Keep this file in the default values/ only. -->",
              "<resources>"]
    for section, key, default, en, ja in ROLES:
        colors.append('    <color name="%s">%s</color>' % (res(key), literal(key)))
    colors += ["</resources>", ""]

    def strings(index):
        out = ['<?xml version="1.0" encoding="utf-8"?>',
               "<!-- GENERATED by tools/shiroikuma/gen_roles.py - do not edit by hand. -->",
               "<resources>"]
        for s in SECTIONS:
            out.append('    <string name="sk_sec_%s">%s</string>' % (s[0], esc(s[1 + index])))
        for r in ROLES:
            out.append('    <string name="sk_role_%s">%s</string>' % (r[1], esc(r[3 + index])))
        out += ["</resources>", ""]
        return out

    overlay = ['<?xml version="1.0" encoding="utf-8"?>',
               "<!-- GENERATED by tools/shiroikuma/gen_roles.py - do not edit by hand.",
               "     The colour attributes of the groups of screens, and the two overlays",
               "     that give them their meaning: SkItemRoles under the Custom theme,",
               "     SkItemAliases under every other one. Applied in code to every theme. -->",
               "<resources>"]
    for attr, key, orig in item_attrs:
        overlay.append('    <attr name="%s" format="reference|color" />' % attr)
    overlay.append('    <style name="SkItemRoles">')
    for attr, key, orig in item_attrs:
        overlay.append('        <item name="%s">@color/%s</item>' % (attr, res(key)))
    overlay.append("    </style>")
    overlay.append('    <style name="SkItemAliases">')
    for attr, key, orig in item_attrs:
        overlay.append('        <item name="%s">?%s</item>' % (attr, orig.replace("android:", "android:attr/") if orig.startswith("android:") else "attr/" + orig))
    overlay += ["    </style>", "</resources>", ""]

    files = {
        "app/src/main/res/values/sk_items.xml": overlay,
        "app/src/main/java/eu/faircode/email/SkRoleTable.java": java,
        "app/src/main/res/values/colors_custom.xml": colors,
        "app/src/main/res/values/strings_sk_roles.xml": strings(0),
        "app/src/main/res/values-ja-rJP/strings_sk_roles.xml": strings(1),
    }
    for path, lines in files.items():
        with open(os.path.join(root, path), "w", encoding="utf-8") as f:
            f.write("\n".join(lines))
    print("%d roles in %d sections" % (len(ROLES), len(SECTIONS)))


if __name__ == "__main__":
    sys.exit(main())
