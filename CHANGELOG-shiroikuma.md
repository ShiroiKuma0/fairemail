# 白い熊 FairEmail — changelog

Changes this fork adds on top of stock FairEmail, newest first. Each release also lists the FairEmail versions it newly contains. FairEmail’s own complete changelog is `CHANGELOG.md`; the app shows this file above it.

## 1.2344+000 — 2026-12-12

### 白い熊 FairEmail

* Rebased the fork onto upstream FairEmail 1.2344, 31 commits. All fork features are carried over unchanged. Japanese translations added for the three new connection strings

### Upstream FairEmail 1.2344

#### 1.2344 — 2026-12-12

* Added Post Quantum Encryption only option (connection settings tab page)
* Improved original message view scrolling
* Small improvements and minor bug fixes
* Bouncy Castle to [version 1.87](https://www.bouncycastle.org/resources/new-release-bouncy-castle-java-1-87/)
* Updated [Public Suffix List](https://github.com/publicsuffix/list)
* Updated [translations](https://crowdin.com/project/open-source-email)

What this means in the app, beyond upstream’s own lines:

* The FIPS mode switch is now called “Apply TLS restrictions” and carries a warning that enabling it can lead to connection problems
* Search dialog: tapping outside the search box hides its suggestions
* Junk and important handling no longer moves similar messages
* POP3: messages still on the server but unknown locally are safeguarded
* Setup recognises Fastmail custom domain names and Cox.net, which is served by Yahoo

## 1.2343+002 — 2026-12-08

### 白い熊 FairEmail

* The fork’s own changes have a changelog of their own, `CHANGELOG-shiroikuma.md`. The app shows it above FairEmail’s changelog, which is FairEmail’s text again, unchanged

## 1.2343+001 — 2026-12-06

### 白い熊 FairEmail

* Rebased the fork onto upstream FairEmail 1.2343, 9 commits. It **fixes an extra blank line after a block quote**, **disables OAuth for Fastmail** because it is unstable, and updates the Public Suffix List. The option to check sender names is now off by default in the Play Store version only; this build keeps it on
* All fork features are carried over unchanged. No toolchain change

### Upstream FairEmail 1.2343

#### 1.2343 — 2026-12-01

* Fixed a regression
* Small improvements and minor bug fixes
* Updated [Public Suffix List](https://github.com/publicsuffix/list)

## 1.2342+008 — 2026-11-28

### 白い熊 FairEmail

* **Each group of screens has colours of its own.** Until now a colour such as the warning colour or the primary text was one setting for the whole app. The app is now divided into nine groups of screens — messages, writing a message, accounts and folders, set-up, main window and navigation, dialogs, settings, rules / templates / contacts / logs, and everything else — and every colour a group uses is a role of its own: **86 new roles, 180 in all**. They are on the UI page as nine sections named “Screens: …”. Each follows its app-wide colour until you set it, so nothing changes by itself, and the other themes of FairEmail look as before
* What stays app-wide: two views on the same group of screens that use the same colour still share it, and so do the colours inside FairEmail's own shapes and the ones its code looks up. Home-screen widgets keep their own look
* **Long-press hints behave as on stock Android again.** On a view with a long-press action of its own, that action comes first and the hint shows only when the action does not take the long-press; in 1.2342+007 such a view showed no hint at all

## 1.2342+007 — 2026-11-28

### 白い熊 FairEmail

* **Every colour is a role of its own, and a colour you set now reaches the whole app.** The Custom theme had 34 colour roles, and many settings never showed: whatever a screen reads while it is being built ignored them. There are now **94 roles in 13 sections** — Foundation, Buttons, Text, Bars, Dialogs, Switches, Lists, Menus, Check boxes and radio buttons, Text fields, Status marks, Toasts and hints, This page — and the theme lays the colours you set over the app's resources, so layouts, icons and shapes all follow. A role you have not set follows its foundation colour. This needs Android 11 or later; older systems show the defaults. **A colour set in an earlier build that never took effect will take effect now**
* **The UI page is a folding page with an index.** Under an **App settings** pill stands a wrapping index of small chips, one per section, each with its icon in one of seven colours by what the section is about. A tap on a chip opens its section and scrolls to it; **a long-press drags the chip**, the chips reorder under the finger and the sections follow. Every section folds and starts folded; the order and what is open are remembered and travel in the export. Each colour is a row with a swatch and a ↺ while it is set. **Maintenance** resets the section order or all colours
* **App language, with a short list and flags.** The first section of the page opens a picker with 日本語 and English pinned on top and, in a box below, the system default and the **31 other languages that are at least four fifths translated**, each with its flag, country and tag — instead of some seventy locales. The dropdown on the Miscellaneous tab offers the same list
* **The whole fork is in Japanese.** Until now nearly every string the fork had added was shown in English under a Japanese app. All of them are translated, as are 21 strings of FairEmail itself that had no Japanese text
* **Switches are outlined pills with a dot**, never filled: bright with the dot at the right when on, dim with the dot at the left when off. Check boxes and radio buttons keep their shape, in colours of their own
* **Floating buttons are rings** on the background colour instead of filled discs
* **Icons on the settings tabs.** Every switch, every button and the label of every dropdown carries an icon coloured by what the row does. The icon is picked from the name of the row, so some rows show a general one
* **Toasts, the Undo bar and long-press hints** are framed panels in the theme, with colours of their own; the platform's grey hint is replaced
* Dialog title, dialog text, dialog list entries and dialog buttons have roles of their own, and so have the label, the row frame and the divider of a popup menu
* The scroll bar of a long popup menu stands clear of the menu's frame and is slightly fainter, instead of merging with the frame into one thick border
* **Changed defaults:** the floating button (was filled amber), the encrypted, verified and accept marks (now a heavy green), and four menu icon colours — connect a heavy green, message a heavy blue, contact a light blue, block a rose. Colours you set yourself are kept
* The descriptions that stood under each colour of the old picker are gone; the rows carry their labels only
* Builds +002 to +006 were test builds of this work and were not released

## 1.2342+001 — 2026-11-28

### 白い熊 FairEmail

* Rebased the fork onto upstream FairEmail 1.2342, 37 commits. It **fixes S/MIME encrypt-only**, fixes searching on Xiaomi HyperOS 4, and **hardens security**: private files and content can no longer be shared out of the app, AMP messages lose dangerous elements and attributes, the nesting depth of multipart messages is checked, and the Android system backup must be encrypted. It also improves the extraction of inline PGP, fixes two memory leaks, deletes only the calendar files the app made itself, and updates Jsoup to 1.24.1, AndroidX, the Public Suffix List and the translations
* All fork features are carried over unchanged, the flat snackbar pill of 1.2341+003 included. No toolchain change

### Upstream FairEmail 1.2342

#### 1.2342 — 2026-11-26

* Fixed S/MIME encrypt-only
* Fixed searching for Xiaomi HyperOS 4
* Hardened security
* Small improvements and minor bug fixes
* Updated [AndroidX](https://developer.android.com/jetpack/androidx/versions/all-channel)
* Updated [Public Suffix List](https://github.com/publicsuffix/list)
* Updated [translations](https://crowdin.com/project/open-source-email)

## 1.2341+003 — 2026-11-28

### 白い熊 FairEmail

* **The action button of a snackbar is a flat pill.** In the Custom theme the action of a snackbar, such as **Undo** after moving or deleting a message, was drawn as a pill over the full height of the snackbar: nearly a circle, touching the yellow frame of the snackbar above and below. It is now drawn inset from the frame, lower and wider, with room beside its text, so it reads as a button inside the box rather than as part of its border
* The button keeps its full touch height; only the drawn frame became flatter. The change covers every snackbar that carries an action, not only Undo

## 1.2341+002 — 2026-11-26

### 白い熊 FairEmail

* **The device search finds words inside addresses and host names again.** With the search index switched on, a search for a word such as `odorik` returned only the messages where the word stood alone, and missed every message that had it only as part of `kontakt@odorik.cz` or `Odorik.cz`: one result where the mail server found ten. Every hit of the index is checked once more by a whole word filter, and that filter ended a word only at whitespace, while the word breaker in front of it keeps a host name such as `odorik.cz` together as one word. The filter now ends a word at **any character that is not a letter or a digit**, which is the rule the index itself applies, so the two no longer disagree
* A search for several words accepts the same characters between them, so `odorik cz` finds `odorik.cz`
* Partial words still do not match: `odorik` does not find `odoriky`. Searching without the index was not affected and is unchanged
* This is a defect of stock FairEmail, present with the search index on; the fix is the fork's own

## 1.2341+001 — 2026-11-19

### 白い熊 FairEmail

* Rebased the fork onto upstream FairEmail 1.2341, a jump of three releases and 65 commits. **1.2341** improves the detection of Firefox Relay addresses, limits the age of contacts that are deleted, updates the CA certificates and returns core library desugaring to 2.0.4. **1.2340** adds an option to **always show the recipient for sent messages**, **import of Gmail aliases**, support for Firefox Relay, an OpenAI timeout option, a notice for unsolicited server responses and the source message when a move across accounts fails; it also checks PGP meta data, always cleans up raw message files, and **reverts the single-account direct device search** that 1.2338 had added. **1.2339** adds a **rule option to remove stars**, shows the unflag action of a rule, supports `cid:` and `mid:` links (RFC 2392), stops auto-linking `.zip` names, checks the SMTP OAuth2 line length, works around an invalid command on Fastmail, fixes saving an EML from a POP3 account, and updates MiniDNS to 1.1.3 and AndroidX
* The new **Always** switch under the reversed addresses option sits beside the fork's sender italic switch on the display settings; both are there
* Upstream's new **Import aliases** row in the identity menu gets its icon, its › and the contact colour, like every other row of the pill menus
* Fork build number reset to `001` for the new upstream base, so this build reads `1.2341+001` (version code `23410001`)
* No other fork-specific changes this round; the custom theme with its pill buttons, pill menus and coloured menu icons, the colour roles, per-role fonts, the folded two-line subject, the folder fetch with its progress meter and stop button, the UI page with its export/import and headless automation surface, and the unconditional Pro unlock all carry over unchanged

### Upstream FairEmail 1.2339–1.2341

#### 1.2341 — 2026-11-13

* Small improvements and minor bug fixes
* Updated [Public Suffix List](https://github.com/publicsuffix/list)
* Updated [S/MIME root certificates](https://wiki.mozilla.org/CA/Included_Certificates)
* Updated [translations](https://crowdin.com/project/open-source-email)

#### 1.2340 — 2026-11-09

* Fixed all reported issues
* Small improvements and minor bug fixes
* Updated [AndroidX](https://developer.android.com/jetpack/androidx/versions/all-channel)
* Updated [Public Suffix List](https://github.com/publicsuffix/list)
* Updated [translations](https://crowdin.com/project/open-source-email)

#### 1.2339 — 2026-10-24

* Fixed all reported issues
* Small improvements and minor bug fixes
* Added support for [RFC 2392](https://www.rfc-editor.org/info/rfc2392/)
* Updated [MiniDNS](https://github.com/minidns/minidns) to version 1.1.3
* Updated [Public Suffix List](https://github.com/publicsuffix/list)
* Updated [S/MIME root certificates](https://wiki.mozilla.org/CA/Included_Certificates)
* Updated [translations](https://crowdin.com/project/open-source-email)

## 1.2338+011 — 2026-11-19

### 白い熊 FairEmail

* **Dialog buttons are buttons now.** The Cancel and OK of every dialog were bare yellow words. They are **outlined pills**: the confirming button is the main pill, with a thick 3 dp frame and bold text, and every other button a regular pill with a thin 1.25 dp frame. Nothing is ever filled
* **Every push button is a pill.** The buttons in settings, panels and dialog bodies were boxes with slightly rounded corners that filled with dim yellow while pressed. They are the same outlined pill, with a ripple inside it when pressed and a dimmed frame when disabled
* **A dialog that deletes says so on its button.** Where a confirmation carries the warning mark, its confirming button is a **red main pill**: emptying trash or spam, deleting a folder, an account, an identity, a rule or a template, deleting messages permanently, discarding a draft, expunging a folder, deleting all contacts and clearing the blocked senders
* **Menu icons are coloured by what the row does**, so a menu can be read by colour before it is read by word: synchronize, fetch and connect are **green**, message and marking actions **blue**, contact rows **cyan**, copy, move, share and export **orange**, hide, mute and spam **magenta**, delete **red**. Rows that only view or open something keep the yellow. Frame and label of a row stay yellow; the plain toggle rows get the coloured icon too
* **The navigation menu** carries the same icon colours
* **Destructive menu rows are red** instead of the orange of the Warning role, which would have been the same colour as the share icons. Warning icons and texts elsewhere stay orange
* **Six new settable colours**, in a section of their own in the colour picker, **Menu icons**: Synchronize/fetch/connect, Message and marking, Contact, Copy/move/share, Hide/mute/block and Delete. The pills follow the Accent role
* All of the above applies to the **Custom** theme; the other themes are unchanged. Build `1.2338+010` was an intermediate build of the same work, without the red pill, and was not released

## 1.2338+009 — 2026-11-15

### 白い熊 FairEmail

* **Menus show what can be pressed.** In the Custom theme every line of a menu was plain yellow text, so an action looked no different from a label. Every action row is now an **outlined pill spanning the menu**, with its **icon inside at the left** and a **›** at the right when it opens a screen, a dialog, a picker or a submenu. This covers the long-press and popup menus, their submenus and the toolbar ⋮ overflow menus alike
* **Destructive actions stand out.** Delete, empty, expunge and reset rows take the theme's Warning colour for frame, icon and label; a disabled action is dimmed
* **Switches instead of checkboxes.** A checkable menu row stays an unframed line, a compact 36 dp tall, and carries the outlined switch of the theme: a round outline with a solid dot, right and bright when on, left and darker when off
* **Icons throughout.** Menu items that had no icon get one, 183 of them, and items that already had one now show it in the ⋮ overflow menus, in the colour of their row. Menus that draw their icons inside the labels, such as the message and compose menus, keep doing so
* **A visible group divider.** The line between two groups of a menu was a near-invisible grey; it is now a clear darker-yellow line as wide as the pills
* **A long menu no longer scrolls while the screen has room.** A popup menu was only ever given the larger of the room above and the room below the row it was opened from, so the folder menu opened from a row low on the screen scrolled with half the screen free. It is now shifted up by what is missing and uses the height of the screen first
* **The Export / import row on the 白い熊 FairEmail UI page is a button now**: a thick outlined pill with a ›, its status line beneath, instead of a line of text that read as a heading
* All of the above applies to the **Custom** theme; the other themes keep the stock menus. The colours follow the Accent, Warning and Background roles of the colour picker

## 1.2338+002 — 2026-10-02

### 白い熊 FairEmail

* **The rule editor no longer calls rules a pro feature.** Upstream 1.2338 added a "This is a pro feature" notice to the rule editor, hidden only when a real activation has stored the pro flag. This fork unlocks every pro feature without that flag, so the notice showed on every rule even though rules work. It now asks the same unlock check the rest of the app uses, and stays hidden

## 1.2338+001 — 2026-10-02

### 白い熊 FairEmail

* Rebased the fork onto upstream FairEmail 1.2338, 32 commits. Upstream fixes all reported issues and adds: an **eye toggle in the Accounts list menu that hides the user names** under each account; **direct on-device search scoped to the one account** when only one IMAP account synchronises, searching its inbox (its archive on Gmail) instead of every folder; links allowed in AI summaries; up to 25 notifications per group instead of 10; a **beige switch in the theme selector** for the light card background; a Pro badge where rules are used; a confirmation that shows a sanitised host or domain; and a fixed floating action button colour on yellow backgrounds. Cloud sync is deprecated and its card is now shown only to accounts already signed in to it. Also the public suffix list, AndroidX, the Android Gradle plugin 9.4.1 and the translations
* The new beige switch is greyed out under the **Custom** theme, the same way that theme already greys out the black, reverse and light/dark options: Custom is a fixed yellow-on-black palette, and the beige tint only ever applies to light card backgrounds
* Fork build number reset to `001` for the new upstream base, so this build reads `1.2338+001` (version code `23380001`)
* No other fork-specific changes this round; the custom theme, colour roles, per-role fonts, the folded two-line subject, the folder fetch with its progress meter and stop button, the UI page with its export/import and headless automation surface, and the unconditional Pro unlock all carry over unchanged

### Upstream FairEmail 1.2338

#### 1.2338 — 2026-10-02

* Fixed all reported issues
* Small improvements and minor bug fixes
* Updated [Public Suffix List](https://github.com/publicsuffix/list)
* Updated [translations](https://crowdin.com/project/open-source-email)

## 1.2337+004 — 2026-10-01

### 白い熊 FairEmail

* **Fetch an entire folder, with a progress meter and a stop button.** Stock could already pull every message of a folder onto the device, but you would never know: the long-press entry was called "Fetch more messages", which reads like the partial fetch done while scrolling, the dialog asked for a number of months, and only a placeholder in that empty field said "All". Once it ran, the only sign was a spinner on the folder row, with no count, no end in sight and no way to cancel. A pass cut short by a dropped connection carried on silently at the next sync, so it looked like a partial result
* The menu item is now **Fetch more/all messages**, in the folder long-press menu, the Subfolders submenu and the message list overflow menu, and the dialog gains an **Entire folder** box that greys out the months field. Ticking it sets the folder to fetch and keep everything, exactly as the empty field did, and replaces any sync already queued with the old arguments so the fetch starts at once rather than at the next scheduled sync
* **Include subfolders (N)** appears in the same dialog whenever the folder has subfolders, counted at every depth, so the plain menu item now covers a whole tree and the dialog says how many folders it is about to touch. Opened from the Subfolders submenu the box starts ticked
* While the fetch runs, the folder row shows its stage — **Listing messages on the server**, then **Headers 1,240 / 18,532**, then **Message texts** for a folder that downloads them — above a progress bar, with a bordered **■ Stop** push button beside it. An ongoing notification on the progress channel carries the same line, a progress bar and its own Stop action
* **Stop** takes effect at the next batch of twenty messages and keeps everything already fetched. It also lives in the folder long-press menu and the message list overflow menu while a fetch runs. Folders started together from one dialog stop together, including subfolders still waiting their turn, which then run an ordinary sync instead; the label reads **Stop fetching all messages (N folders)** while more than one is left. A stop request also outlives a pass that fails, because the operation queue retries a failed pass with its original arguments and would otherwise restart the whole fetch
* Progress is held in memory, as the sync runs in the app process. If the process dies mid-fetch the fetch still resumes on the next sync, from the persisted folder setting, and the meter then counts that pass from the start

## 1.2337+001 — 2026-09-26

### 白い熊 FairEmail

* Rebased the fork onto upstream FairEmail 1.2337, a jump of four releases and 50 commits (1.2337 adds demo accounts to comply with Play Store policies; 1.2336 fixes bugs in new features; 1.2335 moves the FAQ base URI off `https://m66b.github.io/FairEmail/` to `https://github.com/M66B/FairEmail/blob/master/FAQ.md`, because Microsoft incorrectly blocks the GitHub Pages host; 1.2334 fixes all reported issues, adds drag and drop to address bubbles, adds `via`, `submitter`, `cc`, `bcc` and `replyto` to rule expression conditions, and refreshes the public suffix list and translations)
* Upstream also stopped restricting its own time and date-time formatters to the short and medium styles, and gave the long time style seconds and a zone. The message list is untouched, because its row date and the folded two-line subject trailing date both read the short formatter; but the message-view Sent, Received and Stored fields, a calendar invitation start and end, the snooze line and the quoted-reference header of a reply all resolve at the long style, so those now carry seconds and a time zone where the platform default did not
* No fork-specific changes this round; the custom theme, colour roles, per-role fonts, the folded two-line subject, the UI page with its export/import and headless automation surface, and the unconditional Pro unlock all carry over unchanged

### Upstream FairEmail 1.2334–1.2337

#### 1.2337 — 2026-09-16

* Added demo accounts to comply with Play Store policies

#### 1.2336 — 2026-09-16

* Fixed bugs in new features
* Small improvements and minor bug fixes

#### 1.2335 — 2026-09-16

* Changed FAQ base URI because Microsoft incorrectly blocks [https://m66b.github.io/FairEmail/](https://m66b.github.io/FairEmail/)

#### 1.2334 — 2026-09-16

* Fixed all reported issues
* Added drag and drop to address bubbles
* Added *via*, *submitter*, *cc*, *bcc* and *replyto* to [expression conditions](https://github.com/M66B/FairEmail/blob/master/FAQ.md#expression_conditions)
* Updated [Public Suffix List](https://github.com/publicsuffix/list)
* Updated [translations](https://crowdin.com/project/open-source-email)

## 1.2333+010 — 2026-09-14

### 白い熊 FairEmail

* **The app language now leads the Miscellaneous tab in a box of its own.** Stock renders the one setting this tab tends to be opened for as the smallest thing on the page: a Small caption above a `wrap_content` spinner, wedged between two haptic-feedback switches half way down the General card, where it reads as one more row in a run of switches. The label, the spinner and the restart hint are lifted out into a highlighted panel directly below the header row — a 3dp accent border around an info-tinted fill, the label at Large size and bold behind a language icon, and a full-width spinner whose selected value also renders Large and bold. The panel takes its border and fill from theme attributes, so every theme paints it in its own palette; because that read happens at inflation time, the one path the custom-theme colour override wrapper cannot reach, the same attributes are resolved again in code and reapplied, so a repainted accent or info colour lands on the box as well
* **Fixed: with link confirmation switched off, a link went to the system app chooser instead of the app chosen to open it — and that chooser could not even offer the chosen app.** Android leaves a handler that is not an approved link handler for the domain out of a general web-intent chooser, while an intent carrying `setPackage` reaches it directly, so a link cleaner picked in the dialog was unreachable by construction and nothing said why. The branch that runs when no dialog is shown is reachable for two different reasons and was treating them as one: either confirmation is off globally, or this one host is exempt from it. The two per-host instructions it consults are written only by the open-link dialog, and only as the other half of an exemption — its "do not ask again" checkbox together with one of its buttons. Both confirmation toggles then clear every per-host exemption but leave those instructions behind, so a host can keep an order to use the system chooser long after the exemption that recorded it is gone. With "Remove tracking parameters by default" on it is worse still, because the dialog hides the very checkboxes that could correct the stored choice, leaving it unreachable as well as stale. Both reads are now gated on the exemption actually being the reason for landing there; with confirmation off globally the only instruction the user has given is the global Open-with choice, which is what gets used. A stale key goes inert without being deleted, so per-host exemptions that are still in force keep working exactly as before

## 1.2333+008 — 2026-09-08

### 白い熊 FairEmail

* **Fixed: a restore reported 0/0 for its whole length.** The bytes were counted correctly all along and thrown away at the seam. A progress broadcast carries `current`, `total` and `unit`, which is what the automation contract defines and what 応用管理 reads, plus an additive `bytes` extra for a caller that can show a byte figure beside an item count. The export path fills both, because it reports once per category as it goes; the import path filled only the extra, because nothing reports a category while an archive is still being spooled. So every line left reading zero of zero while tens of megabytes went past. The spool now reports through the fields that are actually read, with the total left at zero because a descriptor the caller opened has no length this app may ask for — it can be a pipe, and an invented total is worse than none
* **A restore now counts the whole way through, not only while the archive arrives.** Once the transfer ended the import took no progress sink at all, so from there to the terminal reply the only thing on the wire was the heartbeat repeating the last byte figure — and a repeated number cannot be told apart from a dead app, at exactly the point where the longer half of the work begins. It now reports the way the export already did: one step per finished category, a line per account as it is worked on, and a message counter through the mail store — the index records as they are read, then each message as its payload entries come past
* The handover from receiving to restoring gets a line of its own, sent **before** the read rather than after it: pulling the export JSON out of the archive and parsing it runs to seconds on a large backup, and that stretch used to be silent. Two of the counters have no denominator, and inventing one would be worse than leaving it out — the message index is JSON Lines read as a stream, so its length is known only at the last line, and counting it first would mean decompressing the whole index twice. The payload pass does have a real total, and it counts the numbering the archive itself carries rather than what this device decided to keep: a message dropped for a folder that is not here still went past
* **Fixed: three copy loops ended on a read of zero bytes rather than at end of stream.** A read of zero is permitted without meaning a stream is finished, so the natural test can take a pause for an ending and produce a short copy — an archive that stops early, or an attachment written out under its full name holding only part of its contents. Nothing throws, and the restore then reports success over a truncated file, which is the worst shape this defect can take. Neither stream is likely to do it in practice, but a correct restore should not rest on that

## 1.2333+006 — 2026-09-08

### 白い熊 FairEmail

* **Fixed: a restore through the data door silently threw away the local mail store.** 応用管理 names no categories on an import, and the import read that as the *export* default set — the one the app falls back to when nobody has chosen, which leaves the mail out because it is large. So a 52 MB archive whose owner had deliberately asked for the mail came back as its eight small settings categories, and the door replied success. A restore that quietly returns less than was backed up is the same failure as a truncated archive, only quieter, and it cannot be told from a good restore until the day it matters. Naming nothing now means everything the archive carries; a caller that does name categories still narrows, never widens
* **Fixed: a backup described itself as holding less than it did.** The `describe` header listed only the default categories, so the local mail never appeared in the list a backup app stores beside the archive and shows you. Worse, that list is paired position by position with the per-category sizes measured inside the archive, so a list short by one did not merely lose a row — every size from the missing category onward was printed against the wrong label. The header now answers the whole catalogue, which is what it was always meant to be: what this app *can* export, not what one particular backup chose
* **Split the local mail into two categories — 「Local emails (bodies)」 and 「Email attachments」 — and both now start ticked.** Measured on a real backup, 1,088 message bodies came to 45.0 MB and 286 attachment payloads to 46.3 MB; attachments are already-compressed formats, so they are rather more than half the archive. Keeping them as one category meant the only way to leave the weight out was to leave the mail out, which is why the mail store shipped unticked and the ordinary backup of a mail client held no mail
* Attachment **rows** always travel with the message index whatever is chosen, so a bodies-only backup still knows which mail has attachments; only the payloads are optional. Attachments cannot travel alone, because without the index there is nothing to attach a payload to
* On import an attachment is marked **not available until its payload has actually been written**, with the size taken from the file on disk rather than from the record. The row carried "available" across from the export, which would have left attachments the app believed it held, could not open, and would never fetch again; anything that does not arrive is now downloaded from the server the first time it is opened
* The archive format moves to **2** because the manifest vocabulary gained a category id, while the oldest readable format stays at **1**. Every backup written before the split names only 「messages」 and has the payloads inside it, so payloads are taken unless an archive itself declares the category separately and the caller left it out — reading the selection literally there would have dropped every attachment in every existing backup, which is the failure the split exists to prevent
* **Fixed: the automation worker could die without telling anyone.** It took its wakelock in two statements above its own `try`, and an executor swallows whatever escapes a task into a result nobody reads — so a failure there ended the job with no reply, no progress and no log line, which from the calling app looks exactly like an app that accepted the job and then never ran it, and costs it its whole ten-minute silence budget before it gives up. Nothing now runs outside the catch, and a missing power manager is logged and worked around rather than fatal

## 1.2333+004 — 2026-09-04

### 白い熊 FairEmail

* Implemented **v2 of the sister-app backup automation contract**: the headless export becomes a door a backup app can also pull this app **through**, taking it away with its data and putting it back on a phone that has just been wiped
* The **Automation export** switch now defaults **on** and the authorization token became optional (new `automation_require_token`, default off). A pasted secret cannot survive a wipe, and the restore case runs on a phone where nothing has been configured, so the token is now an extra a caller may be asked for rather than the gate
* A token sent to an app that does not require one is **ignored rather than refused**, so one switch being off can never turn into half a batch failing for no visible reason
* Both checks moved into a single `AutomationAuth.refuse`, which answers either nothing or the exact `ERROR:` line to reply with, so "automation disabled" and "bad token" cannot drift apart between entry points
* The Export/Import section gained a 「Use authorization token?」 switch, and the token row is now **hidden unless the token is actually being asked for** — a secret sitting under an off switch only invites pasting it somewhere it will do nothing
* New **data door**: a `ContentProvider` at `shiroikuma.fairemail.automation`, exported without a permission, answering `describe`, `export`, `import` and `cancel`. `import` exists **only** here and has no intent action, because an import overwrites every account and message while the export receiver is exported with no permission on it
* The caller is identified by the framework and checked three ways — an **exact package name** and never a prefix, the **uid the kernel reports**, and a **pinned SHA-256 signing certificate** — because a package name absent from a device is a name anyone can take, and a freshly wiped phone is exactly such a device
* The payload moves through a **`ParcelFileDescriptor` the caller supplies**, duplicated before it leaves the binder call and closed on every path out, so the backup app can rename, encrypt and checksum a file it owns end to end without this app ever writing into its directory
* Export and import run in a new `AutomationDataService` foreground service holding a partial wakelock: a backgrounded app writing for minutes is frozen mid-stream on EMUI, which yields a truncated archive underneath a success reply — the one failure indistinguishable from a good backup until the day it is restored
* An import is **spooled to a cache file rather than into memory**, because a restore reads the archive twice and this app ships the largest archive in the family
* **Fixed: a restore could silently lose itself.** The settings import wrote preferences with `apply()`, and the calling app force-stops this one the instant it hears success, so an asynchronous write still in flight was simply dropped and the restore reported success over data that was gone. It commits synchronously now, with a trailing flush for what the upgrade path queues behind our back
* **Fixed: automation replies were resting on a visibility grant nobody chose.** The manifest `<queries>` element named neither calling app, so every reply and progress broadcast aimed with `setPackage` was reaching them only through the implicit grant that arrives when another app interacts with you — working, but for a reason nobody picked, and one that lapses as soon as the interaction does. Both callers are now declared outright
* One progress sender now serves both doors, sending the correlation id as both `reply_id` and `job_id`, and it gained a **20-second heartbeat** that resends the last true line: this export reports once per category, so zipping a gigabyte-scale mail store went silent well past the two minutes after which a caller presumes the app dead
* The `describe` header states outright that the accounts category carries **every account and identity password — for an OAuth account, the live token — in plaintext inside an unencrypted archive**, so that fact is in front of you while you choose what to save rather than discovered later
* Capability discovery through three manifest `<meta-data>` entries readable **without waking the app**, so a frozen FairEmail can still be listed as backupable, and a header that reports no required runtime permissions — checked rather than assumed, since this app keeps its contacts in its own table and never writes the system contacts provider

## 1.2333+001 — 2026-09-03

### 白い熊 FairEmail

* Rebased the fork onto upstream FairEmail 1.2333 (S/MIME gains support for auth-enveloped-data, together with fixed class cast exceptions, better recipient information handling, and a stop on storing root certificates that are already known; rule expression conditions gain the `startswith`, `endswith` and `jpath` operators, and a rule that throws now names itself in the exception; the AI layer was reworked, with Gemini migrated to the OpenAI compatible API, a model selector and a maximum tokens option added, error reporting added, the system prompt skipped for AI conditions, and notifications held back while a summary is generated; experimental Gadgetbridge support; a GMX check with its own time limit and tag; the MiniDNS customisation dropped in favour of the stock library; spacing disabled for the tabular view; the LAN snackbar made dismissible; Gradle updated to 9.7.1; refreshed FAQ and translations)
* No fork-specific changes this round; the custom theme, colour roles, per-role fonts, the folded two-line subject, the UI page with its export/import and headless automation surface, and the unconditional Pro unlock all carry over unchanged

### Upstream FairEmail 1.2333

#### 1.2333 — 2026-09-01

* Added support for S/MIME [auth-enveloped-data](https://www.rfc-editor.org/info/rfc5083/)
* Added three new operators to [expression conditions](https://github.com/M66B/FairEmail/blob/master/FAQ.md#expression_conditions)
* Updated gradle to version 9.7.1
* Small improvements and minor bug fixes
* Updated [translations](https://crowdin.com/project/open-source-email)

## 1.2332+001 — 2026-08-26

### 白い熊 FairEmail

* Rebased the fork onto upstream FairEmail 1.2332 (a Jsoup crash in the reformatted message view is prevented on Android 6, where the ICU charset decoder threw `IllegalArgumentException: Bad position` part way through a streamed parse, by reading the stream into memory and parsing the string instead; Rackspace is recognised as a provider; the Android Gradle plugin moves to 9.3.2; refreshed FAQ and translations)
* No fork-specific changes this round; the custom theme, colour roles, per-role fonts, the folded two-line subject, the UI page with its export/import and headless automation surface, and the unconditional Pro unlock all carry over unchanged

### Upstream FairEmail 1.2332

#### 1.2332 — 2026-08-24

* Fixed reformatted view for Android 6
* Small improvements and minor bug fixes
* Updated [translations](https://crowdin.com/project/open-source-email)

## 1.2331+001 — 2026-08-24

### 白い熊 FairEmail

* Rebased the fork onto upstream FairEmail 1.2331 (support for PGPony; the real submitter is decoded from `@mozmail.com` masked addresses, so Firefox Relay mail shows who actually sent it; an address that looks suspicious is now shown in the personal field, and the earlier behaviour of showing the email address whenever the display name contained one was reverted; relaxed qmail and nullmailer checks; debug code removed; refreshed public suffix list, FAQ and translations)
* No fork-specific changes this round; the custom theme, colour roles, per-role fonts, the folded two-line subject, the UI page with its export/import and headless automation surface, and the unconditional Pro unlock all carry over unchanged

### Upstream FairEmail 1.2331

#### 1.2331 — 2026-08-22

* Improved support for [PGPony](https://github.com/norsehorse-dev/PGPonyAndroid) as an alternative to [OpenKeychain](https://github.com/open-keychain/open-keychain)
* Small improvements and minor bug fixes
* Updated [Public Suffix List](https://github.com/publicsuffix/list)

## 1.2330+001 — 2026-08-21

### 白い熊 FairEmail

* Rebased the fork onto upstream FairEmail 1.2330 (the message language is now available as an expression condition in rules, rule regular expressions are validated before they are saved, and the bundled libraries were refreshed: Jsoup 1.23.1, EvalEx 3.7.0, BouncyCastle 1.85, ez-vcard 0.12.2, MiniDNS 1.1.1, JsonPath 3.0.0 and core library desugaring 2.1.5)
* No fork-specific changes this round; the custom theme, colour roles, per-role fonts, the folded two-line subject, the UI page with its export/import and headless automation surface, and the unconditional Pro unlock all carry over unchanged

### Upstream FairEmail 1.2330

#### 1.2330 — 2026-08-20

* Added message language to [expression conditions](https://github.com/M66B/FairEmail/blob/master/FAQ.md#expression_conditions)
* Updated [Jsoup](https://jsoup.org/news/) to version 1.23.1
* Updated [EvalEx](https://github.com/ezylang/EvalEx/releases) to version 3.7.0
* Updated [BouncyCastle](https://www.bouncycastle.org/news/) to version 1.85
* Updated [ez-vcard](https://github.com/mangstadt/ez-vcard) to version 0.12.2
* Updated [MiniDNS](https://github.com/MiniDNS/minidns) to version 1.1.1
* Updated [JsonPath](https://github.com/json-path/JsonPath) to version 3.0.0

## 1.2329+001 — 2026-08-17

### 白い熊 FairEmail

* Rebased the fork onto upstream FairEmail 1.2329 (message rendering now ignores CSS colour schemes and the `prefers-color-scheme: dark` rule, so a sender stylesheet can no longer drag its own dark palette across the custom theme, and CSS media-list results are cached while a message is styled, which cuts the repeated matching on style-heavy mail; a settings button on the notification-permission dialog; a guard against reading a contact-picker cursor that returns no columns; refreshed public suffix list, Brave debounce list, AndroidX libraries and translations)
* No fork-specific changes this round; the custom theme, colour roles, per-role fonts, the folded two-line subject, the UI page with its export/import and headless automation surface, and the unconditional Pro unlock all carry over unchanged

### Upstream FairEmail 1.2329

#### 1.2329 — 2026-08-17

* Performance improvements reformatted message view
* Small improvements and minor bug fixes
* Updated [AndroidX](https://developer.android.com/jetpack/androidx/versions/all-channel)
* Updated [Public Suffix List](https://github.com/publicsuffix/list)
* Updated [Brave's debounce list](https://github.com/brave/brave-browser/wiki/Debouncing)
* Updated [translations](https://crowdin.com/project/open-source-email)

## 1.2328+002 — 2026-08-07

### 白い熊 FairEmail

* Rebased the fork onto upstream FairEmail 1.2328 (an inset for the display cutout and medium list spacing by default, a VPN list button, the Thundermail provider, a corrected default Gemini model name, refreshed S/MIME root certificates, PSL and Brave debounce list, an NPE guard, and refreshed translations)
* The fork build number is now **zero padded to three digits** in the version name, so this build reads `1.2328+002` rather than `1.2328+2`. Build lists and APK file names in the directories shared with the other sideloaded apps now sort in build order instead of lexically, where build 10 would otherwise land ahead of build 2. The padding is confined to the version name; the version code arithmetic is unchanged, and the update check still ignores everything after the plus sign
* No other fork-specific changes this round; the custom theme, colour roles, per-role fonts, the folded two-line subject, the UI page with its export/import and headless automation surface, and the unconditional Pro unlock all carry over unchanged

### Upstream FairEmail 1.2328

#### 1.2328 — 2026-08-07

* Added inset for display cut outs
* Added [OAuth for Thundermail](https://github.com/thunderbird/thunderbird-accounts/issues/1124)
* Small improvements and minor bug fixes
* Updated [Public Suffix List](https://github.com/publicsuffix/list)
* Updated [S/MIME root certificates](https://wiki.mozilla.org/CA/Included_Certificates)
* Updated [Brave's debounce list](https://github.com/brave/brave-browser/wiki/Debouncing)
* Updated [translations](https://crowdin.com/project/open-source-email)

## 1.2327+1 — 2026-07-31

### 白い熊 FairEmail

* Rebased the fork onto upstream FairEmail 1.2327 (collapsed inline attachments in the message editor, a "Sort on synchronized" option in the folder list, send-service and unified-widget fixes, refreshed translations, updated build tools — Android Gradle plugin 9.3.1)
* No fork-specific changes this round; the custom theme, colour roles, per-role fonts, the folded two-line subject, the UI page with its export/import and headless automation surface, and the unconditional Pro unlock all carry over unchanged

### Upstream FairEmail 1.2327

#### 1.2327 — 2026-07-31

* Fixed all reported bugs
* Collapsed inline attachments in the message editor
* Small improvements and minor bug fixes
* Updated build tools
* Updated [translations](https://crowdin.com/project/open-source-email)

## 1.2326+8 — 2026-07-31

### 白い熊 FairEmail

**Major features**

* The automation category list now carries the contract's **fourth `default` field** — every `LIST_CATEGORIES` line goes out as `id⇥label⇥parent⇥on|off`, with the parent field empty because these categories are flat — so the sister app's item picker, which is drawn fresh from this reply each time it is opened, starts with **local emails unticked** and everything else ticked
* An `EXPORT_STATE` request that names no `items` now takes **that same default set** instead of everything, which is what the contract means by "your default set": a headless backup no longer drags the gigabyte-scale mail store along unasked
* New **`CANCEL_EXPORT`** action on the same exported receiver (`token`, plus an optional `reply_id` naming the run): it flips a flag the export tests at entry, account, folder, message and 8 KB-block boundaries, so a run unwinds at the next boundary rather than being torn down mid-write, nothing is interrupted or killed, and the stopped export sends `ERROR:cancelled` as its own terminal reply through the existing single-fire guard
* The cancel **answers nobody** — a bad token, automation switched off, an export that already finished, or nothing running at all are all silent no-ops, so it is safe to fire at any time
* Backups are now written to **`<name>.part` and renamed only once the archive is closed and complete**, through one helper shared by the automation receiver and the in-app panel, on the plain-file route and the SAF route alike

**Fixes and behavior**

* Anything that ends an export early — a cancel, an error, a full disk — deletes the part file in the same `finally`, so the backup directory is left exactly as it was found; previously a failed export left its half-written archive behind under the final name, indistinguishable from a real backup until a restore tried to read it, and silently the newest one in the directory every app in the family shares
* The SAF part file is created as `application/octet-stream`, because a zip mime type makes the document provider append a second extension to a name that already ends in `.part`
* Only one automation export runs at a time (`ERROR:export already running`), which is what lets a cancel name the running one by leaving `reply_id` out; the guard is process-local and released in a `finally`, never persisted, so a crash can never wedge exporting for good
* The in-app Export/Import panel deletes the document the save-as picker created when the export does not finish
* The panel checkboxes, the automation reply and the no-items export all read one array, so the in-app sheet and the sister app's picker cannot drift apart

## 1.2326+7 — 2026-07-25

### 白い熊 FairEmail

**Major features**

* Backups are now **one ZIP per backup**, named by the sister-app family convention `shiroikuma-fairemail_<yyyy-MM-dd_HH-mm-ss>.zip` — the English repo basename, the timestamp, nothing else, so every 白い熊 app's backups sort and read uniformly in one directory
* The archive holds `manifest.json` (format, version, app, appVersion, createdTs, categories) plus `fairemail-export.json`, which is still the stock unencrypted export, so an unzipped backup stays importable by upstream FairEmail; import sniffs the ZIP magic and accepts the archive, an older bare-JSON fork export, and a stock upstream backup alike
* New **local emails** export category (unticked by default, since a mail store can run to gigabytes): the whole local message store — bodies, raw MIME where downloaded, and attachment payloads — rides in the same single ZIP as `messages/index.jsonl` plus `messages/<n>/body.html`, `raw.eml` and `att-<k>`
* Messages restore by account UUID and folder name, so they land on existing accounts as well as freshly imported ones; row-id references are dropped rather than carried across as stale ids, full-text indexing is reset, and a message already in that folder with the same message id is skipped, so the import merges instead of duplicating
* New **automation export** surface answering 自由作業盤's 保存復元 contract: the exported receiver takes `EXPORT_STATE` and `LIST_CATEGORIES` on `shiroikuma.fairemail.action`, runs the export headlessly with no Activity, and replies with the written path, the real byte count, a human size, and the category count
* An **Automation export** switch (off by default) and an **Automation token** row sit inside the Export / Import section of the UI page, directly below the existing export rows; the token row shows the token abbreviated, copies it whole to the clipboard on tap, and carries a Regenerate action

**UI and theming**

* The export/import panel starts with everything ticked except local emails, and Select all starts unticked with it, so a routine settings backup never silently drags the mail store along

**Fixes and behavior**

* The automation switch and token live in their own preferences file, outside the store the exporter serialises, so the token can never travel inside a backup ZIP and toggling it never trips the settings-activity restart listener
* The automation gate reports "automation disabled" and "bad token" as distinct errors, refuses a request naming an unknown category without writing a file, and fires exactly one reply per request, guarded so an async success and a synchronous error can never both arrive
* Progress is broadcast with real counts, never a percentage — `メール 1234/8942` through the mail store, `区分 6/9 — App settings` through the categories — throttled to one every 500 ms with a forced final one
* All files access is declared (github flavor only) so the headless export can write into the directory a sister-app task names; without it the export falls back to the configured export directory, and turning the automation switch on offers to open the system setting

## 1.2326+5 — 2026-07-24

### 白い熊 FairEmail

**Major features**

* New 白い熊 FairEmail UI settings page (a dedicated tab after Display), styled after the futokxkb UI page: bold accent section headings underlined exactly as wide as their text, 1px hairline separators between sections, and a stepped indent ladder; the 28-role colour picker and the per-role font picker moved here from the bottom of the Display tab
* Kōjiki-style export/import of every settable item as the first section of the UI page: a settable export directory (SAF tree, permission persisted, stored outside the exported preferences), queried on every page open for the newest export; per-category checkboxes — accounts and identities, filter rules, local contacts, answer templates, saved searches, notification channels, app settings, UI customization — with Select all; ArcaneChat-style round pill buttons, Cancel alone on the left, Import and Export on the right
* Exports are stock-format JSON, interchangeable with upstream FairEmail backups, plus a ui_fonts extension carrying the custom font binaries base64-encoded so imported font paths never dangle; import merges — accounts are matched by UUID and never duplicated, and settings outside the selected categories stay untouched
* Long-pressing either toolbar hamburger in the main view — the drawer toggle on the left or the three-dot overflow button on the right — opens the UI page directly
* The Backup tab is removed; the UI page export/import covers everything it exported (exports are unencrypted JSON, so encrypted old backups can no longer be imported in-app)

**UI and theming**

* Export/import completion dialogs carry the yellow border; acknowledging a successful export, or "Later" after a successful import, closes the info dialog, the panel, and the settings page in one chain, "Restart now" restarts the app, and failures leave the panel open
* The toolbar overflow (three-dot) menu is now black with a yellow border under the Custom theme — its surface resolves from actionOverflowMenuStyle, which the earlier popup-menu theming never reached

**Fixes and behavior**

* During a bulk settings import the per-key activity relaunch is suppressed, so importing dozens of theme, colour, and font keys no longer tears the settings screen down mid-flow

## 1.2326+1 — 2026-07-24

### 白い熊 FairEmail

* Rebased the fork onto upstream FairEmail 1.2326 (updated S/MIME root certificates, refreshed public suffix list, inline local network permission requests with a warning, crash and NPE fixes, markdown improvements, AndroidX updates)
* No fork-specific changes this round; the custom theme, colour roles, per-role fonts, the folded two-line subject, and the unconditional Pro unlock all carry over unchanged

### Upstream FairEmail 1.2326

#### 1.2326 — 2026-07-21

* Added helpers to grant [local network permission](https://github.com/M66B/FairEmail/blob/master/FAQ.md#faq210)
* Added [type="cite"](https://bugzilla.mozilla.org/show_bug.cgi?id=183219#c50) to blockquotes
* Added placeholders to reply-to, and default CC and BCC addresses, see [the FAQ](https://github.com/M66B/FairEmail/blob/master/FAQ.md#faq9)
* Enabled [Certificate Transparency](https://en.wikipedia.org/wiki/Certificate_Transparency) for non Play Store builds
* Fixed character set for sending text files in some cases
* Small improvements and minor bug fixes
* Updated [Public Suffix List](https://github.com/publicsuffix/list)
* Updated [S/MIME root certificates](https://wiki.mozilla.org/CA/Included_Certificates)
* Updated [translations](https://crowdin.com/project/open-source-email)

## 1.2325+4 — 2026-07-17

### 白い熊 FairEmail

* Unlocked every Pro feature unconditionally: isPro now always returns true, so all convenience and advanced features are enabled without an activation code (FairEmail is GPLv3 and this is a personal build)
* Removed the Pro activation salt pin, which is no longer needed now that Pro is unlocked directly rather than through a validated activation response
* Hid the purchase section on the Pro features screen: the supporting-development intro, the buy button and price, the family and restore hints, and the support and consume buttons are gone, leaving the activated status, the export settings button, and the list of Pro features

## 1.2325+1 — 2026-07-06

### 白い熊 FairEmail

* Rebased the fork onto upstream FairEmail 1.2325 (Migadu IMAP workaround, batch importing of S/MIME public keys, shared-filename sanitising, updated public suffix list)
* No fork-specific changes this round; the custom theme, colour roles, per-role fonts, and the folded two-line subject all carry over unchanged

### Upstream FairEmail 1.2325

#### 1.2325 — 2026-07-04

* Fixed a [security issue](https://github.com/M66B/FairEmail/security/advisories/GHSA-w92m-2v27-mvg9)
* Added workaround for Migadu IMAP server bug
* Allowed batch importing of S/MIME public keys
* Small improvements and minor bug fixes
* Updated [Public Suffix List](https://github.com/publicsuffix/list)
* Updated [translations](https://crowdin.com/project/open-source-email)

## 1.2324+1 — 2026-06-30

### 白い熊 FairEmail

**Major features**

* Custom "black" theme: yellow text on pure black with a gold unread accent
* Customisable colour picker in Display settings: 28 colour roles across 7 sections (backgrounds, text, icons, message-list accents, decorations, status indicators, highlights)
* Per-role custom fonts and weights across 8 roles, with a Default cascade and an unread weight boost
* Folded two-line message subject with a trailing date for the narrow folded-portrait Mate XT

**UI and theming**

* Black dialogs and popup menus with a yellow border
* Black dropdown spinners with a yellow border
* Black snackbars with a yellow border and yellow text
* Black push buttons with a yellow border
* Yellow navigation-drawer border without dimming the content
* Legible and tunable compose-field hints and separators
* Yellow unread accent, decoupled sender colour, sender-italic toggle, extended font-size range
* Custom black-and-yellow line-traced envelope launcher icon
* App label shown as 白い熊 FairEmail

**Packaging and identity**

* applicationId renamed to shiroikuma.fairemail for side-by-side install with the official FairEmail
* Fork versioning: versionName 1.&lt;upstream&gt;+&lt;fork&gt;, versionCode &lt;upstream&gt; times 10000 plus fork
* Gradle configuration cache enabled

**Fixes and behavior**

* Pro activation salt pinned to the original eu.faircode.email package id so Pro still validates after the rename
* Update check strips the +&lt;fork&gt; suffix so it never falsely reports an update to the upstream build

### Upstream FairEmail 1.2324

#### 1.2324 — 2026-06-30

* Fixed regression in reformatted message view
* Small improvements and minor bug fixes
