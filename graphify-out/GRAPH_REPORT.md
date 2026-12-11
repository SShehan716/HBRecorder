# Graph Report - Misty-Screen-Recoder(lite)  (2026-12-09)

## Corpus Check
- 52 files · ~34,717 words
- Verdict: corpus is large enough that graph structure adds value.

## Summary
- 742 nodes · 1589 edges · 45 communities (33 shown, 12 thin omitted)
- Extraction: 90% EXTRACTED · 10% INFERRED · 0% AMBIGUOUS · INFERRED: 153 edges (avg confidence: 0.81)
- Token cost: 0 input · 0 output

## Graph Freshness
- Built from commit: `fe232dbd`
- Run `git rev-parse HEAD` and compare to check if the graph is stale.
- Run `graphify update .` after code changes (no API cost).

## Community Hubs (Navigation)
- MainActivity Core Recording Flow
- Trim Utilities & Video Editing
- File Naming & Output Watching
- Recordings Library UI
- Recording Settings & Format Config
- App Init & PIN Security
- Vault Encryption & Storage
- Audio Source Guide & Project Docs
- Advanced Settings Fragment
- Trim Activity Playback
- Quick Settings Fragment
- App Launcher Icons (hdpi/xhdpi/xxhdpi)
- Settings Activity & Preferences
- Floating Dock Service
- Recording Countdown Timer
- ViewPager Adapter
- Adaptive Icon Foreground Branding
- Dock Command Notification Receiver
- Log Utilities
- Instrumented Test
- Instrumented Test (duplicate)
- Unit Test
- Vault Subsystem (docs hyperedge)
- GitHub Issue Triage Workflow
- Gradle Wrapper Script
- Unit Test (duplicate)
- Round Launcher Icon (xxhdpi)
- Manifest & Launcher Icon (mdpi)
- Recordings Pipeline (docs hyperedge)
- Play Store Icon & Brand Identity
- Foreground Icon Recording Dot
- Trim Pipeline (docs hyperedge)
- HBRecorder Error Constants
- VideoPlayerActivity (docs)
- .onCreate
- Architecture
- Implementation Plan - Resolve Advertising ID Declaration Conflict
- .setOnClickListeners
- .setupDropdowns
- Walkthrough - Privacy Policy Alignment
- HBRecorderListener
- CLAUDE.md

## God Nodes (most connected - your core abstractions)
1. `MainActivity` - 96 edges
2. `HBRecorder` - 57 edges
3. `HBRecorderCodecInfo` - 39 edges
4. `AdvancedSettingsFragment` - 29 edges
5. `ScreenRecordService` - 28 edges
6. `RecordingItem` - 24 edges
7. `RecordingsActivity` - 24 edges
8. `VaultActivity` - 22 edges
9. `VaultManager` - 21 edges
10. `RecordingsAdapter` - 19 edges

## Surprising Connections (you probably didn't know these)
- `AndroidManifest.xml (app module)` --references_as_roundIcon--> `ic_launcher_round.png (mdpi)`  [AMBIGUOUS]
  app/src/main/AndroidManifest.xml → app/src/main/res/mipmap-mdpi/ic_launcher_round.png
- `AndroidManifest.xml (app module)` --declares_round_launcher_icon--> `ic_launcher_round.png (xxxhdpi)`  [INFERRED]
  app/src/main/AndroidManifest.xml → app/src/main/res/mipmap-xxxhdpi/ic_launcher_round.png
- `AdvancedSettingsFragment` --references--> `HBRecorder`  [EXTRACTED]
  app/src/main/java/com/ss/Misty_Screen_Recoder_lite/AdvancedSettingsFragment.java → hbrecorder/src/main/java/com/hbisoft/hbrecorder/HBRecorder.java
- `MainActivity` --references--> `HBRecorder`  [EXTRACTED]
  app/src/main/java/com/ss/Misty_Screen_Recoder_lite/MainActivity.java → hbrecorder/src/main/java/com/hbisoft/hbrecorder/HBRecorder.java
- `MainActivity` --implements--> `HBRecorderListener`  [EXTRACTED]
  app/src/main/java/com/ss/Misty_Screen_Recoder_lite/MainActivity.java → hbrecorder/src/main/java/com/hbisoft/hbrecorder/HBRecorderListener.java

