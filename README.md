# HIND AI CONTROL 1.0.0

Native Android Kotlin project, Arabic RTL, dark/purple interface, no API key and no account required.

## Included
- Lists launcher apps installed on the device and refreshes the list.
- Selects and opens the chosen app.
- Offline Arabic request planner for common video-editing and graphic-design workflows.
- Stores a short local task history in private app preferences.
- Optional Android Accessibility Service. A user presses the explicit action button to attempt one visible text-matched click. It does not run hidden autonomous workflows or monitor/upload screen contents.
- Clear UI notice about local rule-based planning vs a real language model.

## Important limitations
This is a functional offline assistant shell, not a general-purpose, unlimited AI model. The included planner uses local rules and does not understand arbitrary requests like a large language model. App-specific automation is not guaranteed: labels, layouts, permissions and app versions vary. CapCut/Canva may restrict actions, and many operations (importing media, timeline editing, exporting) require app-specific integration or user interaction. Android background execution cannot freely control other apps.

No API key is needed because no cloud AI is called. For stronger offline natural-language intelligence, integrate a compatible on-device model (for example a quantized GGUF model through a native inference runtime) and provide the model file separately; model size, RAM, storage and device performance determine feasibility.

## Build
Open this folder in Android Studio, use JDK 17, install Android SDK Platform 35 and Android Gradle Plugin compatible with your Android Studio, then sync and build `:app:assembleDebug`.

## Permission
Enable HIND AI CONTROL under Android Settings > Accessibility only if you want the explicit visible-element click helper. Disable it any time from the same settings page.
