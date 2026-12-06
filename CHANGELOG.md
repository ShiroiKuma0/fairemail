# 白い熊 FairEmail — fork changes

Changes this fork adds on top of stock FairEmail, newest first. The full upstream FairEmail changelog follows below the divider.

### 1.2343+001 — on FairEmail 1.2343

* Rebased the fork onto upstream FairEmail 1.2343, 9 commits. It **fixes an extra blank line after a block quote**, **disables OAuth for Fastmail** because it is unstable, and updates the Public Suffix List. The option to check sender names is now off by default in the Play Store version only; this build keeps it on
* All fork features are carried over unchanged. No toolchain change

### 1.2342+008 — on FairEmail 1.2342

* **Each group of screens has colours of its own.** Until now a colour such as the warning colour or the primary text was one setting for the whole app. The app is now divided into nine groups of screens — messages, writing a message, accounts and folders, set-up, main window and navigation, dialogs, settings, rules / templates / contacts / logs, and everything else — and every colour a group uses is a role of its own: **86 new roles, 180 in all**. They are on the UI page as nine sections named “Screens: …”. Each follows its app-wide colour until you set it, so nothing changes by itself, and the other themes of FairEmail look as before
* What stays app-wide: two views on the same group of screens that use the same colour still share it, and so do the colours inside FairEmail's own shapes and the ones its code looks up. Home-screen widgets keep their own look
* **Long-press hints behave as on stock Android again.** On a view with a long-press action of its own, that action comes first and the hint shows only when the action does not take the long-press; in 1.2342+007 such a view showed no hint at all

### 1.2342+007 — on FairEmail 1.2342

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

### 1.2342+001 — on FairEmail 1.2342

* Rebased the fork onto upstream FairEmail 1.2342, 37 commits. It **fixes S/MIME encrypt-only**, fixes searching on Xiaomi HyperOS 4, and **hardens security**: private files and content can no longer be shared out of the app, AMP messages lose dangerous elements and attributes, the nesting depth of multipart messages is checked, and the Android system backup must be encrypted. It also improves the extraction of inline PGP, fixes two memory leaks, deletes only the calendar files the app made itself, and updates Jsoup to 1.24.1, AndroidX, the Public Suffix List and the translations
* All fork features are carried over unchanged, the flat snackbar pill of 1.2341+003 included. No toolchain change

### 1.2341+003 — on FairEmail 1.2341

* **The action button of a snackbar is a flat pill.** In the Custom theme the action of a snackbar, such as **Undo** after moving or deleting a message, was drawn as a pill over the full height of the snackbar: nearly a circle, touching the yellow frame of the snackbar above and below. It is now drawn inset from the frame, lower and wider, with room beside its text, so it reads as a button inside the box rather than as part of its border
* The button keeps its full touch height; only the drawn frame became flatter. The change covers every snackbar that carries an action, not only Undo

### 1.2341+002 — on FairEmail 1.2341

* **The device search finds words inside addresses and host names again.** With the search index switched on, a search for a word such as `odorik` returned only the messages where the word stood alone, and missed every message that had it only as part of `kontakt@odorik.cz` or `Odorik.cz`: one result where the mail server found ten. Every hit of the index is checked once more by a whole word filter, and that filter ended a word only at whitespace, while the word breaker in front of it keeps a host name such as `odorik.cz` together as one word. The filter now ends a word at **any character that is not a letter or a digit**, which is the rule the index itself applies, so the two no longer disagree
* A search for several words accepts the same characters between them, so `odorik cz` finds `odorik.cz`
* Partial words still do not match: `odorik` does not find `odoriky`. Searching without the index was not affected and is unchanged
* This is a defect of stock FairEmail, present with the search index on; the fix is the fork's own

### 1.2341+001 — on FairEmail 1.2341

* Rebased the fork onto upstream FairEmail 1.2341, a jump of three releases and 65 commits. **1.2341** improves the detection of Firefox Relay addresses, limits the age of contacts that are deleted, updates the CA certificates and returns core library desugaring to 2.0.4. **1.2340** adds an option to **always show the recipient for sent messages**, **import of Gmail aliases**, support for Firefox Relay, an OpenAI timeout option, a notice for unsolicited server responses and the source message when a move across accounts fails; it also checks PGP meta data, always cleans up raw message files, and **reverts the single-account direct device search** that 1.2338 had added. **1.2339** adds a **rule option to remove stars**, shows the unflag action of a rule, supports `cid:` and `mid:` links (RFC 2392), stops auto-linking `.zip` names, checks the SMTP OAuth2 line length, works around an invalid command on Fastmail, fixes saving an EML from a POP3 account, and updates MiniDNS to 1.1.3 and AndroidX
* The new **Always** switch under the reversed addresses option sits beside the fork's sender italic switch on the display settings; both are there
* Upstream's new **Import aliases** row in the identity menu gets its icon, its › and the contact colour, like every other row of the pill menus
* Fork build number reset to `001` for the new upstream base, so this build reads `1.2341+001` (version code `23410001`)
* No other fork-specific changes this round; the custom theme with its pill buttons, pill menus and coloured menu icons, the colour roles, per-role fonts, the folded two-line subject, the folder fetch with its progress meter and stop button, the UI page with its export/import and headless automation surface, and the unconditional Pro unlock all carry over unchanged

### 1.2338+011 — on FairEmail 1.2338

* **Dialog buttons are buttons now.** The Cancel and OK of every dialog were bare yellow words. They are **outlined pills**: the confirming button is the main pill, with a thick 3 dp frame and bold text, and every other button a regular pill with a thin 1.25 dp frame. Nothing is ever filled
* **Every push button is a pill.** The buttons in settings, panels and dialog bodies were boxes with slightly rounded corners that filled with dim yellow while pressed. They are the same outlined pill, with a ripple inside it when pressed and a dimmed frame when disabled
* **A dialog that deletes says so on its button.** Where a confirmation carries the warning mark, its confirming button is a **red main pill**: emptying trash or spam, deleting a folder, an account, an identity, a rule or a template, deleting messages permanently, discarding a draft, expunging a folder, deleting all contacts and clearing the blocked senders
* **Menu icons are coloured by what the row does**, so a menu can be read by colour before it is read by word: synchronize, fetch and connect are **green**, message and marking actions **blue**, contact rows **cyan**, copy, move, share and export **orange**, hide, mute and spam **magenta**, delete **red**. Rows that only view or open something keep the yellow. Frame and label of a row stay yellow; the plain toggle rows get the coloured icon too
* **The navigation menu** carries the same icon colours
* **Destructive menu rows are red** instead of the orange of the Warning role, which would have been the same colour as the share icons. Warning icons and texts elsewhere stay orange
* **Six new settable colours**, in a section of their own in the colour picker, **Menu icons**: Synchronize/fetch/connect, Message and marking, Contact, Copy/move/share, Hide/mute/block and Delete. The pills follow the Accent role
* All of the above applies to the **Custom** theme; the other themes are unchanged. Build `1.2338+010` was an intermediate build of the same work, without the red pill, and was not released

### 1.2338+009 — on FairEmail 1.2338

* **Menus show what can be pressed.** In the Custom theme every line of a menu was plain yellow text, so an action looked no different from a label. Every action row is now an **outlined pill spanning the menu**, with its **icon inside at the left** and a **›** at the right when it opens a screen, a dialog, a picker or a submenu. This covers the long-press and popup menus, their submenus and the toolbar ⋮ overflow menus alike
* **Destructive actions stand out.** Delete, empty, expunge and reset rows take the theme's Warning colour for frame, icon and label; a disabled action is dimmed
* **Switches instead of checkboxes.** A checkable menu row stays an unframed line, a compact 36 dp tall, and carries the outlined switch of the theme: a round outline with a solid dot, right and bright when on, left and darker when off
* **Icons throughout.** Menu items that had no icon get one, 183 of them, and items that already had one now show it in the ⋮ overflow menus, in the colour of their row. Menus that draw their icons inside the labels, such as the message and compose menus, keep doing so
* **A visible group divider.** The line between two groups of a menu was a near-invisible grey; it is now a clear darker-yellow line as wide as the pills
* **A long menu no longer scrolls while the screen has room.** A popup menu was only ever given the larger of the room above and the room below the row it was opened from, so the folder menu opened from a row low on the screen scrolled with half the screen free. It is now shifted up by what is missing and uses the height of the screen first
* **The Export / import row on the 白い熊 FairEmail UI page is a button now**: a thick outlined pill with a ›, its status line beneath, instead of a line of text that read as a heading
* All of the above applies to the **Custom** theme; the other themes keep the stock menus. The colours follow the Accent, Warning and Background roles of the colour picker

### 1.2338+002 — on FairEmail 1.2338

* **The rule editor no longer calls rules a pro feature.** Upstream 1.2338 added a "This is a pro feature" notice to the rule editor, hidden only when a real activation has stored the pro flag. This fork unlocks every pro feature without that flag, so the notice showed on every rule even though rules work. It now asks the same unlock check the rest of the app uses, and stays hidden

### 1.2338+001 — on FairEmail 1.2338

* Rebased the fork onto upstream FairEmail 1.2338, 32 commits. Upstream fixes all reported issues and adds: an **eye toggle in the Accounts list menu that hides the user names** under each account; **direct on-device search scoped to the one account** when only one IMAP account synchronises, searching its inbox (its archive on Gmail) instead of every folder; links allowed in AI summaries; up to 25 notifications per group instead of 10; a **beige switch in the theme selector** for the light card background; a Pro badge where rules are used; a confirmation that shows a sanitised host or domain; and a fixed floating action button colour on yellow backgrounds. Cloud sync is deprecated and its card is now shown only to accounts already signed in to it. Also the public suffix list, AndroidX, the Android Gradle plugin 9.4.1 and the translations
* The new beige switch is greyed out under the **Custom** theme, the same way that theme already greys out the black, reverse and light/dark options: Custom is a fixed yellow-on-black palette, and the beige tint only ever applies to light card backgrounds
* Fork build number reset to `001` for the new upstream base, so this build reads `1.2338+001` (version code `23380001`)
* No other fork-specific changes this round; the custom theme, colour roles, per-role fonts, the folded two-line subject, the folder fetch with its progress meter and stop button, the UI page with its export/import and headless automation surface, and the unconditional Pro unlock all carry over unchanged

### 1.2337+004 — on FairEmail 1.2337

* **Fetch an entire folder, with a progress meter and a stop button.** Stock could already pull every message of a folder onto the device, but you would never know: the long-press entry was called "Fetch more messages", which reads like the partial fetch done while scrolling, the dialog asked for a number of months, and only a placeholder in that empty field said "All". Once it ran, the only sign was a spinner on the folder row, with no count, no end in sight and no way to cancel. A pass cut short by a dropped connection carried on silently at the next sync, so it looked like a partial result
* The menu item is now **Fetch more/all messages**, in the folder long-press menu, the Subfolders submenu and the message list overflow menu, and the dialog gains an **Entire folder** box that greys out the months field. Ticking it sets the folder to fetch and keep everything, exactly as the empty field did, and replaces any sync already queued with the old arguments so the fetch starts at once rather than at the next scheduled sync
* **Include subfolders (N)** appears in the same dialog whenever the folder has subfolders, counted at every depth, so the plain menu item now covers a whole tree and the dialog says how many folders it is about to touch. Opened from the Subfolders submenu the box starts ticked
* While the fetch runs, the folder row shows its stage — **Listing messages on the server**, then **Headers 1,240 / 18,532**, then **Message texts** for a folder that downloads them — above a progress bar, with a bordered **■ Stop** push button beside it. An ongoing notification on the progress channel carries the same line, a progress bar and its own Stop action
* **Stop** takes effect at the next batch of twenty messages and keeps everything already fetched. It also lives in the folder long-press menu and the message list overflow menu while a fetch runs. Folders started together from one dialog stop together, including subfolders still waiting their turn, which then run an ordinary sync instead; the label reads **Stop fetching all messages (N folders)** while more than one is left. A stop request also outlives a pass that fails, because the operation queue retries a failed pass with its original arguments and would otherwise restart the whole fetch
* Progress is held in memory, as the sync runs in the app process. If the process dies mid-fetch the fetch still resumes on the next sync, from the persisted folder setting, and the meter then counts that pass from the start

### 1.2337+001 — on FairEmail 1.2337

* Rebased the fork onto upstream FairEmail 1.2337, a jump of four releases and 50 commits (1.2337 adds demo accounts to comply with Play Store policies; 1.2336 fixes bugs in new features; 1.2335 moves the FAQ base URI off `https://m66b.github.io/FairEmail/` to `https://github.com/M66B/FairEmail/blob/master/FAQ.md`, because Microsoft incorrectly blocks the GitHub Pages host; 1.2334 fixes all reported issues, adds drag and drop to address bubbles, adds `via`, `submitter`, `cc`, `bcc` and `replyto` to rule expression conditions, and refreshes the public suffix list and translations)
* Upstream also stopped restricting its own time and date-time formatters to the short and medium styles, and gave the long time style seconds and a zone. The message list is untouched, because its row date and the folded two-line subject trailing date both read the short formatter; but the message-view Sent, Received and Stored fields, a calendar invitation start and end, the snooze line and the quoted-reference header of a reply all resolve at the long style, so those now carry seconds and a time zone where the platform default did not
* No fork-specific changes this round; the custom theme, colour roles, per-role fonts, the folded two-line subject, the UI page with its export/import and headless automation surface, and the unconditional Pro unlock all carry over unchanged

### 1.2333+010 — on FairEmail 1.2333

* **The app language now leads the Miscellaneous tab in a box of its own.** Stock renders the one setting this tab tends to be opened for as the smallest thing on the page: a Small caption above a `wrap_content` spinner, wedged between two haptic-feedback switches half way down the General card, where it reads as one more row in a run of switches. The label, the spinner and the restart hint are lifted out into a highlighted panel directly below the header row — a 3dp accent border around an info-tinted fill, the label at Large size and bold behind a language icon, and a full-width spinner whose selected value also renders Large and bold. The panel takes its border and fill from theme attributes, so every theme paints it in its own palette; because that read happens at inflation time, the one path the custom-theme colour override wrapper cannot reach, the same attributes are resolved again in code and reapplied, so a repainted accent or info colour lands on the box as well
* **Fixed: with link confirmation switched off, a link went to the system app chooser instead of the app chosen to open it — and that chooser could not even offer the chosen app.** Android leaves a handler that is not an approved link handler for the domain out of a general web-intent chooser, while an intent carrying `setPackage` reaches it directly, so a link cleaner picked in the dialog was unreachable by construction and nothing said why. The branch that runs when no dialog is shown is reachable for two different reasons and was treating them as one: either confirmation is off globally, or this one host is exempt from it. The two per-host instructions it consults are written only by the open-link dialog, and only as the other half of an exemption — its "do not ask again" checkbox together with one of its buttons. Both confirmation toggles then clear every per-host exemption but leave those instructions behind, so a host can keep an order to use the system chooser long after the exemption that recorded it is gone. With "Remove tracking parameters by default" on it is worse still, because the dialog hides the very checkboxes that could correct the stored choice, leaving it unreachable as well as stale. Both reads are now gated on the exemption actually being the reason for landing there; with confirmation off globally the only instruction the user has given is the global Open-with choice, which is what gets used. A stale key goes inert without being deleted, so per-host exemptions that are still in force keep working exactly as before

### 1.2333+008 — on FairEmail 1.2333

* **Fixed: a restore reported 0/0 for its whole length.** The bytes were counted correctly all along and thrown away at the seam. A progress broadcast carries `current`, `total` and `unit`, which is what the automation contract defines and what 応用管理 reads, plus an additive `bytes` extra for a caller that can show a byte figure beside an item count. The export path fills both, because it reports once per category as it goes; the import path filled only the extra, because nothing reports a category while an archive is still being spooled. So every line left reading zero of zero while tens of megabytes went past. The spool now reports through the fields that are actually read, with the total left at zero because a descriptor the caller opened has no length this app may ask for — it can be a pipe, and an invented total is worse than none
* **A restore now counts the whole way through, not only while the archive arrives.** Once the transfer ended the import took no progress sink at all, so from there to the terminal reply the only thing on the wire was the heartbeat repeating the last byte figure — and a repeated number cannot be told apart from a dead app, at exactly the point where the longer half of the work begins. It now reports the way the export already did: one step per finished category, a line per account as it is worked on, and a message counter through the mail store — the index records as they are read, then each message as its payload entries come past
* The handover from receiving to restoring gets a line of its own, sent **before** the read rather than after it: pulling the export JSON out of the archive and parsing it runs to seconds on a large backup, and that stretch used to be silent. Two of the counters have no denominator, and inventing one would be worse than leaving it out — the message index is JSON Lines read as a stream, so its length is known only at the last line, and counting it first would mean decompressing the whole index twice. The payload pass does have a real total, and it counts the numbering the archive itself carries rather than what this device decided to keep: a message dropped for a folder that is not here still went past
* **Fixed: three copy loops ended on a read of zero bytes rather than at end of stream.** A read of zero is permitted without meaning a stream is finished, so the natural test can take a pause for an ending and produce a short copy — an archive that stops early, or an attachment written out under its full name holding only part of its contents. Nothing throws, and the restore then reports success over a truncated file, which is the worst shape this defect can take. Neither stream is likely to do it in practice, but a correct restore should not rest on that

### 1.2333+006 — on FairEmail 1.2333

* **Fixed: a restore through the data door silently threw away the local mail store.** 応用管理 names no categories on an import, and the import read that as the *export* default set — the one the app falls back to when nobody has chosen, which leaves the mail out because it is large. So a 52 MB archive whose owner had deliberately asked for the mail came back as its eight small settings categories, and the door replied success. A restore that quietly returns less than was backed up is the same failure as a truncated archive, only quieter, and it cannot be told from a good restore until the day it matters. Naming nothing now means everything the archive carries; a caller that does name categories still narrows, never widens
* **Fixed: a backup described itself as holding less than it did.** The `describe` header listed only the default categories, so the local mail never appeared in the list a backup app stores beside the archive and shows you. Worse, that list is paired position by position with the per-category sizes measured inside the archive, so a list short by one did not merely lose a row — every size from the missing category onward was printed against the wrong label. The header now answers the whole catalogue, which is what it was always meant to be: what this app *can* export, not what one particular backup chose
* **Split the local mail into two categories — 「Local emails (bodies)」 and 「Email attachments」 — and both now start ticked.** Measured on a real backup, 1,088 message bodies came to 45.0 MB and 286 attachment payloads to 46.3 MB; attachments are already-compressed formats, so they are rather more than half the archive. Keeping them as one category meant the only way to leave the weight out was to leave the mail out, which is why the mail store shipped unticked and the ordinary backup of a mail client held no mail
* Attachment **rows** always travel with the message index whatever is chosen, so a bodies-only backup still knows which mail has attachments; only the payloads are optional. Attachments cannot travel alone, because without the index there is nothing to attach a payload to
* On import an attachment is marked **not available until its payload has actually been written**, with the size taken from the file on disk rather than from the record. The row carried "available" across from the export, which would have left attachments the app believed it held, could not open, and would never fetch again; anything that does not arrive is now downloaded from the server the first time it is opened
* The archive format moves to **2** because the manifest vocabulary gained a category id, while the oldest readable format stays at **1**. Every backup written before the split names only 「messages」 and has the payloads inside it, so payloads are taken unless an archive itself declares the category separately and the caller left it out — reading the selection literally there would have dropped every attachment in every existing backup, which is the failure the split exists to prevent
* **Fixed: the automation worker could die without telling anyone.** It took its wakelock in two statements above its own `try`, and an executor swallows whatever escapes a task into a result nobody reads — so a failure there ended the job with no reply, no progress and no log line, which from the calling app looks exactly like an app that accepted the job and then never ran it, and costs it its whole ten-minute silence budget before it gives up. Nothing now runs outside the catch, and a missing power manager is logged and worked around rather than fatal