## Import Cycles
- None detected.

## Hyperedges (group relationships)
- **GitHub Issue Triage Workflow** — github_issue_template_bug_report, github_issue_template_feature_request, github_issue_template_question, github_stale [INFERRED 0.85]

## Communities (45 total, 12 thin omitted)

### Community 0 - "MainActivity Core Recording Flow"
Cohesion: 0.05
Nodes (19): AutoCompleteTextView, BroadcastReceiver, Bundle, EditText, Intent, Menu, MenuItem, Override (+11 more)

### Community 1 - "Trim Utilities & Video Editing"
Cohesion: 0.08
Nodes (21): AudioRecord, BufferInfo, InternalAudioCapture, MediaMuxer, MediaProjection, RequiresApi, IBinder, Intent (+13 more)

### Community 2 - "File Naming & Output Watching"
Cohesion: 0.07
Nodes (9): Context, SharedPreferences, RecordingSettings, Test, RecordingSettingsTest, HBRecorder, Context, RequiresApi (+1 more)

### Community 3 - "Recordings Library UI"
Cohesion: 0.08
Nodes (24): Adapter, AlertDialog, Uri, RecordingItem, Bundle, Intent, Menu, MenuItem (+16 more)

### Community 4 - "Recording Settings & Format Config"
Cohesion: 0.18
Nodes (3): HBRecorderCodecInfo, Context, RecordingInfo

### Community 5 - "App Init & PIN Security"
Cohesion: 0.12
Nodes (11): Context, SharedPreferences, PinManager, Bundle, EditText, Menu, MenuItem, Override (+3 more)

### Community 6 - "Vault Encryption & Storage"
Cohesion: 0.11
Nodes (9): VaultCrypto, Callback, FileCallback, Context, Handler, Uri, VaultItem, VaultManager (+1 more)

### Community 7 - "Audio Source Guide & Project Docs"
Cohesion: 0.08
Nodes (25): **1. Corrected Audio Source Options:**, **2. Smart Audio Source Selection:**, **3. Improved User Experience:**, 🚀 **Additional Improvements:**, Android Version Detection for Internal Audio, Audio Source Configuration Guide, ✅ Audio Source Issues Fixed, Automatic Fallback on Audio Source Failure (+17 more)

### Community 9 - "Trim Activity Playback"
Cohesion: 0.13
Nodes (16): Bundle, ExoPlayer, Override, TextView, Uri, TrimActivity, Bundle, ExoPlayer (+8 more)

### Community 10 - "Quick Settings Fragment"
Cohesion: 0.15
Nodes (12): Bundle, CheckBox, LayoutInflater, Nullable, Override, View, ViewGroup, OnSettingsChangedListener (+4 more)

### Community 11 - "App Launcher Icons (hdpi/xhdpi/xxhdpi)"
Cohesion: 0.11
Nodes (22): Misty Screen Recorder (lite) Android app, AndroidManifest.xml (app module), icon.png (App Icon), App Launcher Icon (hdpi), ic_launcher_round.png (mipmap-hdpi): round Android launcher icon, dark indigo/purple filled circle background with a centered white ring/circle outline containing a solid red dot, evoking a camcorder/record-button glyph representing the screen recorder app, ic_launcher_round.png (mdpi), ic_launcher.png (xhdpi launcher icon), ic_launcher_foreground.png (xhdpi) (+14 more)

### Community 12 - "Settings Activity & Preferences"
Cohesion: 0.19
Nodes (11): Bundle, MenuItem, Override, MainPreferenceFragment, SettingsActivity, ListPreference, OnPreferenceChangeListener, OnPreferenceClickListener (+3 more)

### Community 13 - "Floating Dock Service"
Cohesion: 0.25
Nodes (9): FloatingDockService, Handler, IBinder, Intent, Nullable, Override, View, LayoutParams (+1 more)

### Community 14 - "Recording Countdown Timer"
Cohesion: 0.22
Nodes (3): Countdown, Timer, TimerTask

### Community 15 - "ViewPager Adapter"
Cohesion: 0.27
Nodes (6): Fragment, NonNull, Override, ViewPagerAdapter, FragmentActivity, FragmentStateAdapter