### 1.2333+004 — on FairEmail 1.2333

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

### 1.2333+001 — on FairEmail 1.2333

* Rebased the fork onto upstream FairEmail 1.2333 (S/MIME gains support for auth-enveloped-data, together with fixed class cast exceptions, better recipient information handling, and a stop on storing root certificates that are already known; rule expression conditions gain the `startswith`, `endswith` and `jpath` operators, and a rule that throws now names itself in the exception; the AI layer was reworked, with Gemini migrated to the OpenAI compatible API, a model selector and a maximum tokens option added, error reporting added, the system prompt skipped for AI conditions, and notifications held back while a summary is generated; experimental Gadgetbridge support; a GMX check with its own time limit and tag; the MiniDNS customisation dropped in favour of the stock library; spacing disabled for the tabular view; the LAN snackbar made dismissible; Gradle updated to 9.7.1; refreshed FAQ and translations)
* No fork-specific changes this round; the custom theme, colour roles, per-role fonts, the folded two-line subject, the UI page with its export/import and headless automation surface, and the unconditional Pro unlock all carry over unchanged

### 1.2332+001 — on FairEmail 1.2332

* Rebased the fork onto upstream FairEmail 1.2332 (a Jsoup crash in the reformatted message view is prevented on Android 6, where the ICU charset decoder threw `IllegalArgumentException: Bad position` part way through a streamed parse, by reading the stream into memory and parsing the string instead; Rackspace is recognised as a provider; the Android Gradle plugin moves to 9.3.2; refreshed FAQ and translations)
* No fork-specific changes this round; the custom theme, colour roles, per-role fonts, the folded two-line subject, the UI page with its export/import and headless automation surface, and the unconditional Pro unlock all carry over unchanged

### 1.2331+001 — on FairEmail 1.2331

* Rebased the fork onto upstream FairEmail 1.2331 (support for PGPony; the real submitter is decoded from `@mozmail.com` masked addresses, so Firefox Relay mail shows who actually sent it; an address that looks suspicious is now shown in the personal field, and the earlier behaviour of showing the email address whenever the display name contained one was reverted; relaxed qmail and nullmailer checks; debug code removed; refreshed public suffix list, FAQ and translations)
* No fork-specific changes this round; the custom theme, colour roles, per-role fonts, the folded two-line subject, the UI page with its export/import and headless automation surface, and the unconditional Pro unlock all carry over unchanged

### 1.2330+001 — on FairEmail 1.2330

* Rebased the fork onto upstream FairEmail 1.2330 (the message language is now available as an expression condition in rules, rule regular expressions are validated before they are saved, and the bundled libraries were refreshed: Jsoup 1.23.1, EvalEx 3.7.0, BouncyCastle 1.85, ez-vcard 0.12.2, MiniDNS 1.1.1, JsonPath 3.0.0 and core library desugaring 2.1.5)
* No fork-specific changes this round; the custom theme, colour roles, per-role fonts, the folded two-line subject, the UI page with its export/import and headless automation surface, and the unconditional Pro unlock all carry over unchanged

### 1.2329+001 — on FairEmail 1.2329

* Rebased the fork onto upstream FairEmail 1.2329 (message rendering now ignores CSS colour schemes and the `prefers-color-scheme: dark` rule, so a sender stylesheet can no longer drag its own dark palette across the custom theme, and CSS media-list results are cached while a message is styled, which cuts the repeated matching on style-heavy mail; a settings button on the notification-permission dialog; a guard against reading a contact-picker cursor that returns no columns; refreshed public suffix list, Brave debounce list, AndroidX libraries and translations)
* No fork-specific changes this round; the custom theme, colour roles, per-role fonts, the folded two-line subject, the UI page with its export/import and headless automation surface, and the unconditional Pro unlock all carry over unchanged

### 1.2328+002 — on FairEmail 1.2328

* Rebased the fork onto upstream FairEmail 1.2328 (an inset for the display cutout and medium list spacing by default, a VPN list button, the Thundermail provider, a corrected default Gemini model name, refreshed S/MIME root certificates, PSL and Brave debounce list, an NPE guard, and refreshed translations)
* The fork build number is now **zero padded to three digits** in the version name, so this build reads `1.2328+002` rather than `1.2328+2`. Build lists and APK file names in the directories shared with the other sideloaded apps now sort in build order instead of lexically, where build 10 would otherwise land ahead of build 2. The padding is confined to the version name; the version code arithmetic is unchanged, and the update check still ignores everything after the plus sign
* No other fork-specific changes this round; the custom theme, colour roles, per-role fonts, the folded two-line subject, the UI page with its export/import and headless automation surface, and the unconditional Pro unlock all carry over unchanged

### 1.2327+1 — on FairEmail 1.2327

* Rebased the fork onto upstream FairEmail 1.2327 (collapsed inline attachments in the message editor, a "Sort on synchronized" option in the folder list, send-service and unified-widget fixes, refreshed translations, updated build tools — Android Gradle plugin 9.3.1)
* No fork-specific changes this round; the custom theme, colour roles, per-role fonts, the folded two-line subject, the UI page with its export/import and headless automation surface, and the unconditional Pro unlock all carry over unchanged

### 1.2326+8 — on FairEmail 1.2326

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

### 1.2326+7 — on FairEmail 1.2326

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

### 1.2326+5 — on FairEmail 1.2326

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

### 1.2326+1 — on FairEmail 1.2326

* Rebased the fork onto upstream FairEmail 1.2326 (updated S/MIME root certificates, refreshed public suffix list, inline local network permission requests with a warning, crash and NPE fixes, markdown improvements, AndroidX updates)
* No fork-specific changes this round; the custom theme, colour roles, per-role fonts, the folded two-line subject, and the unconditional Pro unlock all carry over unchanged

### 1.2325+4 — on FairEmail 1.2325

* Unlocked every Pro feature unconditionally: isPro now always returns true, so all convenience and advanced features are enabled without an activation code (FairEmail is GPLv3 and this is a personal build)
* Removed the Pro activation salt pin, which is no longer needed now that Pro is unlocked directly rather than through a validated activation response
* Hid the purchase section on the Pro features screen: the supporting-development intro, the buy button and price, the family and restore hints, and the support and consume buttons are gone, leaving the activated status, the export settings button, and the list of Pro features

### 1.2325+1 — on FairEmail 1.2325

* Rebased the fork onto upstream FairEmail 1.2325 (Migadu IMAP workaround, batch importing of S/MIME public keys, shared-filename sanitising, updated public suffix list)
* No fork-specific changes this round; the custom theme, colour roles, per-role fonts, and the folded two-line subject all carry over unchanged

### 1.2324+1 — on FairEmail 1.2324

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

---

## Changelog

&#x1F30E; [Google Translate](https://translate.google.com/translate?sl=en&u=https%3A%2F%2Fgithub.com%2FM66B%2FFairEmail%2Fblob%2Fmaster%2FCHANGELOG.md)

### Notices

<br>

People keep asking me to add new, often exotic, features to the app, to whom I often say "no", and other people complain about too many features.
Both groups of people leave bad reviews for this, which is frustrating, also because there are already enough bad reviews for the wrong reasons
(email server problems, which unfortunately happen too often, etc.).
The main problem is that more features now make more people unhappy than happy.
Therefore, [the rules for new features](https://github.com/M66B/FairEmail/blob/master/FAQ.md#get-support) will be strictly followed from today.

You can track the development of the average Play Store rating [here](https://email.faircode.eu/status/rating.html).
Unfortunately, the average rating is consistently dropping, and that is not exactly motivating.
Server problems are usually the cause of bad reviews.

No worries, the app will [continue to be maintained](https://github.com/M66B/FairEmail/commits/) and supported as usual.

<br>

Google requires FairEmail to undergo an annual [CASA](https://appdefensealliance.dev/casa) security audit,
which must be conducted by an authorized assessor (this year [TAC Security](https://casa.tacsecurity.com/site/home)).
Besides being time-consuming, this is no longer free as of this year.
This is one of the reasons why the app cannot be completely free, meaning some features must be paid for in order to pay for an annual security audit.
To be clear, nothing will be changed for now.

The security audit (2026) revealed no problems, so Google accounts [can continue to be used](https://support.google.com/cloud/answer/13464325) as usual for a year.

<br>

For support you can use [the contact form](https://contact.faircode.eu/?product=fairemailsupport).

### [Elopteryx](https://en.wikipedia.org/wiki/Elopteryx)

### Next version (Work in progress)

### 1.2344 2026-12-12

* Added Post Quantum Encryption only option (connection settings tab page)
* Improved original message view scrolling
* Small improvements and minor bug fixes
* Bouncy Castle to [version 1.87](https://www.bouncycastle.org/resources/new-release-bouncy-castle-java-1-87/)
* Updated [Public Suffix List](https://github.com/publicsuffix/list)
* Updated [translations](https://crowdin.com/project/open-source-email)

### 1.2343 2026-12-01 *

* Fixed a regression
* Small improvements and minor bug fixes
* Updated [Public Suffix List](https://github.com/publicsuffix/list)

### 1.2342 2026-11-26 *

* Fixed S/MIME encrypt-only
* Fixed searching for Xiaomi HyperOS 4
* Hardened security
* Small improvements and minor bug fixes
* Updated [AndroidX](https://developer.android.com/jetpack/androidx/versions/all-channel)
* Updated [Public Suffix List](https://github.com/publicsuffix/list)
* Updated [translations](https://crowdin.com/project/open-source-email)

### 1.2341 2026-11-13 *

* Small improvements and minor bug fixes
* Updated [Public Suffix List](https://github.com/publicsuffix/list)
* Updated [S/MIME root certificates](https://wiki.mozilla.org/CA/Included_Certificates)
* Updated [translations](https://crowdin.com/project/open-source-email)

### 1.2340 2026-11-09

* Fixed all reported issues
* Small improvements and minor bug fixes
* Updated [AndroidX](https://developer.android.com/jetpack/androidx/versions/all-channel)
* Updated [Public Suffix List](https://github.com/publicsuffix/list)
* Updated [translations](https://crowdin.com/project/open-source-email)

### 1.2339 2026-10-24

* Fixed all reported issues
* Small improvements and minor bug fixes
* Added support for [RFC 2392](https://www.rfc-editor.org/info/rfc2392/)
* Updated [MiniDNS](https://github.com/minidns/minidns) to version 1.1.3
* Updated [Public Suffix List](https://github.com/publicsuffix/list)
* Updated [S/MIME root certificates](https://wiki.mozilla.org/CA/Included_Certificates)
* Updated [translations](https://crowdin.com/project/open-source-email)

### 1.2338 2026-10-02

* Fixed all reported issues
* Small improvements and minor bug fixes
* Updated [Public Suffix List](https://github.com/publicsuffix/list)
* Updated [translations](https://crowdin.com/project/open-source-email)

### 1.2337 2026-09-16

* Added demo accounts to comply with Play Store policies

### 1.2336 2026-09-16

* Fixed bugs in new features
* Small improvements and minor bug fixes

### 1.2335 2026-09-16

* Changed FAQ base URI because Microsoft incorrectly blocks [https://m66b.github.io/FairEmail/](https://m66b.github.io/FairEmail/)

### 1.2334 2026-09-16

* Fixed all reported issues
* Added drag and drop to address bubbles
* Added *via*, *submitter*, *cc*, *bcc* and *replyto* to [expression conditions](https://github.com/M66B/FairEmail/blob/master/FAQ.md#expression_conditions)
* Updated [Public Suffix List](https://github.com/publicsuffix/list)
* Updated [translations](https://crowdin.com/project/open-source-email)

### 1.2333 2026-09-01

* Added support for S/MIME [auth-enveloped-data](https://www.rfc-editor.org/info/rfc5083/)
* Added three new operators to [expression conditions](https://github.com/M66B/FairEmail/blob/master/FAQ.md#expression_conditions)
* Updated gradle to version 9.7.1
* Small improvements and minor bug fixes
* Updated [translations](https://crowdin.com/project/open-source-email)

### 1.2332 2026-08-24 *

* Fixed reformatted view for Android 6
* Small improvements and minor bug fixes
* Updated [translations](https://crowdin.com/project/open-source-email)

### 1.2331 2026-08-22

* Improved support for [PGPony](https://github.com/norsehorse-dev/PGPonyAndroid) as an alternative to [OpenKeychain](https://github.com/open-keychain/open-keychain)
* Small improvements and minor bug fixes
* Updated [Public Suffix List](https://github.com/publicsuffix/list)

### 1.2330 2026-08-20

* Added message language to [expression conditions](https://github.com/M66B/FairEmail/blob/master/FAQ.md#expression_conditions)
* Updated [Jsoup](https://jsoup.org/news/) to version 1.23.1
* Updated [EvalEx](https://github.com/ezylang/EvalEx/releases) to version 3.7.0
* Updated [BouncyCastle](https://www.bouncycastle.org/news/) to version 1.85
* Updated [ez-vcard](https://github.com/mangstadt/ez-vcard) to version 0.12.2
* Updated [MiniDNS](https://github.com/MiniDNS/minidns) to version 1.1.1
* Updated [JsonPath](https://github.com/json-path/JsonPath) to version 3.0.0

### 1.2329 2026-08-17

* Performance improvements reformatted message view
* Small improvements and minor bug fixes
* Updated [AndroidX](https://developer.android.com/jetpack/androidx/versions/all-channel)
* Updated [Public Suffix List](https://github.com/publicsuffix/list)
* Updated [Brave's debounce list](https://github.com/brave/brave-browser/wiki/Debouncing)
* Updated [translations](https://crowdin.com/project/open-source-email)

### 1.2328 2026-08-07

* Added inset for display cut outs
* Added [OAuth for Thundermail](https://github.com/thunderbird/thunderbird-accounts/issues/1124)
* Small improvements and minor bug fixes
* Updated [Public Suffix List](https://github.com/publicsuffix/list)
* Updated [S/MIME root certificates](https://wiki.mozilla.org/CA/Included_Certificates)
* Updated [Brave's debounce list](https://github.com/brave/brave-browser/wiki/Debouncing)
* Updated [translations](https://crowdin.com/project/open-source-email)

### 1.2327 2026-07-31

* Fixed all reported bugs
* Collapsed inline attachments in the message editor
* Small improvements and minor bug fixes
* Updated build tools
* Updated [translations](https://crowdin.com/project/open-source-email)

### 1.2326 2026-07-21

* Added helpers to grant [local network permission](https://github.com/M66B/FairEmail/blob/master/FAQ.md#faq210)
* Added [type="cite"](https://bugzilla.mozilla.org/show_bug.cgi?id=183219#c50) to blockquotes
* Added placeholders to reply-to, and default CC and BCC addresses, see [the FAQ](https://github.com/M66B/FairEmail/blob/master/FAQ.md#faq9)
* Enabled [Certificate Transparency](https://en.wikipedia.org/wiki/Certificate_Transparency) for non Play Store builds
* Fixed character set for sending text files in some cases
* Small improvements and minor bug fixes
* Updated [Public Suffix List](https://github.com/publicsuffix/list)
* Updated [S/MIME root certificates](https://wiki.mozilla.org/CA/Included_Certificates)
* Updated [translations](https://crowdin.com/project/open-source-email)

### 1.2325 2026-07-04

* Fixed a [security issue](https://github.com/M66B/FairEmail/security/advisories/GHSA-w92m-2v27-mvg9)
* Added workaround for Migadu IMAP server bug
* Allowed batch importing of S/MIME public keys
* Small improvements and minor bug fixes
* Updated [Public Suffix List](https://github.com/publicsuffix/list)
* Updated [translations](https://crowdin.com/project/open-source-email)

### 1.2324 2026-06-30

* Fixed regression in reformatted message view
* Small improvements and minor bug fixes

### 1.2323 2026-06-29

* Fixed insets of two row/column mode and undo bar
* Small improvements and minor bug fixes
* Updated [Public Suffix List](https://github.com/publicsuffix/list)
* Updated [S/MIME root certificates](https://wiki.mozilla.org/CA/Included_Certificates)
* Updated [translations](https://crowdin.com/project/open-source-email)

### 1.2322 2026-06-15

* Updated [IPAddress library](https://seancfoley.github.io/IPAddress/) to fix an issue
* Small improvements and minor bug fixes
* Updated [Public Suffix List](https://github.com/publicsuffix/list)
* Updated [translations](https://crowdin.com/project/open-source-email)

### 1.2321 2026-06-11

* Fixed search dialog crashing on Android 12 and before

### 1.2320 2026-06-10

* Disabled Certificate Transparency because of [unsupported library](https://github.com/appmattus/certificatetransparency) causing errors
* Option to modify a search query (tap on the title in the top action bar)
* Small improvements and minor bug fixes
* Updated [Public Suffix List](https://github.com/publicsuffix/list)
* Updated [translations](https://crowdin.com/project/open-source-email)

### 1.2319 2026-06-06

* Fixed [XSS](https://github.com/M66B/FairEmail/security/advisories/GHSA-r8ff-qr7g-pvw6) for [AMP Email](https://amp.dev/about/email)
* Small improvements and minor bug fixes
* Updated [translations](https://crowdin.com/project/open-source-email)

### 1.2318 2026-05-30

* Fixed Italian translation
* Small improvements and minor bug fixes
* Updated [Public Suffix List](https://github.com/publicsuffix/list)
* Updated [translations](https://crowdin.com/project/open-source-email)

### 1.2317 2026-05-27

* Fixed all reported issues
* Added button to request local network permission (Android 17 and later)
* Compiling with Java 21
* Small improvements and minor bug fixes
* Updated [Public Suffix List](https://github.com/publicsuffix/list)
* Updated [translations](https://crowdin.com/project/open-source-email)

### 1.2316 2026-05-13

* Adapted for [Android 17](https://developer.android.com/about/versions/17)
* Dropped support for Android 5 Lollipop (the Android support libraries do not support this anymore either)
* Added searching for important messages
* Small improvements and minor bug fixes
* Updated [NDK](https://developer.android.com/ndk/downloads)
* Updated [BouncyCastle](https://www.bouncycastle.org/)
* Updated [AndroidX](https://developer.android.com/jetpack/androidx/versions/all-channel)
* Updated [translations](https://crowdin.com/project/open-source-email)

### [Diuqin](https://en.wikipedia.org/wiki/Diuqin)

### 1.2315 2026-04-27 *

* Fixed all reported bugs
* Limit the width of images to the screen width on the receiver side
* Small improvements and minor bug fixes
* Updated [CommonMark](https://github.com/commonmark/commonmark-java)
* Updated [Public Suffix List](https://github.com/publicsuffix/list)
* Updated [S/MIME root certificates](https://wiki.mozilla.org/CA/Included_Certificates)
* Updated [translations](https://crowdin.com/project/open-source-email)

### 1.2314 2026-03-28

* Fixed all reported bugs
* Added [EXTERNAL](https://datatracker.ietf.org/doc/html/rfc4959) authentication method
* Small improvements and minor bug fixes
* Updated [BouncyCastle](https://www.bouncycastle.org/)
* Updated [translations](https://crowdin.com/project/open-source-email)
* Updated [Public Suffix List](https://github.com/publicsuffix/list)
* Updated [Brave's debounce list](https://github.com/brave/brave-browser/wiki/Debouncing)

### 1.2313 2026-03-08

* Fixed all reported bugs
* Small improvements and minor bug fixes
* Updated [translations](https://crowdin.com/project/open-source-email)
* Updated [Public Suffix List](https://github.com/publicsuffix/list)

### 1.2312 2026-02-16 #

* Fixed all reported bugs
* Small improvements and minor bug fixes
* Updated [translations](https://crowdin.com/project/open-source-email)
* Updated [Public Suffix List](https://github.com/publicsuffix/list)

### 1.2311 2026-02-07

* Fixed all reported bugs
* Small improvements and minor bug fixes
* Updated [translations](https://crowdin.com/project/open-source-email)
* Updated [Public Suffix List](https://github.com/publicsuffix/list)

### 1.2310 2026-01-20

* Fixed crash on older Android versions

### 1.2309 2026-01-20

* Added option for line spacing
* Performance optimizations
* Accessibility improvements
* Small improvements and minor bug fixes
* Updated [translations](https://crowdin.com/project/open-source-email)

### 1.2308 2025-12-24

* Added undo to swipe to hide
* Added Roboto monospace font for devices without monospace font
* Small improvements and minor bug fixes
* Updated build tools
* Updated [translations](https://crowdin.com/project/open-source-email)
* Updated [Public Suffix List](https://github.com/publicsuffix/list)

### 1.2307 2025-12-15

* Fixed message list widget flickering on some devices
* Added option to select space between messages (display settings tab page)
* Small improvements and minor bug fixes
* Updated [translations](https://crowdin.com/project/open-source-email)
* Updated [AndroidX](https://developer.android.com/jetpack/androidx/versions/all-channel)
* Updated [Public Suffix List](https://github.com/publicsuffix/list)

### 1.2306 2025-12-02 *

* Fixed scroll issues with the original message view

### 1.2305 2025-12-01

* Fixed deleting Gmail labels

### 1.2304 2025-11-28

* Fixed all reported bugs
* Small improvements and minor bug fixes
* Updated [Public Suffix List](https://github.com/publicsuffix/list)

### 1.2303 2025-11-25

* Fixed all reported bugs
* Small improvements and minor bug fixes
* Added resizing of HEIC/HEIF encoded images (Android 9 or later only)
* Updated [translations](https://crowdin.com/project/open-source-email)
* Updated [Public Suffix List](https://github.com/publicsuffix/list)
* Updated [Brave's debounce list](https://github.com/brave/brave-browser/wiki/Debouncing)

### 1.2302 2025-10-30

* Fixed all reported bugs
* Updated [translations](https://crowdin.com/project/open-source-email)
* Updated [Public Suffix List](https://github.com/publicsuffix/list)

### 1.2301 2025-10-23

* Fixed all reported bugs
* Updated [translations](https://crowdin.com/project/open-source-email)
* Updated [Public Suffix List](https://github.com/publicsuffix/list)

### [Ceratonykus](https://en.wikipedia.org/wiki/Ceratonykus)

### 1.2300 2025-10-06

* Fixed all reported bugs
* Added collapsible attachments for the message editor
* Updated [S/MIME root certificates](https://wiki.mozilla.org/CA/Included_Certificates)
* Updated [translations](https://crowdin.com/project/open-source-email)

### 1.2299 2025-09-30 *

* Fixed all reported bugs
* Small improvements and minor bug fixes
* Updated [AndroidX](https://developer.android.com/jetpack/androidx/versions/all-channel)
* Updated [Public Suffix List](https://github.com/publicsuffix/list)

### 1.2298 2025-09-22

* Added support for Open Xchange flag colors
* Improved scroll behavior of original message view for most devices
* Small improvements and minor bug fixes
* Updated [Public Suffix List](https://github.com/publicsuffix/list)

### 1.2297 2025-09-18

* Fixed all reported bugs
* Small improvements and minor bug fixes
* Updated [BouncyCastle](https://www.bouncycastle.org/)
* Updated [Public Suffix List](https://github.com/publicsuffix/list)
* Updated [translations](https://crowdin.com/project/open-source-email)

### 1.2296 2025-09-12

* Fixed all reported bugs
* Small improvements and minor bug fixes
* Updated [AndroidX](https://developer.android.com/jetpack/androidx/versions/all-channel)
* Updated [Public Suffix List](https://github.com/publicsuffix/list)
* Updated [translations](https://crowdin.com/project/open-source-email)

### 1.2295 2025-09-01 *

* Fixed scroll issues with delayed marking read
* Fixed selecting messages when swiping a message

### 1.2294 2025-08-30

* One-click unsubscribe improvements
* Small improvements and minor bug fixes
* Updated [Public Suffix List](https://github.com/publicsuffix/list)
* Updated [translations](https://crowdin.com/project/open-source-email)

### 1.2293 2025-08-25

* One-click unsubscribe improvements
* Small improvements and minor bug fixes
* Updated [Public Suffix List](https://github.com/publicsuffix/list)
* Updated [translations](https://crowdin.com/project/open-source-email)

### 1.2292 2025-08-18 *

* Fixed unchanged external drafts being saved
* Added support for "one-click" unsubscribe
* Small improvements and minor bug fixes
* Updated [AndroidX](https://developer.android.com/jetpack/androidx/versions/all-channel)

### 1.2291 2025-08-13

* Small improvements and minor bug fixes
* Updated [Public Suffix List](https://github.com/publicsuffix/list)

### 1.2290 2025-08-11

* Fixed all reported bugs
* A conversation will be important if any message is marked important
* Small improvements and minor bug fixes
* Updated [Public Suffix List](https://github.com/publicsuffix/list)
* Updated [translations](https://crowdin.com/project/open-source-email)

### 1.2289 2025-08-02

* Fixed all reported bugs
* Small improvements and minor bug fixes
* Updated [Brave's debounce list](https://github.com/brave/brave-browser/wiki/Debouncing)
* Updated [AndroidX](https://developer.android.com/jetpack/androidx/versions/all-channel)
* Updated [Public Suffix List](https://github.com/publicsuffix/list)
* Updated [translations](https://crowdin.com/project/open-source-email)

### 1.2288 2025-07-21

* Fixed status bar color in some cases
* Updated [Public Suffix List](https://github.com/publicsuffix/list)
* Updated [translations](https://crowdin.com/project/open-source-email)

### 1.2287 2025-07-17

* Resolved all reported bugs
* Small improvements and minor bug fixes
* Updated [S/MIME root certificates](https://wiki.mozilla.org/CA/Included_Certificates)
* Updated [Public Suffix List](https://github.com/publicsuffix/list)
* Updated [translations](https://crowdin.com/project/open-source-email)

### 1.2286 2025-07-04 *

* Fixed workaround for multiple inboxes

### 1.2285 2025-07-04

* Fixed workaround for incorrectly shared files

### 1.2284 2025-07-02

* Added filtering out unread / starred messages
* Added workaround for incorrectly shared files (Xiaomi gallery)
* Small improvements and minor bug fixes
* Updated [Public Suffix List](https://github.com/publicsuffix/list)
* Updated [translations](https://crowdin.com/project/open-source-email)

### 1.2283 2025-06-21 *

* Disabled Certficate Transparency because Google broke it. 'Thanks' for all the 1-star ratings :-(
* Small improvements and minor bug fixes
* Updated [translations](https://crowdin.com/project/open-source-email)

### 1.2282 2025-06-20

* Small improvements and minor bug fixes
* Updated [AndroidX](https://developer.android.com/jetpack/androidx/versions/all-channel)
* Updated [Public Suffix List](https://github.com/publicsuffix/list)
* Updated [translations](https://crowdin.com/project/open-source-email)

### 1.2281 2025-06-18

* Added dropping files/images into the message editor
* Small improvements and minor bug fixes
* Updated [Public Suffix List](https://github.com/publicsuffix/list)
* Updated [translations](https://crowdin.com/project/open-source-email)

### 1.2280 2025-06-10

* Fixed mime type of shared files
* Small improvements and minor bug fixes
* Updated [Public Suffix List](https://github.com/publicsuffix/list)
* Updated [translations](https://crowdin.com/project/open-source-email)

### 1.2279 2025-06-09

* Added auto-reset of PGP keys
* Small improvements and minor bug fixes
* Updated [AndroidX](https://developer.android.com/jetpack/androidx/versions/all-channel)
* Updated [Public Suffix List](https://github.com/publicsuffix/list)
* Updated [translations](https://crowdin.com/project/open-source-email)

### 1.2278 2025-06-05

* Added option to limit the width only when resizing images
* Added support for separate S/MIME sign/encrypt certificates, see [the FAQ](https://github.com/M66B/FairEmail/blob/master/FAQ.md#faq12) for details
* Small improvements and minor bug fixes
* Updated [AndroidX](https://developer.android.com/jetpack/androidx/versions/all-channel)
* Updated [Public Suffix List](https://github.com/publicsuffix/list)
* Updated [translations](https://crowdin.com/project/open-source-email)

### 1.2277 2025-05-28

* Small improvements and minor bug fixes
* Updated [AndroidX](https://developer.android.com/jetpack/androidx/versions/all-channel)
* Updated [Public Suffix List](https://github.com/publicsuffix/list)
* Updated [translations](https://crowdin.com/project/open-source-email)

### 1.2276 2025-05-07 *

* Removed TTS from the Play Store version (only) due to Play Store policies
* Removed external intents from the Play Store version (only) due to Play Store policies
* Small improvements and minor bug fixes
* Updated [translations](https://crowdin.com/project/open-source-email)

### 1.2275 2025-05-06

* Added Mozilla CA S/MIME certificates
* Fixed navigation bar color in some cases
* Small improvements and minor bug fixes
* Updated [Public Suffix List](https://github.com/publicsuffix/list)
* Updated [translations](https://crowdin.com/project/open-source-email)

### 1.2274 2025-04-24 *

* Small improvements and minor bug fixes
* Updated [AndroidX](https://developer.android.com/jetpack/androidx/versions/all-channel)
* Updated [Public Suffix List](https://github.com/publicsuffix/list)
* Updated [translations](https://crowdin.com/project/open-source-email)

### 1.2273 2025-04-23

* Removed Bugsnag
* Small improvements and minor bug fixes
* Updated [AndroidX](https://developer.android.com/jetpack/androidx/versions/all-channel)
* Updated [Public Suffix List](https://github.com/publicsuffix/list)
* Updated [translations](https://crowdin.com/project/open-source-email)

### 1.2272 2025-04-08 *

* Fixed back gestures for Hyper OS
* Small improvements and minor bug fixes
* Updated [translations](https://crowdin.com/project/open-source-email)

### 1.2271 2025-04-08

* Added option for narrow color stripes
* Small improvements and minor bug fixes
* Updated [Public Suffix List](https://github.com/publicsuffix/list)
* Updated [translations](https://crowdin.com/project/open-source-email)

### 1.2270 2025-03-31

* Fixed widgets for some Android variants
* Small improvements and minor bug fixes
* Updated [Public Suffix List](https://github.com/publicsuffix/list)
* Updated [translations](https://crowdin.com/project/open-source-email)

### 1.2269 2025-03-27

* Fixed all reported issues
* Targeting Android 16 Baklava
* Added optional TTS button / notification action
* Improved accessibility
* Small improvements and minor bug fixes
* Updated [AndroidX](https://developer.android.com/jetpack/androidx/versions/all-channel)
* Updated [Public Suffix List](https://github.com/publicsuffix/list)
* Updated [translations](https://crowdin.com/project/open-source-email)

### 1.2268 2025-03-14 *

* Fixed delayed marking read
* Small improvements and minor bug fixes
* Updated [translations](https://crowdin.com/project/open-source-email)

### 1.2267 2025-03-12

* Reverted to [ShortcutBadger](https://github.com/leolin310148/ShortcutBadger)
* Small improvements and minor bug fixes
* Updated [translations](https://crowdin.com/project/open-source-email)

### 1.2266 2025-03-11

* Fixed all reported issues
* Small improvements and minor bug fixes
* Updated [translations](https://crowdin.com/project/open-source-email)

### 1.2265 2025-03-07

* Fixed all reported issues
* Switched to [ShortcutBadgerX](https://github.com/kibotu/ShortcutBadgerX)
* Small improvements and minor bug fixes
* Updated build tools (Android Studio, gradle)
* Updated [Public Suffix List](https://github.com/publicsuffix/list)
* Updated [translations](https://crowdin.com/project/open-source-email)

### [Barsboldia](https://en.wikipedia.org/wiki/Barsboldia)

### 1.2264 2025-03-03

* Fixed saving drafts on the server in some circumstances
* Fixed VPN-only account option not being applied always
* Added mark-read option to hide rule action
* Small improvements and minor bug fixes
* Updated [translations](https://crowdin.com/project/open-source-email)

### 1.2263 2025-03-01

* Fixed all reported bugs
* Added S/MIME encrypt-only
* Small improvements and minor bug fixes
* Updated [AndroidX](https://developer.android.com/jetpack/androidx/versions/all-channel)
* Updated [Public Suffix List](https://github.com/publicsuffix/list)
* Updated [translations](https://crowdin.com/project/open-source-email)

### 1.2262 2025-01-30

* Fixed deleting sent messages in some cases

### 1.2261 2025-01-30

* Released [expression conditions](https://github.com/M66B/FairEmail/blob/master/FAQ.md#expression_conditions) as non-experimental
* Small improvements and minor bug fixes
* Updated [AndroidX](https://developer.android.com/jetpack/androidx/versions/all-channel)
* Updated [Public Suffix List](https://github.com/publicsuffix/list)
* Updated [translations](https://crowdin.com/project/open-source-email)

### 1.2260 2025-01-23

* Disabled viewport height limitation
* Small improvements and minor bug fixes
* Updated libraries, including [EvalEx](https://github.com/ezylang/EvalEx)
* Updated [Public Suffix List](https://github.com/publicsuffix/list)
* Updated [translations](https://crowdin.com/project/open-source-email)

### 1.2259 2025-01-16

* Added resize to basic image editor
* Added dialog box for message editor AI actions
* Added loop sound option to play sound rule actions
* Updated build tools
* Small improvements and minor bug fixes
* Updated [AndroidX](https://developer.android.com/jetpack/androidx/versions/all-channel)
* Updated [Public Suffix List](https://github.com/publicsuffix/list)
* Updated [translations](https://crowdin.com/project/open-source-email)

### 1.2258 2025-01-08 *

* Fixed S/MIME decrypt in some cases
* Small improvements and minor bug fixes
* Updated [translations](https://crowdin.com/project/open-source-email)

### 1.2257 2025-01-07

* Added sort on sender name (Android 14+ only)
* Added basic image editor (slowly tap twice on an inserted image in the message editor)
* Small improvements and minor bug fixes
* Updated [translations](https://crowdin.com/project/open-source-email)

### 1.2256 2025-01-01 *

* Happy New Year
* Fixed force light of reformatted message view
* Small improvements and minor bug fixes
* Updated [translations](https://crowdin.com/project/open-source-email)

### 1.2254 2024-12-31

* Added experimental force light for reformatted message view
* Updated libraries, including [Jsoup](https://jsoup.org/news/) and [BouncyCastle](https://www.bouncycastle.org/news/)
* Small improvements and minor bug fixes
* Updated [translations](https://crowdin.com/project/open-source-email)

### 1.2253 2024-12-23 *

* Fixed showing S/MIME digest algorithm
* Added option to select default font size for sending
* Small improvements and minor bug fixes
* Updated [translations](https://crowdin.com/project/open-source-email)

### 1.2252 2024-12-18

* Fixed in-app changelog
* Small improvements and minor bug fixes
* Updated [Public Suffix List](https://github.com/publicsuffix/list)
* Updated [translations](https://crowdin.com/project/open-source-email)

### 1.2251 2024-12-14

* Added S/MIME UTF-8 support
* Updated Brave's debounce list
* Improved internationalized email address support
* Small improvements and minor bug fixes
* Updated [Public Suffix List](https://github.com/publicsuffix/list)
* Updated [translations](https://crowdin.com/project/open-source-email)

### 1.2250 2024-12-05

* Fixed all reported bugs
* Added long press folder - mark all read
* Small improvements and minor bug fixes
* Updated build tools
* Updated [AndroidX](https://developer.android.com/jetpack/androidx/versions/all-channel)
* Updated [Public Suffix List](https://github.com/publicsuffix/list)
* Updated [translations](https://crowdin.com/project/open-source-email)

### 1.2249 2024-11-20 *

* Small improvements and minor bug fixes
* Updated [Public Suffix List](https://github.com/publicsuffix/list)
* Updated [translations](https://crowdin.com/project/open-source-email)

### 1.2248 2024-11-17

* Fixed crash on removing privacy sensitive info from images (reverted to previous EXIF library)
* Small improvements and minor bug fixes
* Updated [translations](https://crowdin.com/project/open-source-email)

### 1.2247 2024-11-16

* Small improvements and minor bug fixes
* Updated [AndroidX](https://developer.android.com/jetpack/androidx/versions/all-channel)
* Updated [translations](https://crowdin.com/project/open-source-email)

### 1.2246 2024-11-13

* Added fast *forward to*, see [the FAQ](https://github.com/M66B/FairEmail/blob/master/FAQ.md#faq125)
* Small improvements and minor bug fixes
* Updated [AndroidX](https://developer.android.com/jetpack/androidx/versions/all-channel)
* Updated [Public Suffix List](https://github.com/publicsuffix/list)
* Updated [translations](https://crowdin.com/project/open-source-email)

### 1.2245 2024-11-08

* Added manage keywords for multiple selected messages
* Small improvements and minor bug fixes
* Updated [Public Suffix List](https://github.com/publicsuffix/list)
* Updated [translations](https://crowdin.com/project/open-source-email)

### 1.2244 2024-11-01

* Fixed deleting old unread messages
* Small improvements and minor bug fixes
* Updated build tools
* Updated [translations](https://crowdin.com/project/open-source-email)

### 1.2243 2024-11-01

* Added AI interference to [expression conditions](https://github.com/M66B/FairEmail/blob/master/FAQ.md#faq71)
* Small improvements and minor bug fixes
* Updated [AndroidX](https://developer.android.com/jetpack/androidx/versions/all-channel)
* Updated [translations](https://crowdin.com/project/open-source-email)

### 1.2242 2024-10-29

* Updated MiniDNS to version 1.1.1
* Small improvements and minor bug fixes
* Updated [Public Suffix List](https://github.com/publicsuffix/list)
* Updated [translations](https://crowdin.com/project/open-source-email)

### 1.2241 2024-10-24

* Fixed interaction sharing email / biometric authentication
* Added trash/archive to swipe/ask popup menu
* Added confirmation for signature deletion
* Small improvements and minor bug fixes
* Updated [Public Suffix List](https://github.com/publicsuffix/list)
* Updated [translations](https://crowdin.com/project/open-source-email)

### 1.2240 2024-10-19

* Fixed newlines for messages sent with Outlook 2024

### 1.2239 2024-10-18

* Fixed workaround for invalid PGP messages
* Small improvements and minor bug fixes
* Updated [Public Suffix List](https://github.com/publicsuffix/list)
* Updated [translations](https://crowdin.com/project/open-source-email)

### 1.2238 2024-10-17

* Fixed zooming with always shown inline images
* Added copying of POP3 accounts
* Removed inline build of MiniDNS
* Small improvements and minor bug fixes
* Updated [AndroidX](https://developer.android.com/jetpack/androidx/versions/all-channel)
* Updated [Public Suffix List](https://github.com/publicsuffix/list)
* Updated [translations](https://crowdin.com/project/open-source-email)

### 1.2237 2024-10-14

* Small improvements and minor bug fixes
* Updated [Public Suffix List](https://github.com/publicsuffix/list)
* Updated [translations](https://crowdin.com/project/open-source-email)

### 1.2236 2024-10-08

* Disabled workaround for Gmail
* Fixed sort order folders
* Small improvements and minor bug fixes
* Updated [translations](https://crowdin.com/project/open-source-email)

### 1.2235 2024-10-05

* Added option to show stars in message list widgets (requires Android 12 or later)
* Small improvements and minor bug fixes
* Updated [AndroidX](https://developer.android.com/jetpack/androidx/versions/all-channel)
* Updated [Public Suffix List](https://github.com/publicsuffix/list)
* Updated [translations](https://crowdin.com/project/open-source-email)

### 1.2234 2024-09-28 *

* Added option for undo send bar/action
* Small improvements and minor bug fixes
* Updated libraries
* Updated [Public Suffix List](https://github.com/publicsuffix/list)
* Updated [translations](https://crowdin.com/project/open-source-email)

### 1.2233 2024-09-26

* Improved foldable devices support
* Small improvements and minor bug fixes
* Updated [AndroidX](https://developer.android.com/jetpack/androidx/versions/all-channel)
* Updated [Public Suffix List](https://github.com/publicsuffix/list)
* Updated [translations](https://crowdin.com/project/open-source-email)

### [Acantholipan](https://en.wikipedia.org/wiki/Acantholipan)

### 1.2232 2024-09-16

* Fixed resuming sending after restarting the device

### 1.2231 2024-09-16

* Fixed downloading raw message files (EML files) in some situations
* Added detection of screen recording (Android 15+)
* Small improvements and minor bug fixes
* Updated [Public Suffix List](https://github.com/publicsuffix/list)
* Updated [translations](https://crowdin.com/project/open-source-email)

### 1.2230 2024-09-11

* Fixed text-to-speak stops working on some devices
* Fixed duplicate sent-messages in some cases for Yahoo
* Added option to prefer IPv6 over IPv4
* Small improvements and minor bug fixes
* Updated [Public Suffix List](https://github.com/publicsuffix/list)
* Updated [translations](https://crowdin.com/project/open-source-email)

### 1.2229 - 2024-09-07

* Fixed foreground service permission
* Updated [translations](https://crowdin.com/project/open-source-email)

### 1.2228 - 2024-09-07

* Accessibility improvements (thanks @pvagner)
* Small improvements and minor bug fixes
* Updated [AndroidX](https://developer.android.com/jetpack/androidx/versions/all-channel)
* Updated [Public Suffix List](https://github.com/publicsuffix/list)
* Updated [translations](https://crowdin.com/project/open-source-email)

### 1.2227 - 2024-08-31 *

* Small improvements and minor bug fixes
* Updated build tools
* Updated [translations](https://crowdin.com/project/open-source-email)

### 1.2226 - 2024-08-27

* Added Fastmail OAuth
* Added text-to-speech swipe action
* Small improvements and minor bug fixes
* Updated [translations](https://crowdin.com/project/open-source-email)

### 1.2225 - 2024-08-24

* Small improvements and minor bug fixes
* Updated [translations](https://crowdin.com/project/open-source-email)

### 1.2224 - 2024-08-20

* Small improvements and minor bug fixes
* Updated [translations](https://crowdin.com/project/open-source-email)

### 1.2223 - 2024-08-17

* Small improvements and minor bug fixes
* Updated [translations](https://crowdin.com/project/open-source-email)

### 1.2222 - 2024-08-16

* Fixed bug in JavaMail causing iCloud move issues
* Added reply/forward header template option
* Small improvements and minor bug fixes
* Updated [Public Suffix List](https://github.com/publicsuffix/list)
* Updated [translations](https://crowdin.com/project/open-source-email)

### 1.2221 - 2024-08-13

* Fixed bug in JavaMail causing iCloud sync issues
* Fixed back navigation for older Android versions
* Small improvements and minor bug fixes
* Updated [AndroidX](https://developer.android.com/jetpack/androidx/versions/all-channel)
* Updated [Public Suffix List](https://github.com/publicsuffix/list)
* Updated [translations](https://crowdin.com/project/open-source-email)

### 1.2220 - 2024-08-07 *

* Fixed verifying PGP signature in some cases
* Updated [Public Suffix List](https://github.com/publicsuffix/list)
* Updated [translations](https://crowdin.com/project/open-source-email)

### 1.2219 - 2024-08-04

* Fixed right-to-left script support
* Small improvements and minor bug fixes
* Updated libraries, including [EvalEx](https://github.com/ezylang/EvalEx/releases) (rule expressions)
* Updated [Public Suffix List](https://github.com/publicsuffix/list)
* Updated [translations](https://crowdin.com/project/open-source-email)

### 1.2218 - 2024-08-03

* Fixed rule expression conditions
* Added option for color dot instead of color stripe
* Small improvements and minor bug fixes
* Updated [translations](https://crowdin.com/project/open-source-email)

### 1.2217 - 2024-08-02

* Added inbox per account category to navigation menu (optional)
* Small improvements and minor bug fixes
* Updated [Public Suffix List](https://github.com/publicsuffix/list)
* Updated [translations](https://crowdin.com/project/open-source-email)

### 1.2216 - 2024-07-27

* Added support for SVG data URI images
* Added option to automatically unstar on unsnooze
* Added option to auto-encrypt on replying to an encrypted message
* Small improvements and minor bug fixes
* Updated [AndroidX](https://developer.android.com/jetpack/androidx/versions/all-channel)
* Updated [Public Suffix List](https://github.com/publicsuffix/list)
* Updated [translations](https://crowdin.com/project/open-source-email)

### 1.2215 - 2024-07-20 *

* Small improvements and minor bug fixes

### 1.2214 - 2024-07-18

* Fixed all reported bugs
* Performance improvements
* Small improvements and minor bug fixes
* Updated [translations](https://crowdin.com/project/open-source-email)

### 1.2213 - 2024-07-13

* Added white theme
* Small improvements and minor bug fixes
* Updated build tools (Android Studio, gradle)
* Updated [Public Suffix List](https://github.com/publicsuffix/list)
* Updated [translations](https://crowdin.com/project/open-source-email)

### 1.2212 - 2024-07-11

* Added resizing of contact photos to avoid using a lot of memory
* Small improvements and minor bug fixes
* Updated [translations](https://crowdin.com/project/open-source-email)

### 1.2211 - 2024-07-10

* Added workaround for drop-down menu focus
* Small improvements and minor bug fixes
* Updated [translations](https://crowdin.com/project/open-source-email)

### 1.2210 - 2024-07-09

* Added optional DuckDuckGo favicons (GitHub version only)
* Fixed two memory leaks
* Small improvements and minor bug fixes
* Updated [translations](https://crowdin.com/project/open-source-email)

### 1.2209 - 2024-07-03

* Added account images (avatars)
* Added APK file attestation, see [the FAQ](https://github.com/M66B/FairEmail/blob/master/FAQ.md#faq205)
* Small improvements and minor bug fixes
* Updated [AndroidX](https://developer.android.com/jetpack/androidx/versions/all-channel)
* Updated [Public Suffix List](https://github.com/publicsuffix/list)
* Updated [translations](https://crowdin.com/project/open-source-email)

### 1.2208 - 2024-06-22 *

* Changed copy signature button into edit signature button
* Small improvements and minor bug fixes
* Updated [Public Suffix List](https://github.com/publicsuffix/list)
* Updated [translations](https://crowdin.com/project/open-source-email)

### 1.2207 - 2024-06-20

* Fixed DANE with SHA-384 and CNAME TLSA
* Small improvements and minor bug fixes
* Updated [translations](https://crowdin.com/project/open-source-email)

### 1.2206 - 2024-06-19

* Reverted AndroidX Lifecycle to fix a crash
* Small improvements and minor bug fixes
* Updated [Public Suffix List](https://github.com/publicsuffix/list)
* Updated [translations](https://crowdin.com/project/open-source-email)

### 1.2205 - 2024-06-15

* Added attachments to templates
* Small improvements and minor bug fixes
* Updated [AndroidX](https://developer.android.com/jetpack/androidx/versions/all-channel)
* Updated [Public Suffix List](https://github.com/publicsuffix/list)
* Updated [translations](https://crowdin.com/project/open-source-email)

### 1.2204 - 2024-06-14 *

* Fixed downloading message for POP3 accounts
* Updated [translations](https://crowdin.com/project/open-source-email)

### 1.2203 - 2024-06-14 *

* Fixed downloading message/button
* Updated build tools
* Updated [translations](https://crowdin.com/project/open-source-email)

### 1.2202 - 2024-06-13 *

* Small improvements and minor bug fixes
* Updated [translations](https://crowdin.com/project/open-source-email)

### 1.2201 - 2024-06-13 *

* Small improvements and minor bug fixes
* Updated [translations](https://crowdin.com/project/open-source-email)

### 1.2200 - 2024-06-12

* Fixed keyboard inset for some devices
* Updated build tools
* Small improvements and minor bug fixes
* Updated [Public Suffix List](https://github.com/publicsuffix/list)
* Updated [translations](https://crowdin.com/project/open-source-email)

### 1.2199 - 2024-06-10

* Fixed original message view for Android 8 and before
* Added a button to retry downloading the message text
* Small improvements and minor bug fixes
* Updated [AndroidX](https://developer.android.com/jetpack/androidx/versions/all-channel)
* Updated [translations](https://crowdin.com/project/open-source-email)

### 1.2198 - 2024-06-06 *

* Fixed crash
* Added printing of file type icons
* Small improvements and minor bug fixes
* Updated [translations](https://crowdin.com/project/open-source-email)

### 1.2197 - 2024-06-06

* Fixed toolbar height on some Samsung devices
* Small improvements and minor bug fixes
* Updated [translations](https://crowdin.com/project/open-source-email)

### 1.2196 - 2024-06-04

* Fixed cancel of download attachments dialog
* Small improvements and minor bug fixes
* Updated [translations](https://crowdin.com/project/open-source-email)

### 1.2195 - 2024-06-04

* Fixed browsing old messages
* Added download attachments dialog (when replying/forwarding)
* Small improvements and minor bug fixes
* Updated [translations](https://crowdin.com/project/open-source-email)

### 1.2194 - 2024-06-03

* Fixed all reported bugs
* Added Android backup agent (optional)
* Small improvements and minor bug fixes
* Updated [translations](https://crowdin.com/project/open-source-email)

### 1.2193 - 2024-05-30 *

* Fixed deleting of old unread messages (regression)

### 1.2192 - 2024-05-30 *

* Fixed repeated new message notifications for old unread messages in some situations
* Small improvements and minor bug fixes
* Updated [translations](https://crowdin.com/project/open-source-email)

### 1.2191 - 2024-05-29 *

* Added "AI" templates
* Fixed darker navigation bar color
* Fixed top action bar when using [DeX](https://www.samsung.com/us/apps/dex/) on some Samsung devices
* Small improvements and minor bug fixes
* Updated [translations](https://crowdin.com/project/open-source-email)

### 1.2190 - 2024-05-28 *

* Fixed navigation bar color
* Fixed background color of tabular layout
* Small improvements and minor bug fixes
* Updated [translations](https://crowdin.com/project/open-source-email)

### 1.2189 - 2024-05-28 *

* Fixed all reported problems
* Small improvements and minor bug fixes
* Updated [Public Suffix List](https://github.com/publicsuffix/list)
* Updated [translations](https://crowdin.com/project/open-source-email)

### 1.2188 - 2024-05-27 *

* Fixed keyboard inset in some cases
* Small improvements and minor bug fixes
* Updated [translations](https://crowdin.com/project/open-source-email)

### 1.2187 - 2024-05-26

* Small improvements and minor bug fixes
* Updated [translations](https://crowdin.com/project/open-source-email)

### 1.2186 - 2024-05-24

* Fixed jitter when hiding the top toolbar
* Fixed Android navigation bar color for some Android versions (regression)
* Reverted AndroidX fragment to version 1.6.2 again due to instability
* Small improvements and minor bug fixes
* Updated [translations](https://crowdin.com/project/open-source-email)

### 1.2185 - 2024-05-22

* Fixed constraint violation when inserting identity
* Small improvements and minor bug fixes
* Updated [translations](https://crowdin.com/project/open-source-email)

### 1.2184 - 2024-05-22

* Fixed keyboard inset (regression)
* Fixed black background of black and white theme (regression)
* Using account color as default for inbox folder color
* Small improvements and minor bug fixes
* Updated [AndroidX](https://developer.android.com/jetpack/androidx/versions/all-channel)
* Updated [translations](https://crowdin.com/project/open-source-email)

### 1.2183 - 2024-05-21

* Prepared for Android 15
* Added "AI" summarize rule action
* Listing NOT rule conditions
* Reverted AndroidX fragment to version 1.6.2
* Small improvements and minor bug fixes
* Updated build tools
* Updated [translations](https://crowdin.com/project/open-source-email)

### 1.2182 - 2024-05-15

* Added optional "AI" summarize quick action
* Added optional "AI" summarize swipe action
* Changed default OpenAI model to [gpt-4o](https://openai.com/index/hello-gpt-4o/)
* Improved OpenAI integration (added multimodal support)
* Improved Gemini integration
* Made "AI" integrations available in the Play Store version
* Small improvements and minor bug fixes
* Updated [translations](https://crowdin.com/project/open-source-email)

### 1.2181 - 2024-05-13

* Reverted [AndroidX ROOM](https://developer.android.com/jetpack/androidx/releases/room#2.6.1) to version 2.4.3 to solve locking issues (*)
* Small improvements and minor bug fixes
* Updated [Public Suffix List](https://github.com/publicsuffix/list)
* Updated [translations](https://crowdin.com/project/open-source-email)

### 1.2180 - 2024-05-13

* Improved [Gemini](https://github.com/M66B/FairEmail/blob/master/FAQ.md#faq204) integration
* Performance improvements
* Small improvements and minor bug fixes
* Updated [NDK](https://developer.android.com/ndk/)
* Updated [Public Suffix List](https://github.com/publicsuffix/list)
* Updated [translations](https://crowdin.com/project/open-source-email)

### 1.2179 - 2024-05-08

* Added option to change "AI" summarize prompt
* Added expression condition functions, see [the FAQ](https://github.com/M66B/FairEmail/blob/master/FAQ.md#faq71)
* Small improvements and minor bug fixes
* Updated build tools
* Updated [AndroidX](https://developer.android.com/jetpack/androidx/versions/all-channel)
* Updated libraries (including [Bouncy Castle](https://www.bouncycastle.org/))
* Updated [Public Suffix List](https://github.com/publicsuffix/list)
* Updated [translations](https://crowdin.com/project/open-source-email)

### 1.2178 - 2024-04-29

* Added "AI" summarization of received messages (*)
* Small improvements and minor bug fixes
* Updated [translations](https://crowdin.com/project/open-source-email)

<sup>(*) Via the horizontal three-dots button just above the message text. ChatGPT or Gemini needs to be configured in the integrations-settings tab page for this.</sub>

### 1.2177 - 2024-04-27

* Added [Have I Been Pwned?](https://haveibeenpwned.com/) **<ins>password</ins>** check (*)
* Added identity option to configure envelope-from (*MAIL FROM*)
* Small improvements and minor bug fixes
* Updated [translations](https://crowdin.com/project/open-source-email)

<sub>(*) Via the three-dots overflow menu of the account list under "*Manual setup and account options*" in the main settings screen (GitHub version only)</sub>

### [Zby](https://en.wikipedia.org/wiki/Zby)

### 1.2176 - 2024-04-22 *

* Fixed British English translation
* Small improvements and minor bug fixes

### 1.2175 - 2024-04-20

* Fixed primary inbox navigation
* Updated [Public Suffix List](https://github.com/publicsuffix/list)
* Updated [translations](https://crowdin.com/project/open-source-email)

### 1.2174 - 2024-04-19

* Added expression conditions to rules, see [the FAQ](https://github.com/M66B/FairEmail/blob/master/FAQ.md#faq71)
* Small improvements and minor bug fixes
* Updated [AndroidX](https://developer.android.com/jetpack/androidx/versions/all-channel)
* Updated [translations](https://crowdin.com/project/open-source-email)

### 1.2173 - 2024-04-16

* Added *primary inbox* start screen option
* Added *NOT* option to rule conditions
* Small improvements and minor bug fixes
* Updated [Public Suffix List](https://github.com/publicsuffix/list)
* Updated [translations](https://crowdin.com/project/open-source-email)

### 1.2172 - 2024-04-08

* Improved handling of messages via email forwarders (*)
* Small improvements and minor bug fixes
* Updated [AndroidX](https://developer.android.com/jetpack/androidx/versions/all-channel)
* Updated [translations](https://crowdin.com/project/open-source-email)

<sub>(*) Currently supported email forwarders:</sub>

* [addy.io](https://addy.io/)
* [DuckDuckGo Email Protection](https://duckduckgo.com/email/)
* [Firefox Relay](https://relay.firefox.com/)
* [SimpleLogin](https://simplelogin.io/)

### 1.2171 - 2024-03-30

* Added [Gemini](https://github.com/M66B/FairEmail/blob/master/FAQ.md#faq204) integration
* Added answer button to buttons configuration
* Small improvements and minor bug fixes
* Updated [Public Suffix List](https://github.com/publicsuffix/list)
* Updated [translations](https://crowdin.com/project/open-source-email)

### 1.2170 - 2024-03-23

* Added Arabic to [DeepL translation](https://github.com/M66B/FairEmail/blob/master/FAQ.md#faq167) targets
* Small improvements and minor bug fixes
* Updated build tools
* Updated [Public Suffix List](https://github.com/publicsuffix/list)
* Updated [translations](https://crowdin.com/project/open-source-email)

### 1.2169 - 2024-03-16

* Small improvements and minor bug fixes
* Updated [translations](https://crowdin.com/project/open-source-email)

### 1.2168 - 2024-03-14 *

* Added option to ignore invalid addresses when sending
* Small improvements and minor bug fixes
* Updated [translations](https://crowdin.com/project/open-source-email)

### 1.2167 - 2024-03-09

* Fixed showing images in external drafts in some cases
* Small improvements and minor bug fixes
* Updated [translations](https://crowdin.com/project/open-source-email)

### 1.2166 - 2024-03-08

* Added sorting on unread/starred and starred/unread messages
* Added option to configure number of send attempts
* Small improvements and minor bug fixes
* Updated [AndroidX](https://developer.android.com/jetpack/androidx/versions/all-channel)
* Updated [Public Suffix List](https://github.com/publicsuffix/list)
* Updated [translations](https://crowdin.com/project/open-source-email)

### 1.2165 - 2024-03-05

* Fixed widget incompatibility (< Android 11)

### 1.2164 - 2024-03-05

* Fixed widget incompatibility

### 1.2163 - 2024-03-05

* Added option to show a star for accounts/folders with newly received unread messages (since last viewed)
* Added [UceProtect](https://www.uceprotect.net/en/) blocklists (receive-settings tab page)
* Small improvements and minor bug fixes
* Updated build tools
* Updated [Public Suffix List](https://github.com/publicsuffix/list)
* Updated [translations](https://crowdin.com/project/open-source-email)

### 1.2162 - 2024-02-22 *

* Added option for a gray background color for unread messages when using table style
* Small improvements and minor bug fixes
* Updated [translations](https://crowdin.com/project/open-source-email)

### 1.2161 - 2024-02-20

* Added [experimental](https://github.com/M66B/FairEmail/blob/master/FAQ.md#faq125) support for composing messages with [Markdown](https://en.wikipedia.org/wiki/Markdown)
* Added option to enable showing folders on the accounts start screen (three-dots overflow menu)
* Small improvements and minor bug fixes

### 1.2160 - 2024-02-19

* Added showing folders on the accounts start screen
* Added automatic deletion of old local contacts
* Added importing of mbox files into POP3 folders
* Added long press links to open confirmation dialog box
* Added long press archive / bottom action bar to move conversations
* Small improvements and minor bug fixes
* Updated [translations](https://crowdin.com/project/open-source-email)

### [Ypupiara](https://en.wikipedia.org/wiki/Ypupiara)

### 1.2159 - 2024-02-15

* Added optional reply/answer quick action
* Small improvements and minor bug fixes
* Updated [Public Suffix List](https://github.com/publicsuffix/list)
* Updated [translations](https://crowdin.com/project/open-source-email)

### 1.2158 - 2024-02-10

* Added image barcode decoding (requires Android 7+)
* Small improvements and minor bug fixes
* Updated [Public Suffix List](https://github.com/publicsuffix/list)
* Updated [translations](https://crowdin.com/project/open-source-email)

### 1.2157 - 2024-02-08

* Added widget option to show messages/folders standalone
* Small improvements and minor bug fixes
* Updated [Public Suffix List](https://github.com/publicsuffix/list)
* Updated [translations](https://crowdin.com/project/open-source-email)

### 1.2156 - 2024-02-03 *

* Small improvements and minor bug fixes
* Updated [translations](https://crowdin.com/project/open-source-email)

### 1.2155 - 2024-02-03

* Added title input fields for widgets
* Using high priority notifications for high importance messages
* Small improvements and minor bug fixes
* Updated [Public Suffix List](https://github.com/publicsuffix/list)
* Updated [translations](https://crowdin.com/project/open-source-email)

### 1.2154 - 2024-02-01

* Small improvements and minor bug fixes
* Updated [Public Suffix List](https://github.com/publicsuffix/list)
* Updated [translations](https://crowdin.com/project/open-source-email)

### 1.2153 - 2024-01-27 *

* Added mini audio player position
* Added showing duration of audio/video files
* Small improvements and minor bug fixes
* Updated [Public Suffix List](https://github.com/publicsuffix/list)
* Updated [translations](https://crowdin.com/project/open-source-email)

### 1.2152 - 2024-01-26

* Added mini audio player
* Added video preview image
* Small improvements and minor bug fixes
* Updated libraries (JsonPath)
* Updated [AndroidX](https://developer.android.com/jetpack/androidx/versions/all-channel)
* Updated [Public Suffix List](https://github.com/publicsuffix/list)
* Updated [translations](https://crowdin.com/project/open-source-email)

### 1.2151 - 2024-01-22

* Fixed crash on some devices

### 1.2150 - 2024-01-22

* Added rule action to silence notifications, see [the FAQ](https://github.com/M66B/FairEmail/blob/master/FAQ.md#faq71)
* Added option to disable Gmail labels button
* Performance optimizations
* Small improvements and minor bug fixes
* Updated [AndroidX](https://developer.android.com/jetpack/androidx/versions/all-channel)
* Updated [translations](https://crowdin.com/project/open-source-email)

### 1.2149 - 2024-01-08

* Added option to delay automatically marking messages as read
* Replaced [javadns](https://github.com/dnsjava/dnsjava) by [MiniDNS](https://github.com/MiniDNS/minidns)
* Added account/identity options to enforce DNSSEC and/or DANE, see [the FAQ](https://github.com/M66B/FairEmail/blob/master/FAQ.md#faq202)
* Small improvements and minor bug fixes
* Updated [biweekly](https://github.com/mangstadt/biweekly)
* Updated [translations](https://crowdin.com/project/open-source-email)

### [Wintonotitan](https://en.wikipedia.org/wiki/Wintonotitan)

### 1.2148 - 2024-01-08 *

* Fixed accepting EULA in some cases
* Fixed unified/primary folders navigation

### 1.2147 - 2024-01-04 *

* Small improvements and minor bug fixes
* Updated build tools
* Updated Material design library
* Updated [translations](https://crowdin.com/project/open-source-email)

### 1.2146 - 2024-01-02

* Happy New Year!
* Added *Certificate transparency*, see [the FAQ](https://github.com/M66B/FairEmail/blob/master/FAQ.md#faq201)
* Small improvements and minor bug fixes
* Updated libraries (Apache Compress, Bugsnag, Bouncy Castle, Jsoup)
* Updated [translations](https://crowdin.com/project/open-source-email)

<!-- truncate here -->

### 1.2145 - 2023-12-30

* Added Adguard filter list to remove tracking parameters from links, see [the FAQ](https://github.com/M66B/FairEmail/blob/master/FAQ.md#faq200)
* Small improvements and minor bug fixes
* Updated [translations](https://crowdin.com/project/open-source-email)

### 1.2144 - 2023-12-27

* Using [Brave browser lists](https://github.com/brave/adblock-lists/tree/master/brave-lists) to filter URLs
* Small improvements and minor bug fixes
* Updated [translations](https://crowdin.com/project/open-source-email)

### 1.2143 - 2023-12-22

* Fixed searching in single folder
* Added button to unblock all
* Added importance to swipe-ask popup menu
* Small improvements and minor bug fixes
* Updated [translations](https://crowdin.com/project/open-source-email)

### 1.2142 - 2023-12-20

* Fixed performance issues
* Restored storing attachments on external storage
* Small improvements and minor bug fixes
* Updated [translations](https://crowdin.com/project/open-source-email)

### 1.2141 - 2023-12-19

* Small improvements and minor bug fixes
* Updated [translations](https://crowdin.com/project/open-source-email)

### 1.2140 - 2023-12-17

* Fixed sometimes failing biometric authentication
* Switched to [tinylog](https://tinylog.org/v2/)
* Small improvements and minor bug fixes
* Updated [AndroidX](https://developer.android.com/jetpack/androidx/versions/all-channel)
* Updated [translations](https://crowdin.com/project/open-source-email)

### 1.2139 - 2023-12-13

* Enabled TLSv1.3 by default
* Added option to limit download size also for unmetered connections
* Small improvements and minor bug fixes
* Updated [Public Suffix List](https://github.com/publicsuffix/list)
* Updated [translations](https://crowdin.com/project/open-source-email)

### 1.2138 - 2023-12-12

* Fixed *No protocols enabled* error
* Small improvements and minor bug fixes
* Updated [translations](https://crowdin.com/project/open-source-email)

### 1.2137 - 2023-12-12

* Optimized database for storing many messages
* Automatically update [SSL provider](https://developer.android.com/privacy-and-security/security-gms-provider)
* Removed custom trust manager to comply with Play Store policies (Play Store version only)
* Removed external storage option of attachments to comply with Play Store policies (all versions)
* Small improvements and minor bug fixes
* Updated [Public Suffix List](https://github.com/publicsuffix/list)
* Updated [translations](https://crowdin.com/project/open-source-email)

### 1.2136 - 2023-12-07

* Preventing [XML external entity injection](https://cheatsheetseries.owasp.org/cheatsheets/XML_External_Entity_Prevention_Cheat_Sheet.html)
* Small improvements and minor bug fixes
* Updated [translations](https://crowdin.com/project/open-source-email)

### 1.2135 - 2023-12-04

* Added swipe action to change importance
* Added group headings for important and unimportant messages
* Small improvements and minor bug fixes
* Updated [translations](https://crowdin.com/project/open-source-email)

### 1.2134 - 2023-12-02

* Fixed clearing settings values
* Small improvements and minor bug fixes
* Updated [translations](https://crowdin.com/project/open-source-email)

### 1.2133 - 2023-12-01

* Fixed memory leak
* Improved [Linked Data](https://json-ld.org/) support (GitHub version only)
* Small improvements and minor bug fixes
* Updated [translations](https://crowdin.com/project/open-source-email)

### 1.2132 - 2023-12-01

* Added basic support for [Linked Data](https://json-ld.org/) (GitHub version only)
* Added date/time placeholders for keyword rules (see [the FAQ](https://github.com/M66B/FairEmail/blob/master/FAQ.md#faq71))
* Added option to disable saving revisions for undo/redo
* Small improvements and minor bug fixes
* Updated build tools
* Updated [AndroidX](https://developer.android.com/jetpack/androidx/versions/all-channel)
* Updated [translations](https://crowdin.com/project/open-source-email)

### [Vallibonavenatrix](https://en.wikipedia.org/wiki/Vallibonavenatrix)

### 1.2131 - 2023-11-27 *

* Small improvements and minor bug fixes
* Updated [translations](https://crowdin.com/project/open-source-email)

### 1.2130 - 2023-11-25

* Fixed styling of reformatted message view
* Updated [translations](https://crowdin.com/project/open-source-email)

### 1.2129 - 2023-11-25

* Added optional print margin
* Small improvements and minor bug fixes
* Updated [Public Suffix List](https://github.com/publicsuffix/list)
* Updated [translations](https://crowdin.com/project/open-source-email)

### 1.2128 - 2023-11-19

* Restored old behavior of move-to quick action
* Small improvements and minor bug fixes
* Updated [Public Suffix List](https://github.com/publicsuffix/list)
* Updated [translations](https://crowdin.com/project/open-source-email)

### 1.2127 - 2023-11-16

* Fixed move / quick action bar
* Small improvements and minor bug fixes
* Updated [AndroidX](https://developer.android.com/jetpack/androidx/versions/all-channel)
* Updated [translations](https://crowdin.com/project/open-source-email)

### 1.2126 - 2023-11-15

* Fixed compatibility with Android 5 Lollipop
* Small improvements and minor bug fixes

### 1.2125 - 2023-11-15

* Small improvements and minor bug fixes
* Updated [translations](https://crowdin.com/project/open-source-email)

### 1.2124 - 2023-11-14

* Fixed swipe / ask what to do
* Added moving POP3 messages to IMAP accounts
* Small improvements and minor bug fixes
* Updated [translations](https://crowdin.com/project/open-source-email)

### 1.2123 - 2023-11-13

* Added integrations-settings tab page
* Small improvements and minor bug fixes
* Updated [translations](https://crowdin.com/project/open-source-email)

### 1.2122 - 2023-11-11

* Fixed swipe to mark read/unread
* Small improvements and minor bug fixes
* Updated [translations](https://crowdin.com/project/open-source-email)

### 1.2121 - 2023-11-11

* Added option to disable haptic feedback
* Fixed swipe to mark read/unread
* Small improvements and minor bug fixes
* Updated [translations](https://crowdin.com/project/open-source-email)

### 1.2120 - 2023-11-09

* Added removing Gmail and Outlook style signatures (send settings)
* Reduced database traffic
* Small improvements and minor bug fixes
* Updated build tools and libraries
* Updated [translations](https://crowdin.com/project/open-source-email)

### 1.2119 - 2023-11-06

* Added folder selection for new message count widget
* Added dark mode, showing colors, check HTML and searching to message source view
* Added option for ASCII-only notifications (for some smartwatches)
* Small improvements and minor bug fixes
* Updated [translations](https://crowdin.com/project/open-source-email)

### 1.2118 - 2023-11-04

* Added native *View source* (HTML) with syntax highlighting, etc.
* Added configurable button for *View source*
* Added resizing of [WebP](https://en.wikipedia.org/wiki/WebP)
* Small improvements and minor bug fixes
* Updated [Public Suffix List](https://github.com/publicsuffix/list)
* Updated [translations](https://crowdin.com/project/open-source-email)

### 1.2117 - 2023-11-02

* Improved identity selector
* Small improvements and minor bug fixes
* Updated [AndroidX](https://developer.android.com/jetpack/androidx/versions/all-channel)
* Updated [translations](https://crowdin.com/project/open-source-email)

### 1.2116 - 2023-10-30

* Fixed a crash in the JSoup library on Android 7.0 and earlier
* Updated [translations](https://crowdin.com/project/open-source-email)

### 1.2115 - 2023-10-30

* Added option to disable storing invitations tentatively, see [the FAQ](https://github.com/M66B/FairEmail/blob/master/FAQ.md#faq186)
* Fixed time zone of some calendar events
* Small improvements and minor bug fixes
* Updated libraries, including [JSoup](https://jsoup.org/news/) and [Material Components](https://github.com/material-components/material-components-android)
* Updated [Public Suffix List](https://github.com/publicsuffix/list)
* Updated [translations](https://crowdin.com/project/open-source-email)

### 1.2114 - 2023-10-25

* Added tap on title/subtitle to open/switch to inbox
* Addded option to disable showing recipient for sent messages
* Small improvements and minor bug fixes
* Updated [translations](https://crowdin.com/project/open-source-email)

### 1.2113 - 2023-10-21

* Added '*More options*' to send dialog box
* Added option to disable PDF preview (display settings)
* Added option to suggest local contacts for the current account only (send settings)
* Android 14: using Material You background color
* Fixed back navigation in some circumstances
* Small improvements and minor bug fixes
* Updated [AndroidX](https://developer.android.com/jetpack/androidx/versions/all-channel)
* Updated [Public Suffix List](https://github.com/publicsuffix/list)
* Updated [translations](https://crowdin.com/project/open-source-email)

### 1.2112 - 2023-10-16 *

* Small improvements and minor bug fixes

### 1.2111 - 2023-10-16

* Added swipe to delete local contacts
* Small improvements and minor bug fixes
* Updated [translations](https://crowdin.com/project/open-source-email)

### 1.2110 - 2023-10-14

* Added PDF thumbnail preview (mini gallery)
* Small improvements and minor bug fixes
* Updated [translations](https://crowdin.com/project/open-source-email)

### 1.2109 - 2023-10-14

* Small improvements and minor bug fixes

### 1.2108 - 2023-10-12

* Added [Liberation Sans Narrow](https://github.com/liberationfonts/liberation-sans-narrow) font (advanced display options)
* Added *$weekday$* placeholder for templates
* Added option to disabling printing of block quotes lines
* Added accessibility actions to mark a message read/unread and to trash a conversation
* Small improvements and minor bug fixes
* Updated [AndroidX](https://developer.android.com/jetpack/androidx/versions/all-channel)
* Updated [translations](https://crowdin.com/project/open-source-email)

### 1.2107 - 2023-10-04

* Added rule action to execute webhooks
* Small improvements and minor bug fixes
* Updated [Public Suffix List](https://github.com/publicsuffix/list)
* Updated [translations](https://crowdin.com/project/open-source-email)

### 1.2106 - 2023-09-27

* Added option to use up/down arrows for next/previous conversation
* Small improvements and minor bug fixes
* Updated [Public Suffix List](https://github.com/publicsuffix/list)
* Updated [translations](https://crowdin.com/project/open-source-email)

### 1.2105 - 2023-09-23

* Added advanced identity option for default [sensitivity](https://datatracker.ietf.org/doc/html/rfc4021#section-2.1.55)
* Ignoring maximum width [media queries](https://developer.mozilla.org/en-US/docs/Web/CSS/CSS_media_queries/Using_media_queries)
* Small improvements and minor bug fixes
* Updated [translations](https://crowdin.com/project/open-source-email)

### 1.2104 - 2023-09-21

* Improved SVG support
* Small improvements and minor bug fixes
* Updated libraries
* Updated [AndroidX](https://developer.android.com/jetpack/androidx/versions/all-channel)
* Updated [Public Suffix List](https://github.com/publicsuffix/list)
* Updated [translations](https://crowdin.com/project/open-source-email)

### 1.2103 - 2023-09-18 *

* Small improvements and minor bug fixes
* Updated [translations](https://crowdin.com/project/open-source-email)

### 1.2102 - 2023-09-16

* Fixed back navigation search
* Small improvements and minor bug fixes
* Updated [translations](https://crowdin.com/project/open-source-email)

### 1.2101 - 2023-09-15

* Small improvements and minor bug fixes
* Updated [translations](https://crowdin.com/project/open-source-email)

### 1.2100 - 2023-09-14

* Fixed VPN only option
* Added option for LanguageTool problem description popup
* Small improvements and minor bug fixes
* Updated [translations](https://crowdin.com/project/open-source-email)

### 1.2099 - 2023-09-13

* Fixed POP3 sync issue
* Small improvements and minor bug fixes
* Updated [translations](https://crowdin.com/project/open-source-email)

### 1.2098 - 2023-09-12

* Added support for *text/markdown* message parts
* Added support for *text/x-diff* and *text/x-patch* message parts
* Small improvements and minor bug fixes
* Updated libraries
* Updated [translations](https://crowdin.com/project/open-source-email)

### 1.2097 - 2023-09-02

* Added LanguageTool option to check every sentence
* Added read/delivery receipt type selection to advanced identity settings
* Small improvements and minor bug fixes
* Updated [translations](https://crowdin.com/project/open-source-email)

### 1.2096 - 2023-08-31

* Small improvements and minor bug fixes
* Updated [Public Suffix List](https://github.com/publicsuffix/list)
* Updated [translations](https://crowdin.com/project/open-source-email)

### 1.2095 - 2023-08-26

* Added workaround for opening *audio/x-wav* attachments (not supported by all sound players)
* Added batch enable/disable downloading of headers only for all child folders
* Added notification to disable alarm sound initiated by filter rules
* Improved CSS processing for reformatted message view
* Restoring conversation thread on rotation changes from/to one/two rows/columns
* Disabled Android app chooser by default because of a bug in MIUI
* Fixed decoding of POP3 messages when *Content-Type* is missing due to truncated TOP headers
* Fixed multi term search with non-alphanumeric characters
* Fixed deleting of *message/rfc822* attachments (GitHub version only)
* Fixed option to disable Android photo picker with a workaround
* Small improvements and minor bug fixes
* Updated [AndroidX](https://developer.android.com/jetpack/androidx/versions/all-channel)
* Updated [Public Suffix List](https://github.com/publicsuffix/list)
* Updated [translations](https://crowdin.com/project/open-source-email)

### 1.2094 - 2023-08-14

* Added rule action to add local notes
* Removed a workaround for an Android issue that caused side effects
* Updated [translations](https://crowdin.com/project/open-source-email)

### 1.2093 - 2023-08-14

* Small improvements and minor bug fixes
* Updated [Public Suffix List](https://github.com/publicsuffix/list)
* Updated [AndroidX](https://developer.android.com/jetpack/androidx/versions/all-channel)
* Updated [translations](https://crowdin.com/project/open-source-email)

### 1.2092 - 2023-08-12

* Replace [address element](https://developer.mozilla.org/en-US/docs/Web/HTML/Element/address) by [geo](https://en.wikipedia.org/wiki/Geo_URI_scheme) link
* Small improvements and minor bug fixes
* Updated [AndroidX](https://developer.android.com/jetpack/androidx/versions/all-channel)
* Updated [translations](https://crowdin.com/project/open-source-email)

### 1.2091 - 2023-08-05

* Fixed crash
* Small improvements and minor bug fixes
* Updated [translations](https://crowdin.com/project/open-source-email)

### 1.2090 - 2023-08-04

* Small improvements and minor bug fixes
* Updated [Bouncy Castle](https://www.bouncycastle.org/)
* Updated [Public Suffix List](https://github.com/publicsuffix/list)
* Updated [translations](https://crowdin.com/project/open-source-email)

### 1.2089 - 2023-08-01

* Fixed S/MIME encrypt+sign
* Fixed selecting images on older Android versions
* Small improvements and minor bug fixes
* Updated [Public Suffix List](https://github.com/publicsuffix/list)
* Updated [translations](https://crowdin.com/project/open-source-email)

### 1.2088 - 2023-07-28

* Improved Android 14 compatibility
* Small improvements and minor bug fixes
* Updated [AndroidX](https://developer.android.com/jetpack/androidx/versions/all-channel)
* Updated [translations](https://crowdin.com/project/open-source-email)

### 1.2087 - 2023-07-19

* Fixed duplicate sent messages for Outlook in some cases
* Small improvements and minor bug fixes

### 1.2086 - 2023-07-19

* Added option to disable message list widget title
* Fixed duplicate sent messages for Outlook in some cases
* Small improvements and minor bug fixes
* Updated [AndroidX](https://developer.android.com/jetpack/androidx/versions/all-channel)
* Updated [translations](https://crowdin.com/project/open-source-email)

### 1.2085 - 2023-07-14

* Improved Android 14 compatibility
* Small improvements and minor bug fixes
* Updated [translations](https://crowdin.com/project/open-source-email)

### 1.2083 - 2023-07-10

* Added collapsible attachment section
* Added support for *multipart/digest* messages
* Small improvements and minor bug fixes
* Updated [translations](https://crowdin.com/project/open-source-email)

### 1.2082 - 2023-07-07

* Added a workaround for a server bug
* Fixed crash introduced in version 1.2081
* Small improvements and minor bug fixes
* Updated [translations](https://crowdin.com/project/open-source-email)

### 1.2081 - 2023-07-06

* Added an option to auto-verify signed messages
* Added an option to use the identity color for bottom action bar
* Small improvements and minor bug fixes
* Updated [translations](https://crowdin.com/project/open-source-email)

### 1.2080 - 2023-07-03

* Fixed PGP and S/MIME signed messages in some cases
* Updated [Public Suffix List](https://github.com/publicsuffix/list)
* Updated [translations](https://crowdin.com/project/open-source-email)

### 1.2079 - 2023-06-30

* Targeting Android 14
* Added option to sync all folders (pull down to refresh account/folder list)
* Small improvements and minor bug fixes
* Updated [translations](https://crowdin.com/project/open-source-email)

### 1.2078 - 2023-06-27

* Added notes to message list widget
* Added create alias dialog (long press identity)
* Added option for larger count for new message count widget
* Added deleting attachments (horizontal three-dots menu above the message text)
* Added translating subject in message editor when it is focussed
* Inheriting identity color from account color
* Using selected font for reply header and signature too
* Updated [Public Suffix List](https://github.com/publicsuffix/list)
* Small improvements and minor bug fixes
* Updated [translations](https://crowdin.com/project/open-source-email)

### 1.2077 - 2023-06-14

* Fixed all reported bugs
* Updated [Public Suffix List](https://github.com/publicsuffix/list)
* Small improvements and minor bug fixes
* Updated [translations](https://crowdin.com/project/open-source-email)

### 1.2076 - 2023-06-13

* Android 14 compatibility
* Added downloading Outlook contacts (main settings)
* Added categories for [Disconnect's tracker protection lists](https://github.com/disconnectme/disconnect-tracking-protection) (privacy settings)
* Updated build tools and libraries
* Updated [Public Suffix List](https://github.com/publicsuffix/list)
* Small improvements and minor bug fixes
* Updated [translations](https://crowdin.com/project/open-source-email)

### [Tratayenia](https://en.wikipedia.org/wiki/Tratayenia)

### 1.2075 - 2023-06-08

* Added option to add send-to-self to Android's share menu
* Added separate filter settings for archive, trash and spam folder
* Small improvements and minor bug fixes
* Updated [translations](https://crowdin.com/project/open-source-email)

### 1.2074 - 2023-06-03

* Fixed all reported bugs
* Small improvements and minor bug fixes
* Updated [translations](https://crowdin.com/project/open-source-email)

### 1.2073 - 2023-05-30

* Added file viewing confirmation
* Small improvements and minor bug fixes
* Updated [translations](https://crowdin.com/project/open-source-email)

### 1.2072 - 2023-05-29

* Fixed [badge count](https://github.com/M66B/FairEmail/blob/master/FAQ.md#faq106)
* Small improvements and minor bug fixes
* Updated [translations](https://crowdin.com/project/open-source-email)

### 1.2071 - 2023-05-27

* Fixed photo picker for some devices
* Small improvements and minor bug fixes
* Updated [AndroidX](https://developer.android.com/jetpack/androidx/versions/all-channel)
* Updated [translations](https://crowdin.com/project/open-source-email)

### 1.2070 - 2023-05-20

* Added option to start with two columns/rows
* Added option to show both date and time in message headers
* Added option to replace source text by translated text
* Added support for reminders in events
* Small improvements and minor bug fixes
* Updated [AndroidX](https://developer.android.com/jetpack/androidx/versions/all-channel)
* Updated [translations](https://crowdin.com/project/open-source-email)

### [Saltopus](https://en.wikipedia.org/wiki/Saltopus)

### 1.2069 - 2023-05-09

* Added support for Surface Duo 2
* Added auto scroll to message editor for Android 14
* Improved swipe left/right sensitivity
* Small improvements and minor bug fixes
* Updated build tools
* Updated [Public Suffix List](https://github.com/publicsuffix/list)
* Updated [translations](https://crowdin.com/project/open-source-email)

### 1.2068 - 2023-04-29

* Fixed all reported bugs
* Small improvements and minor bug fixes
* Updated [Public Suffix List](https://github.com/publicsuffix/list)
* Updated [translations](https://crowdin.com/project/open-source-email)

### 1.2067 - 2023-04-22

* Fixed attaching files with a long name
* Small improvements and minor bug fixes

### 1.2066 - 2023-04-21

* Fixed all reported bugs
* Added younger than rule condition
* Added option to show filter icon when rules were applied
* Added warning for long attachment file names
* Small improvements and minor bug fixes
* Updated [AndroidX](https://developer.android.com/jetpack/androidx/versions/all-channel)
* Updated [translations](https://crowdin.com/project/open-source-email)

### 1.2065 - 2023-04-16

* Fixed extra new lines
* Small improvements and minor bug fixes

### 1.2064 - 2023-04-15

* Fixed all reported bugs
* Small improvements and minor bug fixes

### 1.2063 - 2023-04-13

* Fixed sending via Outlook graph in some cases
* Small improvements and minor bug fixes
* Updated [translations](https://crowdin.com/project/open-source-email)

### 1.2062 - 2023-04-12

* Fixed importing settings
* Added advanced account option for summary only notifications
* Small improvements and minor bug fixes
* Updated [translations](https://crowdin.com/project/open-source-email)

### 1.2061 - 2023-04-10

* Added filter rule groups (stop processing per group)
* Added executing of filter rules by automation apps, see [the FAQ](https://github.com/M66B/FairEmail/blob/master/FAQ.md#faq71)
* Improved auto-discovery via DNS SRV records
* Small improvements and minor bug fixes
* Updated [AndroidX](https://developer.android.com/jetpack/androidx/versions/all-channel)
* Updated [Material Components](https://github.com/material-components/material-components-android)
* Updated [Public Suffix List](https://github.com/publicsuffix/list)
* Updated [translations](https://crowdin.com/project/open-source-email)

### 1.2060 - 2023-04-01

* Added draft message printing
* Added copy filter rule to another account/folder
* Added linking contacts to identities to attach vCards
* Small improvements and minor bug fixes
* Updated [AndroidX](https://developer.android.com/jetpack/androidx/versions/all-channel)
* Updated [translations](https://crowdin.com/project/open-source-email)

### [Rahonavis](https://en.wikipedia.org/wiki/Rahonavis)

### 1.2059 - 2023-03-24

* Fixed all reported bugs

### 1.2058 - 2023-03-22

* Small improvements and minor bug fixes
* Updated [translations](https://crowdin.com/project/open-source-email)

### 1.2057 - 2023-03-19

* Added an option to use the monospaced font when writing a plain text only messages
* Small improvements and minor bug fixes
* Updated [translations](https://crowdin.com/project/open-source-email)

### 1.2056 - 2023-03-17

* Fixed decoding of subject in some cases
* Small improvements and minor bug fixes
* Updated [translations](https://crowdin.com/project/open-source-email)

### 1.2055 - 2023-03-16

* Added option to configure the number of widget subject lines
* Added remembering last used folder for contacts
* Small improvements and minor bug fixes
* Updated [translations](https://crowdin.com/project/open-source-email)

### 1.2054 - 2023-03-14

* Added rule action option to delete keywords
* Small improvements and minor bug fixes
* Updated build tools (NDK)
* Updated [translations](https://crowdin.com/project/open-source-email)

### 1.2053 - 2023-03-13

* Added PGP encrypt-only
* Added weekend scheduling (receive-settings tab page)
* Added reply template sorting options
* Added display option to vertically align keywords, preview, and notes
* Improved [OpenAI (ChatGPT) integration](https://github.com/M66B/FairEmail/blob/master/FAQ.md#faq190)
* Small improvements and minor bug fixes
* Updated [AndroidX](https://developer.android.com/jetpack/androidx/versions/all-channel)
* Updated [Public Suffix List](https://github.com/publicsuffix/list)
* Updated [translations](https://crowdin.com/project/open-source-email)

### 1.2052 - 2023-03-08

* Added experimental [OpenAI (ChatGPT) integration](https://github.com/M66B/FairEmail/blob/master/FAQ.md#faq190)
* Small improvements and minor bug fixes

### [Quetecsaurus](https://en.wikipedia.org/wiki/Quetecsaurus)

### 1.2051 - 2023-03-05

* Fixed changing auth type
* Small improvements and minor bug fixes

### 1.2050 - 2023-03-05

* Fixed updating Microsoft Graph tokens
* Small improvements and minor bug fixes

### 1.2049 - 2023-03-04

* Fixed refreshing Microsoft Graph tokens

### 1.2048 - 2023-03-04

* Fixed 'Other provider' setup wizard

### 1.2047 - 2023-03-04

* Fixed authenticating Yahoo/AOL accounts
* Small improvements and minor bug fixes
* Updated translations

### 1.2046 - 2023-03-04

* Added sort options for filter rules
* Added option to disable auto hiding of answer button
* Added option to auto enable sync of new folders
* Added presets for snooze / delayed send
* Added account/folder colors to account/folder name in message header
* Added scrolling of original message when using up/down buttons
* Added Korean and Norwegian to DeepL
* Small improvements and minor bug fixes
* Updated AndroidX
* Updated translations

### 1.2045 - 2023-02-18

* Small improvements and minor bug fixes
* Updated AndroidX
* Updated translations

### 1.2043 - 2023-02-05

* Small improvements and minor bug fixes
* Updated material design library
* Updated translations

### 1.2042 - 2023-02-03

* Fixed confirming non-https links
* Small improvements and minor bug fixes
* Updated translations

### 1.2041 - 2023-02-02

* Added collapsing block quotes again
* Added biometric authentication to show passwords
* Added every day to rule relative time condition
* Small improvements and minor bug fixes
* Updated build tools
* Updated translations

### 1.2040 - 2023-01-31

* Reverted message text preview layout change
* Small improvements and minor bug fixes
* Updated translations

### 1.2039 - 2023-01-31

* Fixed upgrading from older versions
* Small improvements and minor bug fixes
* Updated translations

### 1.2038 - 2023-01-30

* Showing person icon for contacts without avatars
* Small improvements and minor bug fixes
* Updated translations

### 1.2037 - 2023-01-29

* Fixed archiving of sent messages
* Small improvements and minor bug fixes
* Updated translations

### 1.2036 - 2023-01-29

* Fixed folder item layout
* Small improvements and minor bug fixes
* Updated translations

### 1.2035 - 2023-01-28

* Added option to disable trashing sent messages when trashing a conversation
* Small improvements and minor bug fixes
* Updated translations

### 1.2034 - 2023-01-27

* Fixed sending attachments with POP3
* Added styling settings with an option to keep the selection
* Added option to select default folder (behavior settings)
* Small improvements and minor bug fixes
* Updated translations

### 1.2033 - 2023-01-26

* Fixed incorrect folder state icons
* Small improvements and minor bug fixes
* Updated translations

### 1.2032 - 2023-01-26

* Added local POP3 operations to reduce the number of account connections
* Small improvements and minor bug fixes
* Updated AndroidX
* Updated translations

### 1.2031 - 2023-01-24

* Added [cloud sync](https://github.com/M66B/FairEmail/blob/master/FAQ.md#faq189) to synchronize accounts across devices
* Added "*Don't ask again*" for mailto links
* Added inserting image links
* Added menu item to check HTML syntax of a signature
* Added option to disable last sync time in the navigation menu
* Added option to disable automatically blocking spam senders
* Added option to configure default answer button action
* Added option to automatically close conversations on sending messages
* Small improvements and minor bug fixes
* Updated translations

### 1.2030 - 2023-01-14

* Added backup settings tab page
* Added option to disable quick actions
* Improved performance
* Small improvements and minor bug fixes
* Updated AndroidX
* Updated translations

### 1.2029 - 2023-01-09

* Added auto hiding top toolbar when scrolling messages (can be turned off in the display settings)
* Added option to disable automatically plain text only when replying to a plain text only message
* Added option to show unread count badge at the top of the unread count widget
* Added option for normal importance quick action
* Small improvements and minor bug fixes
* Updated translations

### [Pelecanimimus](https://en.wikipedia.org/wiki/Pelecanimimus)

### 1.2028 - 2023-01-06

* Small improvements and minor bug fixes
* Updated translations

### 1.2027 - 2023-01-04

* Small improvements and minor bug fixes
* Updated translations

### 1.2026 - 2023-01-02

* Small improvements and minor bug fixes
* Updated translations

### 1.2025 - 2023-01-01

* Happy New Year / Frohes neues Jahr / Bonne Année
* Small improvements and minor bug fixes

### 1.2024 - 2022-12-31

* Small improvements and minor bug fixes

### 1.2023 - 2022-12-30

* Restored the bugfix and declared that the app is sending email addresses to third-parties in the Play Store data safety form when it is not :-(

### 1.2022 - 2022-12-30

* Reverted a bugfix to comply with Play Store policies
* Small improvements and minor bug fixes

### 1.2021 - 2022-12-30

* Disabled BIMI for the Play Store version
* Small improvements and minor bug fixes

### 1.2020 - 2022-12-30

* Fixed opening the app in some circumstances
* Small improvements and minor bug fixes

### 1.2019 - 2022-12-28

* Fixed push messages in some circumstances
* Small improvements and minor bug fixes

### 1.2018 - 2022-12-28

* Fixed occasional freezes
* Added option to run rules daily
* Added inserting lines to style toolbar
* Small improvements and minor bug fixes
* Updated translations

### 1.2017 - 2022-12-23

* Added option to disable unread shadow border
* Small improvements and minor bug fixes
* Updated translations

### 1.2016 - 2022-12-18

* Fixed crash introduced in previous version
* Small improvements and minor bug fixes

### 1.2015 - 2022-12-18

* Fixed default compose font / text color
* Updated translations

### 1.2014 - 2022-12-17

* Added saved search for specific account/folder
* Added option for default text color for message composer
* Added option to swap trash/archive button in bottom action bar
* Small improvements and minor bug fixes
* Updated translations

### 1.2013 - 2022-12-09

* Added scrolling/fixed style toolbar
* Added folder create button to folder selection dialog
* Small improvements and minor bug fixes
* Updated AndroidX
* Updated translations

### 1.2012 - 2022-12-01

* Small improvements and minor bug fixes

### Next version

* Added send option for default text color
* Added display option to swap trash/archive in bottom action bar
* Small improvements and minor bug fixes
* Updated translations

### 1.2011 - 2022-11-29

* Added optional button to show original message full screen
* Added optional colored star quick action button
* Small improvements and minor bug fixes
* Updated AndroidX
* Updated translations

### 1.2010 - 2022-11-25

* Fixed inserting links into signatures
* Small improvements and minor bug fixes

### 1.2009 - 2022-11-25

* Small improvements and minor bug fixes
* Updated translations

### 1.2008 - 2022-11-23

* Improved original message view scrolling
* Small improvements and minor bug fixes
* Updated translations

### [Ninjatitan](https://en.wikipedia.org/wiki/Ninjatitan)

### 1.2007 - 2022-11-17

* Small improvements and minor bug fixes
* Updated translations

### 1.2006 - 2022-11-16

* Added searching again on the server in another account/folder
* Small improvements and minor bug fixes
* Updated translations

### 1.2004 - 2022-11-15

* Added send reminder for no/suitable internet
* Added option to retain selection after quick action
* LanguageTool premium: check per paragraph
* Small improvements and minor bug fixes
* Updated libraries
* Updated translations

### 1.2003 - 2022-11-12

* Added option to remove tracking parameters by default (privacy settings tab page)
* Small improvements and minor bug fixes
* Updated translations

### 1.2002 - 2022-11-10

* Fixed Outlook / Office 365 authentication
* Updated translations

### 1.2001 - 2022-11-10

* Fixed Outlook / Office 365 OAuth in some cases
* Small improvements and minor bug fixes
* Updated translations

### 1.2000 - 2022-11-10

* Added OAuth for AOL (quick setup wizard)
* Added change password button (main settings/extras section)
* Added support for LanguageTool premium features, [see the FAQ](https://github.com/M66B/FairEmail/blob/master/FAQ.md#faq180)
* Added optional unified inbox navigation menu item (when the inboxes and unified folders diverge)
* Added zipping attachments in the message composer (long press attached file)
* Small improvements and minor bug fixes
* Updated AndroidX
* Updated translations

### 1.1999 - 2022-11-05

* Fixed refreshing OAuth tokens in some situations
* Small improvements and minor bug fixes
* Updated translations

### 1.1998 - 2022-11-05

* Fixed purging spam/trash in some situations

### 1.1997 - 2022-11-05

* Small improvements and minor bug fixes
* Updated translations

### 1.1996 - 2022-11-04

* Added auto storing iCalendar invitations, [see the FAQ](https://github.com/M66B/FairEmail/blob/master/FAQ.md#faq186)
* Added Jsoup selector conditions, [see the FAQ](https://github.com/M66B/FairEmail/blob/master/FAQ.md#faq71)
* Small improvements and minor bug fixes
* Updated translations

### [Mei long](https://en.wikipedia.org/wiki/Mei_long)

### 1.1995 - 2022-10-30

* Added selectable widget opacity for Android 12 and later
* Added option to auto encrypt when all public keys are available
* Small improvements and minor bug fixes
* Updated libraries
* Updated translations

### 1.1994 - 2022-10-29

* Fixed settings export for older devices
* Small improvements and minor bug fixes
* Updated translations

### 1.1993 - 2022-10-28

* Fixed rare crash
* Small improvements and minor bug fixes
* Updated translations

### 1.1992 - 2022-10-27

* Fixed creating folders

### 1.1991 - 2022-10-26

* Small improvements and minor bug fixes
* Updated AndroidX
* Updated translations

### 1.1990 - 2022-10-23

* Added decryption of protected content, see [the FAQ](https://github.com/M66B/FairEmail/blob/master/FAQ.md#faq184)
* Fixed British English translation again
* Small improvements and minor bug fixes
* Updated translations

### 1.1989 - 2022-10-22

* Fixed British English translation
* Small improvements and minor bug fixes
* Updated translations

### 1.1988 - 2022-10-22

* Small improvements and minor bug fixes
* Updated translations

### 1.1987 - 2022-10-21

* Improved settings file encryption, see [the FAQ](https://github.com/M66B/FairEmail/blob/master/FAQ.md#faq36)
* Small improvements and minor bug fixes
* Updated translations

### 1.1986 - 2022-10-19

* Improved password entry
* Improved protected content length check
* Fixed rebuilding full-text index
* Small improvements and minor bug fixes
* Updated translations

### 1.1985 - 2022-10-18

* Added password protected content, see [the FAQ](https://github.com/M66B/FairEmail/blob/master/FAQ.md#faq184)
* Small improvements and minor bug fixes
* Updated translations

### 1.[1984](https://en.wikipedia.org/wiki/Nineteen_Eighty-Four) - 2022-10-16

* Small improvements and minor bug fixes
* Updated translations

### 1.1983 - 2022-10-15

* Added subscript and superscript to message editor
* Small improvements and minor bug fixes
* Updated Public Suffix List
* Updated build tools
* Updated translations

### 1.1982 - 2022-10-14

* Small improvements and minor bug fixes
* Updated Public Suffix List
* Updated translations

### 1.1981 - 2022-10-13

* Added AND (+) and NOT (-) search terms to on-device searching, see [the FAQ](https://github.com/M66B/FairEmail/blob/master/FAQ.md#faq13)
* Added filter conditions to match signed/encrypted messages, see [the FAQ](https://github.com/M66B/FairEmail/blob/master/FAQ.md#faq71)
* Small improvements and minor bug fixes
* Updated Public Suffix List
* Updated translations

### 1.1980 - 2022-10-10

* Added *cc:*, *bcc:* search prefixes, see [the FAQ](https://github.com/M66B/FairEmail/blob/master/FAQ.md#faq13)
* Small improvements and minor bug fixes
* Updated translations

### 1.1979 - 2022-10-09

* Added *from:*, *to:* and *keyword:* search prefixes, see [the FAQ](https://github.com/M66B/FairEmail/blob/master/FAQ.md#faq13)
* Fixed orphan message files
* Small improvements and minor bug fixes
* Updated translations

### 1.1978 - 2022-10-08

* Fixed orphan message files
* Small improvements and minor bug fixes
* Updated translations

### 1.1977 - 2022-10-08

* Copy/delete instead of move message files
* Small improvements and minor bug fixes
* Updated translations

### 1.1976 - 2022-10-08

* © A means for the automated addition of intrinsically-paired punctuation marks to a text, through the use of text selection and interaction with a screen-based context menu
* Optimized storing of messages
* Small improvements and minor bug fixes
* Updated AndroidX
* Updated Public Suffix List
* Updated translations

### 1.1975 - 2022-10-06

* Added Thunderbird label colors
* Added decoding of Mandrill and Amazon tracking links
* Fixed decoding of embedded messages
* Reduced memory usage
* Small improvements and minor bug fixes
* Updated Public Suffix List
* Updated translations

### 1.1974 - 2022-10-03

* Added long press date header to select messages
* Added option to check paragraph with LanguageTool after a newline
* Small improvements and minor bug fixes
* Updated translations

### 1.1973 - 2022-10-01

* Added Ukrainian to DeepL languages
* Added showing inline images in EML files
* Improved word breaking for local searching
* Small improvements and minor bug fixes
* Updated Public Suffix List
* Updated translations

### 1.1972 - 2022-09-27

* Fixed crash

### 1.1971 - 2022-09-27

* Fixed sqlite compatibility
* Updated translations

### 1.1970 - 2022-09-27

* Switched to native sqlite
* Small improvements and minor bug fixes
* Updated translations

### 1.1969 - 2022-09-23

* Added Material You monochrome themes (Android 12+)
* Small improvements and minor bug fixes
* Updated AndroidX
* Updated translations

### 1.1968 - 2022-09-20

* Small improvements and minor bug fixes
* Updated translations

### 1.1967 - 2022-09-19

* Added warnings for unsafe attachment types
* Added experimental text block toolbar
* Added option for grouping messages by week
* Extended ipinfo with city, region and country
* Small improvements and minor bug fixes
* Updated translations

### 1.1966 - 2022-09-17

* Added create subfolder option to move filter rule
* Small improvements and minor bug fixes
* Updated translations

### 1.1965 - 2022-09-10

* Added an advanced account option to use a VPN connection only
* Reduced memory usage of message classifier
* Small improvements and minor bug fixes
* Updated AndroidX
* Updated translations

### [Ledumahadi](https://en.wikipedia.org/wiki/Ledumahadi)

### 1.1964 - 2022-09-05

* Added 'whois' to open link dialog options
* Small improvements and minor bug fixes
* Updated translations

### 1.1963 - 2022-09-03

* Small improvements and minor bug fixes
* Updated translations

### 1.1962 - 2022-09-02

* Added workaround for Outlook push messages (IMAP IDLE) bug
* Small improvements and minor bug fixes
* Updated translations

### 1.1961 - 2022-09-01

* Fixed OAuth
* Small improvements and minor bug fixes
* Updated translations

### 1.1960 - 2022-08-31

* Enabled sqlite sync extra

### 1.1959 - 2022-08-31

* Small improvements and minor bug fixes
* Updated translations

### 1.1958 - 2022-08-30

* Added extra small/large font size to message editor
* Small improvements and minor bug fixes
* Updated Public Suffix List
* Updated AndroidX
* Updated translations

### 1.1957 - 2022-08-22

* Added custom placeholder values for reply templates
* Small improvements and minor bug fixes
* Updated translations

### 1.1956 - 2022-08-20

* Added overflow menu item for larger message action buttons
* Added recognition of a series tracking parameters
* Small improvements and minor bug fixes
* Updated libraries
* Updated translations

### 1.1955 - 2022-08-18

* Small improvements and minor bug fixes
* Updated translations

### 1.1954 - 2022-08-17

* Small improvements and minor bug fixes
* Updated translations

### 1.1952 - 2022-08-16

* Small improvements and minor bug fixes
* Updated build tools (Android Studio, gradle)
* Updated translations

### 1.1951 - 2022-08-15

* Added option to download images, etc via secure connections only
* Small improvements and minor bug fixes
* Updated libraries (OAuth)
* Updated translations

### 1.1950 - 2022-08-13

* Fixed authenticating on-device Gmail accounts in some cases

### 1.1949 - 2022-08-13

* Fixed a crash caused by fixing an issue

### 1.1948 - 2022-08-13

* Extended unread shadow
* Small improvements and minor bug fixes
* Updated AndroidX
* Updated build tools (NDK)
* Updated translations

### 1.1947 - 2022-08-09

* Added POP3 batch delete
* Added FFSend (not available in the Play store version)
* Added option to disable Android photo picker (Android 13+)
* Small improvements and minor bug fixes
* Updated AndroidX, BouncyCastle and Public Suffix List
* Updated translations

### 1.1946 - 2022-07-27

* Small improvements and minor bug fixes
* Updated translations

### 1.1942 - 2022-07-25

* Improved VirusTotal integration
* Small improvements and minor bug fixes
* Updated translations

### 1.1941 - 2022-07-24

* Added VirusTotal integration
* Small improvements and minor bug fixes
* Updated translations

### [Kinnareemimus](https://en.wikipedia.org/wiki/Kinnareemimus)

### 1.1940 - 2022-07-21

* Added check for token expiration

### 1.1939 - 2022-07-21

* Fixed saving searches

### 1.1938 - 2022-07-21

* Enabled Gmail web OAuth flow again
* Small improvements and minor bug fixes
* Updated translations

### 1.1937 - 2022-07-20

* Small improvements and minor bug fixes
* Updated translations

### 1.1936 - 2022-07-20

* Disabled Gmail web OAuth flow
* Small improvements and minor bug fixes
* Updated translations

### 1.1935 - 2022-07-20

* Added editing saved search name, order (new) and color
* Small improvements and minor bug fixes
* Updated libraries
* Updated translations

### 1.1934 - 2022-07-17

* Added Gmail web OAuth flow
* Improved Wingdings support
* Small improvements and minor bug fixes
* Updated translations

### 1.1933 - 2022-07-16

* Added 10 minutes check frequency
* Added option to enable/disable LanguageTool
* Added option to require TLS 1.3
* Small improvements and minor bug fixes
* Updated translations

### 1.1932 - 2022-07-08

* Fixed threading when Message-ID empty
* Small improvements and minor bug fixes
* Updated translations

### 1.1931 - 2022-07-07

* Added option to delay notifications while connected to Android auto (*)
* Added option to show number of listed messages in the top action bar
* Added option to show HTML element titles
* Added configurable button to save raw message files
* Small improvements and minor bug fixes
* Updated translations

<sub>(*) Due to Play store policies this feature is not available in the Play store version; Android version 6 or later is required</sub>

### 1.1930 - 2022-07-04

* Small improvements and minor bug fixes
* Updated AndroidX
* Updated translations

### 1.1929 - 2022-07-02

* Fixed hiding more than 300 messages
* Small improvements and minor bug fixes
* Updated translations

### 1.1928 - 2022-06-30

* Added *Select app* to browser selection
* Small improvements and minor bug fixes
* Updated AndroidX
* Updated translations

### 1.1927 - 2022-06-25

* Added import file to signature editor
* Added option to restore app state on start
* Added edit account color to folder list menu
* Added create/delete notification channel to account popup menu
* Small improvements and minor bug fixes
* Updated libraries
* Updated translations

### [Juratyrant](https://en.wikipedia.org/wiki/Juratyrant)

### 1.1926 - 2022-06-23

* Added workaround for crash in Chrome taking down FairEmail
* Small improvements and minor bug fixes
* Updated translations

### 1.1925 - 2022-06-22

* Fixed crash in some situations
* Small improvements and minor bug fixes
* Updated translations

### 1.1924 - 2022-06-19

* Small improvements and minor bug fixes
* Updated translations

### 1.1923 - 2022-06-18

* Added option to delay notifications while on a call (Android 12 or later)
* Small improvements and minor bug fixes
* Updated translations

### 1.1922 - 2022-06-18

* Small improvements and minor bug fixes
* Updated translations

### 1.1921 - 2022-06-17

* Small improvements and minor bug fixes
* Updated translations

### 1.1920 - 2022-06-16

* Fixed double back to exit
* Improved browser selection
* Added forward as attachment to answer menu
* Small improvements and minor bug fixes

### 1.1919 - 2022-06-15

* Fixed fragment back
* Small improvements and minor bug fixes
* Updated AndroidX

### 1.1918 - 2022-06-15

* Added browser selection to open link dialog
* Small improvements and minor bug fixes
* Updated translations

### 1.1917 - 2022-06-14

* Fixed moving to selected folder
* Small improvements and minor bug fixes
* Updated translations

### 1.1916 - 2022-06-14

* Added option to suppress new message notifications when calling
* Small improvements and minor bug fixes
* Updated translations

### 1.1915 - 2022-06-13

* Fixed initializing option values

### 1.1914 - 2022-06-13

* Added option for automatic hyphenation
* Improved Android 13 compatibility
* Small improvements and minor bug fixes
* Updated translations

### 1.1913 - 2022-06-12

* Fixed asking for permissions on Android 12 and before
* Small improvements and minor bug fixes
* Updated translations

### 1.1912 - 2022-06-11

* Targetting SDK 33 (Android 13)
* Small improvements and minor bug fixes
* Updated AndroidX Webkit
* Updated translations

### 1.1911 - 2022-06-11

* Added encoding (character set) override option
* Added UTF-16 endianness detection
* Small improvements and minor bug fixes
* Updated AndroidX and material design library
* Updated translations

### 1.1910 - 2022-06-10

* Fixed dark theme / original message view on Android 12 and before
* Small improvements and minor bug fixes
* Updated translations

### 1.1909 - 2022-06-10

* Fixed dark theme / original message view on Android 13
* Updated translations

### 1.1908 - 2022-06-09

* Added searching for text in drafts
* Added OAuth for Gmail POP3 accounts
* Improved Android 13 compatibility (notification permissions)
* Small improvements and minor bug fixes
* Updated translations

### 1.1907 - 2022-06-07

* Fixed deleted POP3 messages reappearing
* Small improvements and minor bug fixes
* Updated translations

### 1.1906 - 2022-06-06

* Added POP3 swipe action to report spam / block sender
* Added POP3 report spam / block sender for multiple selected messages
* Added check to prevent blocking self
* Added suffix guessing on adding attachments
* Fixed startup issue for some devices / Android versions
* Small improvements and minor bug fixes
* Updated translations

### 1.1905 - 2022-06-03

* Added print selected text
* Added quick actions unread and permanent deletion
* Added Turkish and Indonesian to DeepL languages
* Added auto fixing filename suffix on adding image attachments
* Improved insert link dialog
* Small improvements and minor bug fixes
* Updated translations

### [Itemirus](https://en.wikipedia.org/wiki/Itemirus)

### 1.1904 - 2022-05-30

* Fixed duplicate archived Gmail drafts

### 1.1903 - 2022-05-30

* Fixed archiving/trashing Gmail drafts
* Auto block sender on moving (as opposed to reporting) messages to spam
* Small improvements and minor bug fixes
* Updated translations

### 1.1902 - 2022-05-29

* Fixed memory leak in some scenarios
* Fixed persistent loading spinner in some situations
* Small improvements and minor bug fixes
* Updated AndroidX
* Updated translations

### 1.1901 - 2022-05-27

* Small improvements and minor bug fixes
* Updated translations

### 1.1900 - 2022-05-25

* Fixed mini gallery not showing in some cases
* Fixed folder sync in some cases
* Fixed displaying/editing lists in some cases
* Updated privacy policy
* Small improvements and minor bug fixes
* Updated translations

### 1.1899 - 2022-05-18

* Small improvements and minor bug fixes
* Updated translations

### 1.1898 - 2022-05-15

* Small improvements and minor bug fixes
* Updated translations

### 1.1897 - 2022-05-14

* Added configurable quick actions
* Small improvements and minor bug fixes
* Updated translations

### 1.1896 - 2022-05-13

* Prevent blocking self (report spam)
* Preliminary Android 13 support (photo picker)
* Small improvements and minor bug fixes
* Updated translations

### 1.1895 - 2022-05-12

* Added quick mark as read button
* Added send option to disable forwarding as new conversation thread
* Small improvements and minor bug fixes
* Updated AndroidX / material design library
* Updated translations

### 1.1894 - 2022-05-11

* Fixed widgets for older Android versions
* Small improvements and minor bug fixes
* Updated build tools
* Updated translations

### 1.1893 - 2022-05-10

* Small improvements and minor bug fixes
* Updated translations

### 1.1892 - 2022-05-07

* Added optional day/night mode for widgets
* Small improvements and minor bug fixes
* Updated translations

### 1.1891b - 2022-05-05

* Added avatars option to message list widget
* Added option to use blocklists for POP3
* Small improvements and minor bug fixes
* Updated translations

### 1.1891a - 2022-05-03

* Fixed unified folders nav menu message count
* Small improvements and minor bug fixes
* Updated translations

### 1.1890 - 2022-05-03

* Small improvements and minor bug fixes
* Updated translations

### 1.1889 - 2022-05-02

* Added translate all button
* Small improvements and minor bug fixes
* Updated translations

### 1.1888 - 2022-05-01

* Added quick actions for selected messages
* Added widget option to disable separator lines
* Added widget highlight color selection
* Added search for sender for single selected message
* Small improvements and minor bug fixes
* Updated translations

### [Hulsanpes](https://en.wikipedia.org/wiki/Hulsanpes)

### 1.1887 - 2022-04-29

* Small improvements and minor bug fixes
* Updated translations

### 1.1886 - 2022-04-28

* Added option to auto save after entering a dot
* Added LanguageTool support (long press the 'Save' button)
* Small improvements and minor bug fixes
* Updated translations

### 1.1885 - 2022-04-26

* Fixed saving drafts
* Small improvements and minor bug fixes
* Updated translations

### 1.1884 - 2022-04-26

* Added option to highlight unread messages in the message list widget
* Small improvements and minor bug fixes
* Updated translations

### 1.1883 - 2022-04-25

* Added auto save draft for every new paragraph (can be turned off in the send settings)
* Small improvements and minor bug fixes
* Updated translations

### 1.1882 - 2022-04-25

* Fixed dark texts in dark themes
* Small improvements and minor bug fixes
* Updated translations

### 1.1881 - 2022-04-24

* Added advanced account option to sync outside schedule
* Small improvements and minor bug fixes
* Updated translations

### 1.1879 - 2022-04-23

* Added warning about airplane mode enabled
* Added advanced account option to connect via unmetered networks only
* Small improvements and minor bug fixes
* Updated translations

### 1.1878 - 2022-04-21

* Fixed printing
* Fixed signature verification in some cases
* Small improvements and minor bug fixes
* Updated translations

### 1.1877 - 2022-04-21

* Small improvements and minor bug fixes
* Updated AndroidX
* Updated translations

### 1.1876 - 2022-04-20

* Added auto select same identity for same recipient for new messages
* Added option to add signature to first reply only
* Added option to hide folders with all read messages (start screen only)
* Fixed memory leaks
* Small improvements and minor bug fixes
* Updated AndroidX
* Updated translations

### [Gobivenator](https://en.wikipedia.org/wiki/Gobivenator)

### 1.1875 - 2022-04-13

* Fixed crash on some Android versions
* Small improvements and minor bug fixes
* Updated translations

### 1.1874 - 2022-04-13

* Added padding option for tabular view in overflow menu
* Added selection of contact type (home, work, etc) when inserting contact group
* Fixed some memory leaks
* Small improvements and minor bug fixes
* Updated translations

### 1.1873 - 2022-04-09

* Fix scroll stuttering in some case
* Small improvements and minor bug fixes
* Updated translations

### 1.1872 - 2022-04-09

* Small improvements and minor bug fixes
* Updated translations

### 1.1871 - 2022-04-09

* Small improvements and minor bug fixes
* Updated translations

### 1.1870 - 2022-04-08

* Small improvements and minor bug fixes
* Updated build tools
* Updated translations

### 1.1869 - 2022-04-07

* Added DeepL HTML support
* Fixed inline image handling for external drafts
* Small improvements and minor bug fixes
* Updated translations

### 1.1868 - 2022-04-06

* Small improvements and minor bug fixes
* Updated Public Suffix List
* Updated build tools
* Updated translations

### 1.1867 - 2022-04-04

* Added highlighting (marking) of text
* Small improvements and minor bug fixes
* Updated translations

### 1.1866 - 2022-04-02

* Small improvements and minor bug fixes
* Updated translations

### 1.1865 - 2022-04-01

* Added searching in rule actions
* Small improvements and minor bug fixes
* Updated translations

### 1.1864 - 2022-03-30

* Fixed starting disabled accounts

### 1.1863 - 2022-03-30

* Converting background images into images (reformatted message view)
* Small improvements and minor bug fixes
* Updated translations

### 1.1862 - 2022-03-28

* Added local contact editor
* Added local contact groups
* Added block sender for POP3 accounts
* Small improvements and minor bug fixes
* Updated translations

### 1.1861 - 2022-03-25

* Added option to show account categories in the navigation menu
* Added managing filter rules to the navigation menu
* Small improvements and minor bug fixes
* Updated AndroidX
* Updated Public Suffix List
* Updated translations

### 1.1860 - 2022-03-23

* Added sent sound selection
* Small improvements and minor bug fixes
* Updated translations

### 1.1859 - 2022-03-22

* Showing common filter rule action values in rule lists
* Small improvements and minor bug fixes
* Updated translations

### 1.1858 - 2022-03-21

* Added remove all attachments button to message editor
* Showing filter rule condition values in rule lists
* Small improvements and minor bug fixes
* Updated translations

### 1.1857 - 2022-03-19

* Added inserting templates as text snippets
* Small improvements and minor bug fixes
* Updated translations

### 1.1856 - 2022-03-14

* Added click link feedback
* Added option for direct server search
* Improved favicon selection
* Improved DMARC report viewer
* Small improvements and minor bug fixes
* Updated translations

### 1.1855 - 2022-03-12

* Added option to show contents of zipped attachments (enabled by default)
* Added option to sort reply templates by frequency of use
* Added basic DMARC report viewer
* Enabled sqlite analyze
* Small improvements and minor bug fixes
* Updated translations

### 1.1854 - 2022-03-09

* Added some more BIP39 word lists
* Added CSS inherit support
* Targeting Android 12L (SDK 32)
* Small improvements and minor bug fixes
* Updated translations

### 1.1853 - 2022-03-07

* Added BIP39 word lists in various languages
* Small improvements and minor bug fixes
* Updated translations

### 1.1852 - 2022-03-07

* Added image dimensions to mini gallery
* Added PGP and S/MIME key indicators to address bubbles
* Added delete existing accounts option to import dialog
* Added clear all data settings tile
* Added remote clear all data via mnemonic
* Small improvements and minor bug fixes
* Updated translations

### [Fulgurotherium](https://en.wikipedia.org/wiki/Fulgurotherium)

### 1.1851 - 2022-03-02

* Small improvements and minor bug fixes
* Updated translations

### 1.1850 - 2022-02-28

* Small improvements and minor bug fixes
* Updated translations

### 1.1849 - 2022-02-26

* Fixed inserting photos after device rotation
* Showing if there are attachments in conversations
* Small improvements and minor bug fixes
* Updated translations

### 1.1848 - 2022-02-25

* Fixed POP3 delete
* Small improvements and minor bug fixes
* Updated translations

### 1.1847 - 2022-02-24

* Address bubbles: generated icons
* Address bubbles: RTL support
* Address bubbles: accessibility improvements
* Small improvements and minor bug fixes
* Updated translations

### 1.1846 - 2022-02-24

* Small improvements and minor bug fixes
* Updated translations

### 1.1845 - 2022-02-23

* Address bubble fixes and improvements
* Small improvements and minor bug fixes
* Updated translations

### 1.1844 - 2022-02-23

* Improved address bubble handling
* Added "extra small" image resize option
* Small improvements and minor bug fixes
* Updated translations

### 1.1843 - 2022-02-22

* Added address bubbles (enable via overflow menu / message editor)
* Small improvements and minor bug fixes
* Updated translations

### 1.1842 - 2022-02-20

* Added (black or) white theme
* Added option to always navigation from message list to folder list
* Small improvements and minor bug fixes
* Updated translations

### 1.1841 - 2022-02-19

* Improved plain text only check
* Updated Public Suffix List
* Preliminary Android 13 support
* Small improvements and minor bug fixes
* Updated translations

### 1.1840 - 2022-02-17

* Fixed auto linking of email addresses
* Small improvements and minor bug fixes
* Updated translations

### 1.1839 - 2022-02-16

* Added an option to select the long press answer button action
* Small improvements and minor bug fixes
* Updated translations

### 1.1838 - 2022-02-15

* Small improvements and minor bug fixes
* Updated translations

### 1.1837 - 2022-02-14

* Added menu item to show plain text part
* Added AMP email support
* Small improvements and minor bug fixes
* Updated translations

### 1.1836 - 2022-02-12

* Added option to disable using bundled fonts
* Small improvements and minor bug fixes
* Updated translations

### 1.1835 - 2022-02-11

* Added default display font setting
* Replaced Cambo by Caladea font
* Small improvements and minor bug fixes
* Updated translations

### 1.1834 - 2022-02-10

* Added Croscore and Crosextra fonts
* Small improvements and minor bug fixes
* Updated translations

### 1.1833 - 2022-02-07

* Added view original signature
* Added support for CSS text-transform
* Added option to disable divider lines for tabular layout
* Small improvements and minor bug fixes
* Updated translations

### 1.1832 - 2022-02-05

* Added saving S/MIME public keys
* Small improvements and minor bug fixes
* Updated translations

### 1.1831 - 2022-02-04

* Added slider to change message column width
* Added option for formal/informal DeepL translation
* Added insert line to long press menu
* Small improvements and minor bug fixes
* Updated libraries/AndroidX
* Updated translations

### [Epidexipteryx](https://en.wikipedia.org/wiki/Epidexipteryx)

### 1.1830 - 2022-02-02

* Fixed extra buttons option

### 1.1829 - 2022-02-02

* Reduced logging
* Small improvements and minor bug fixes
* Updated translations

### 1.1828 - 2022-02-01

* Small improvements and minor bug fixes
* Updated translations

### 1.1827 - 2022-02-01

* Fixed forward as attachment
* Small improvements and minor bug fixes
* Updated translations

### 1.1826 - 2022-01-31

* Added $$tls$ rule condition
* Small improvements and minor bug fixes
* Updated translations

### 1.1825 - 2022-01-30

* Show image thumbnails in message editor
* Small improvements and minor bug fixes
* Updated translations

### 1.1824 - 2022-01-29

* Show image thumbnails in message editor
* Small improvements and minor bug fixes
* Updated translations

### 1.1823 - 2022-01-29

* Small improvements and minor bug fixes
* Updated translations

### 1.1822 - 2022-01-28

* Small improvements and minor bug fixes
* Updated translations

### 1.1821 - 2022-01-25

* Fixed answer menu crash
* Small improvements and minor bug fixes
* Updated translations

### 1.1820 - 2022-01-24

* Small improvements and minor bug fixes
* Updated translations

### 1.1819 - 2022-01-23

* Fixed crash in error handling
* Small improvements and minor bug fixes
* Updated translations

### 1.1818 - 2022-01-22

* Added colors to reply templates
* Added displaying reply templates by group
* Added option to group messages by account category (default disabled)
* Small improvements and minor bug fixes
* Updated translations

### 1.1817 - 2022-01-21

* Fixed text context menu actions
* Small improvements and minor bug fixes
* Updated translations

### 1.1816 - 2022-01-20

* Small improvements and minor bug fixes
* Updated translations

### 1.1815 - 2022-01-19

* Small improvements and minor bug fixes
* Updated translations

### 1.1814 - 2022-01-18

* Added support for sensitivity indicator (personal, private, confidential)
* Added batch setting of message flags (protocol level)
* Small improvements and minor bug fixes
* Updated translations

### 1.1813 - 2022-01-17

* Fixed downloading attachments on demand
* Small improvements and minor bug fixes

### 1.1812 - 2022-01-17

* Small improvements and minor bug fixes
* Updated translations

### [Draconyx](https://en.wikipedia.org/wiki/Draconyx)

### 1.1811 - 2022-01-14

* Fixed scroll issue

### 1.1810 - 2022-01-14

* Fixed searching for options when swiping
* Small improvements and minor bug fixes
* Updated translations

### 1.1809 - 2022-01-14

* Reply with selected text in style
* Small improvements and minor bug fixes
* Updated translations

### 1.1808 - 2022-01-13

* Added share images button above mini gallery
* Small improvements and minor bug fixes
* Updated translations

### 1.1807 - 2022-01-11

* Fixed delay when going to a settings page
* Small improvements and minor bug fixes
* Updated translations

### 1.1806 - 2022-01-11

* Small improvements and minor bug fixes
* Updated translations

### 1.1805 - 2022-01-10

* Long screenshots (Android 12+)
* Small improvements and minor bug fixes
* Updated translations

### 1.1804 - 2022-01-08

* Added check for secure (TLS) transport (experimental)
* Removed double confirm for permanently deleting messages
* Allowing three tries for biometric authentication
* Fixed RTL for sent messages
* Small improvements and minor bug fixes
* Updated translations

### 1.1803 - 2022-01-06

* Added rule action to play (alarm) sound (experimental)
* Small improvements and minor bug fixes
* Updated build tools and libraries
* Updated translations

### 1.1802 - 2022-01-03

* Improved original message view scrolling
* Small improvements and minor bug fixes
* Updated translations

### 1.1801 - 2021-12-30

* Added rule action to permanently delete messages
* Using IMAP flags to store low/high importance
* Small improvements and minor bug fixes
* Updated translations

### 1.1800 - 2021-12-27

* Fixed crash when manually configuring an account
* Small improvements and minor bug fixes
* Updated translations

### 1.1799 - 2021-12-27

* Fixed removing inline images on replying/forwarding
* Small improvements and minor bug fixes
* Updated translations

### 1.1798 - 2021-12-27

* Play store only release
* Fixed removing inline images on replying/forwarding

### 1.1797 - 2021-12-27

* Added Outlook Tenant ID field
* Added option for numbered reply prefix
* Added conversion of OAuth to password authentication
* Improved handling of delivery/read receipts
* Small improvements and minor bug fixes
* Updated translations

### [Caudipteryx](https://en.wikipedia.org/wiki/Caudipteryx)

### 1.1796 - 2021-12-23

* Fixed incorrect background colors
* Small improvements and minor bug fixes

### 1.1795 - 2021-12-23

* Small improvements and minor bug fixes
* Updated translations

### 1.1794 - 2021-12-22

* Added logarithmic PIN failure delay of 3 seconds
* Small improvements and minor bug fixes
* Updated translations

### 1.1793 - 2021-12-20

* Fixed crash related to resending
* Added compact mode for accounts on start screen
* Small improvements and minor bug fixes
* Updated translations

### 1.1792 - 2021-12-18

* Fixed always resending (2)
* Small improvements and minor bug fixes
* Updated translations

### 1.1791 - 2021-12-18

* Fixed always resending
* Added receive option to group on sender/subject
* Small improvements and minor bug fixes
* Updated translations

### 1.1790 - 2021-12-16

* Small improvements and minor bug fixes
* Updated AndroidX
* Updated translations

### 1.1789 - 2021-12-14

* Added support for foldable devices
* Small improvements and minor bug fixes
* Updated build tools
* Updated translations

### 1.1788 - 2021-12-13

* Added experimental resend support (RFC2822 section 3.6.6)
* Small improvements and minor bug fixes
* Updated translations

### 1.1787 - 2021-12-11

* Fixed always downloading headers/bodies for rules requiring this
* Small improvements and minor bug fixes
* Updated translations

### 1.1786 - 2021-12-10

* Fixed marking messages read in some situations
* Small improvements and minor bug fixes
* Updated translations

### 1.1785 - 2021-12-09

* Added "text contains" filter rule condition
* Small improvements and minor bug fixes
* Updated translations

### 1.1784 - 2021-12-08

* Added display option to override widths in original message view
* Added sync twice within 30 seconds to sync all messages
* Small improvements and minor bug fixes
* Updated translations

### 1.1783 - 2021-12-02

* Added display option to use highlight color for unread shadow
* Added display option for wide color stripe
* Added notification/delete for POP3 when "leave deleted" is enabled
* Improved support for read-only folders
* Small improvements and minor bug fixes
* Updated translations

### 1.1782 - 2021-11-27

* Added optional set importance button
* Small improvements and minor bug fixes
* Updated translations

### 1.1781 - 2021-11-23

* Added behavior option to enable swipe right to reply
* Added separate sort order setting for unified folders
* Updated AndroidX
* Small improvements and minor bug fixes
* Updated translations

### [Banji](https://en.wikipedia.org/wiki/Banji)

### 1.1780 - 2021-11-15

* Fixed empty lines in message headers
* Improved handling of read-only folders
* Small improvements and minor bug fixes
* Updated translations

### 1.1779 - 2021-11-13

* Added using folder colors for Gmail labels
* Added highlighting of searched text in messages
* Added filter for trashed messages in conversations
* Small improvements and minor bug fixes
* Updated translations

### 1.1778 - 2021-11-11

* Fixed duplicate submenu icons
* Small improvements and minor bug fixes

### 1.1777 - 2021-11-11

* Small improvements and minor bug fixes
* Updated translations

### 1.1776 - 2021-11-10

* Added message menu icons
* Small improvements and minor bug fixes
* Updated translations

### 1.1775 - 2021-11-09

* Small improvements and minor bug fixes
* Updated AndroidX
* Updated translations

### 1.1774 - 2021-11-08

* Added option to configure card padding (3-dots overflow menu)
* Small improvements and minor bug fixes
* Updated translations

### 1.1773 - 2021-11-06

* Small improvements and minor bug fixes
* Updated translations

### 1.1772 - 2021-11-04

* Added check for sending to no-reply addresses
* Small improvements and minor bug fixes
* Updated translations

### 1.1771 - 2021-11-03

* Small improvements and minor bug fixes
* Updated translations

### 1.1770 - 2021-11-01

* Added option to lock app (biometric/PIN) on leaving app
* Small improvements and minor bug fixes
* Updated AndroidX
* Updated translations

### 1.1769 - 2021-10-28

* Fixed drafts not being removed
* Added Emoji font loading (privacy settings)
* Small improvements and minor bug fixes
* Updated AndroidX
* Updated translations

### 1.1768 - 2021-10-27

* Added Material You theme (Android 12)
* Small improvements and minor bug fixes
* Updated translations

### 1.1767 - 2021-10-26

* Small improvements and minor bug fixes
* Updated translations

### 1.1766

* Small improvements and minor bug fixes
* Updated translations

### 1.1765

* Added option to disable lock on screen off for biometric authentication
* Small improvements and minor bug fixes
* Updated translations

### 1.1764

* Added support for latin and roman numbered lists (view only)
* Report new messages when composing a message [1]
* Use account categories for identities
* Small improvements and minor bug fixes
* Updated translations

[1] This is an experiment which needs to be enabled in the miscellaneous settings.

### 1.1763

* Small improvements and minor bug fixes
* Updated libraries
* Updated translations

### 1.1762

* Small improvements and minor bug fixes
* Updated translations

### 1.1761

* Small improvements and minor bug fixes
* Updated translations

### 1.1760

* Added multiple select spam / block sender
* Added conditional searching via search index
* Small improvements and minor bug fixes
* Updated translations

### 1.1757

* Improved send progress calculation
* Small improvements and minor bug fixes
* Updated translations

### 1.1756

* Added settings import result dialog
* Added send progress bar in sending notification
* Small improvements and minor bug fixes
* Updated translations

### 1.1755

* Added no font option for outgoing messages (send settings)
* Reduced memory usage
* Small improvements and minor bug fixes
* Updated translations

### [Adratiklit](https://en.wikipedia.org/wiki/Adratiklit)

### 1.1754

* Small improvements and minor bug fixes
* Updated translations

### 1.1752

* Added account categories [1]
* Small improvements and minor bug fixes
* Updated translations

[1] accounts, unified folders and messages in the unified inbox will be grouped by category.

### 1.1751

* Fixed updating system folder properties

### 1.1750

* Auto reselect system folders

### 1.1749

* Fixed handling namespace errors

### 1.1748

* Small improvements and minor bug fixes
* Updated translations

### 1.1747

* Disabled Android Auto support for the Play store version [1]
* Small improvements and minor bug fixes
* Updated translations

[1] Google does not allow email apps with Android Auto support, see the FAQ.

### 1.1746

* Enabled Android auto support (see the FAQ for details)

### [Zanabazar](https://en.wikipedia.org/wiki/Zanabazar_junior)

### 1.1745

* Auto delete stale grouped operations

### 1.1744

* Small improvements and minor bug fixes
* Updated translations

### 1.1743

* Fixed listing personal root namespace
* Small improvements and minor bug fixes
* Updated translations

### 1.1742

* Small improvements and minor bug fixes
* Updated AndroidX
* Updated translations

### 1.1741

* Fixed empty account/identity list crash
* Updated AndroidX
* Updated translations

### 1.1740

* Added importing/exporting of vCards for local contact database
* Added option to show number of unread drafts in the navigation menu
* Added option to disable collapsing on manually marking read/unread
* Reduced memory usage
* Small improvements and minor bug fixes

### 1.1739

* Showing search index state
* Small improvements and minor bug fixes
* Updated translations

### 1.1738

* Added theme option for always light message editor
* Small improvements and minor bug fixes
* Updated translations

### 1.1737

* Fixed crash

### 1.1736

* Small improvements and minor bug fixes

### 1.1735

* Added guided workaround for Outlook authentication errors

### 1.1734

* Added color to saved searches

### 1.1733

* Added saved searches (experimental)

### 1.1732

* Added collapsing of navigation menu folders
* Added theme option for default light original message view
* Unified colors based on account folder colors
* Showing folders of all personal namespaces
* Improved Android 12 support
* Fixed all reported bugs

### [Yaverlandia](https://en.wikipedia.org/wiki/Yaverlandia)

### 1.1731

* Fixed invalid error reports

### 1.1730

* Small improvements and minor bug fixes

### 1.1729

* Added miscellaneous option to disable showing the changelog

### 1.1728

* Prevent suggesting spam contacts
* Confirm deleting block sender rules

### 1.1727

* Following dark/light theme for original message view
* Added message menu item / optional button to force light theme for original message view
* Moved block sender rules to local contact database to make it a free feature
* Fixed verifying some S/MIME signatures

### 1.1726

* Show in-app changelog after updating

### 1.1725

* Added in-app changelog

### 1.1724

* Added display option for fixed date header
* Moved navigation folders under accounts in the navigation menu

### 1.1723

* Fixed polling sometimes stopping

### 1.1722

* Added sort folders on unread messages option
* Added Outlook .msg file decoder

### 1.1721

* Added decoding of Sophos Email Appliance links
* Updated libraries

### 1.1720

* Moved outbox to unified folders in navigation menu
* Added connection option to connect via VPN only
* Added sqlite checkpoint after processing operations

### [Xiyunykus](https://en.wikipedia.org/wiki/Xiyunykus)

### 1.1719

* Added tap on folder name to go to folder (conversation/message view only)