### Community 16 - "Adaptive Icon Foreground Branding"
Cohesion: 0.25
Nodes (9): Misty Screen Recorder (lite) app (com.ss.Misty_Screen_Recoder_lite), ic_launcher_foreground.png (mipmap-hdpi), ic_launcher_foreground.png (mdpi), ic_launcher_foreground.png (xxhdpi) - adaptive icon foreground layer, Android Adaptive Icon (foreground/background layer system), Camcorder/video-camera icon motif (white body, red record circle, triangular lens flap), Japan flag (Nisshoki) visual motif — white field with centered red disc, Misty Screen Recorder (lite) app branding/identity (+1 more)

### Community 17 - "Dock Command Notification Receiver"
Cohesion: 0.43
Nodes (5): BroadcastReceiver, Context, Intent, Override, NotificationReceiver

### Community 18 - "Log Utilities"
Cohesion: 0.19
Nodes (9): Context, Uri, TrimUtils, ContentValues, FileDescriptor, AvMuxer, MediaMuxer, RequiresApi (+1 more)

### Community 19 - "Instrumented Test"
Cohesion: 0.60
Nodes (3): ExampleInstrumentedTest, RunWith, Test

### Community 20 - "Instrumented Test (duplicate)"
Cohesion: 0.60
Nodes (3): ExampleInstrumentedTest, RunWith, Test

### Community 22 - "Vault Subsystem (docs hyperedge)"
Cohesion: 0.11
Nodes (8): FileObserver, Override, SingleFileObserver, Intent, Override, HBRecorderListener, RequiresApi, MyListener

### Community 24 - "Gradle Wrapper Script"
Cohesion: 0.83
Nodes (3): gradlew script, die(), warn()

### Community 26 - "Round Launcher Icon (xxhdpi)"
Cohesion: 0.67
Nodes (3): Round adaptive launcher icon (concept), ic_launcher_round.png (xxhdpi), Misty Screen Recorder (lite) app

### Community 27 - "Manifest & Launcher Icon (mdpi)"
Cohesion: 0.67
Nodes (3): AndroidManifest.xml (app module), ic_launcher.png (mdpi launcher icon), Video camera launcher icon branding concept (red circular camera glyph on dark purple rounded-square background)

### Community 28 - "Recordings Pipeline (docs hyperedge)"
Cohesion: 0.24
Nodes (6): Context, Intent, Override, SuppressWarnings, RecordTileService, TileService

### Community 34 - "VideoPlayerActivity (docs)"
Cohesion: 0.33
Nodes (7): Bundle, CheckBox, LayoutInflater, Nullable, Override, View, ViewGroup

### Community 37 - "Architecture"
Cohesion: 0.18
Nodes (9): Architecture, Floating dock, Logging, Project overview, Quick Settings tile, Recording pipeline, Recordings library & playback, Signing / release (+1 more)

### Community 38 - "Implementation Plan - Resolve Advertising ID Declaration Conflict"
Cohesion: 0.22
Nodes (8): Documentation & Compliance, Implementation Plan - Resolve Advertising ID Declaration Conflict, Manual Verification, [MODIFY] [privacy_policy.html](file:///Users/sachinshehan/Documents/Projects/Android Studio- Projects/Misty-Screen-Recoder(lite)/privacy_policy.html), [MODIFY] [strings.xml](file:///Users/sachinshehan/Documents/Projects/Android Studio- Projects/Misty-Screen-Recoder(lite)/app/src/main/res/values/strings.xml), Proposed Changes, User Review Required, Verification Plan

### Community 40 - ".setupDropdowns"
Cohesion: 0.40
Nodes (3): Override, MyApplication, Application

### Community 41 - "Walkthrough - Privacy Policy Alignment"
Cohesion: 0.33
Nodes (5): Changes Made, Documentation, Next Steps for You, [privacy_policy.html](file:///Users/sachinshehan/Documents/Projects/Android Studio- Projects/Misty-Screen-Recoder(lite)/privacy_policy.html), Walkthrough - Privacy Policy Alignment

## Ambiguous Edges - Review These
- `ic_launcher_round.png (mipmap-hdpi): round Android launcher icon, dark indigo/purple filled circle background with a centered white ring/circle outline containing a solid red dot, evoking a camcorder/record-button glyph representing the screen recorder app` → `ic_launcher_round.png (xxxhdpi)`  [AMBIGUOUS]
  app/src/main/res/mipmap-xxxhdpi/ic_launcher_round.png · relation: same_asset_different_density_as
- `ic_launcher_round.png (mdpi)` → `AndroidManifest.xml (app module)`  [AMBIGUOUS]
  app/src/main/res/mipmap-mdpi/ic_launcher_round.png · relation: references_as_roundIcon
- `ic_launcher_round.png (xhdpi round launcher icon)` → `ic_launcher_round.png (xxxhdpi)`  [AMBIGUOUS]
  app/src/main/res/mipmap-xxxhdpi/ic_launcher_round.png · relation: same_asset_different_density_as

## Knowledge Gaps
- **50 isolated node(s):** `Constants`, `User Review Required`, `[MODIFY] [privacy_policy.html](file:///Users/sachinshehan/Documents/Projects/Android Studio- Projects/Misty-Screen-Recoder(lite)/privacy_policy.html)`, `[MODIFY] [strings.xml](file:///Users/sachinshehan/Documents/Projects/Android Studio- Projects/Misty-Screen-Recoder(lite)/app/src/main/res/values/strings.xml)`, `Manual Verification` (+45 more)
  These have ≤1 connection - possible missing edges or undocumented components.
- **12 thin communities (<3 nodes) omitted from report** — run `graphify query` to explore isolated nodes.

## Suggested Questions
_Questions this graph is uniquely positioned to answer:_

- **What is the exact relationship between `ic_launcher_round.png (mipmap-hdpi): round Android launcher icon, dark indigo/purple filled circle background with a centered white ring/circle outline containing a solid red dot, evoking a camcorder/record-button glyph representing the screen recorder app` and `ic_launcher_round.png (xxxhdpi)`?**
  _Edge tagged AMBIGUOUS (relation: same_asset_different_density_as) - confidence is low._
- **What is the exact relationship between `ic_launcher_round.png (mdpi)` and `AndroidManifest.xml (app module)`?**
  _Edge tagged AMBIGUOUS (relation: references_as_roundIcon) - confidence is low._
- **What is the exact relationship between `ic_launcher_round.png (xhdpi round launcher icon)` and `ic_launcher_round.png (xxxhdpi)`?**
  _Edge tagged AMBIGUOUS (relation: same_asset_different_density_as) - confidence is low._
- **Why does `MainActivity` connect `MainActivity Core Recording Flow` to `File Naming & Output Watching`, `Recordings Library UI`, `.onCreate`, `Advanced Settings Fragment`, `Trim Activity Playback`, `Quick Settings Fragment`, `Log Utilities`, `Vault Subsystem (docs hyperedge)`, `Trim Pipeline (docs hyperedge)`?**
  _High betweenness centrality (0.210) - this node is a cross-community bridge._
- **Why does `HBRecorder` connect `File Naming & Output Watching` to `MainActivity Core Recording Flow`, `Trim Utilities & Video Editing`, `VideoPlayerActivity (docs)`, `.onCreate`, `Recording Settings & Format Config`, `Advanced Settings Fragment`, `Recording Countdown Timer`, `Vault Subsystem (docs hyperedge)`?**
  _High betweenness centrality (0.146) - this node is a cross-community bridge._
- **Why does `HBRecorderCodecInfo` connect `Recording Settings & Format Config` to `MainActivity Core Recording Flow`, `Trim Utilities & Video Editing`, `VideoPlayerActivity (docs)`, `.onCreate`, `.setOnClickListeners`, `Advanced Settings Fragment`, `Trim Pipeline (docs hyperedge)`?**
  _High betweenness centrality (0.063) - this node is a cross-community bridge._
- **Are the 3 inferred relationships involving `HBRecorderCodecInfo` (e.g. with `.getDefaultHeight()` and `.getDefaultWidth()`) actually correct?**
  _`HBRecorderCodecInfo` has 3 INFERRED edges - model-reasoned connections that need verification._