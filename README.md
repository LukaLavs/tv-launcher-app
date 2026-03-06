# One Purpuse Android TV Launcher

A lightweight **Android TV launcher** that **boots directly into a target app** (default: SmartTube). By bypassing the standard Google TV UI, it eliminates bloatware, reduces RAM usage, and turns the TV into a single-purpose device.

**Main logic** is found in `MainActivity.kt` and in `AndroidManifest.xml`.

### Deployment

**Build** APK with Android Studio (or similar); **sideload** with ADB; and **set as default**.


**Note 1.:** Prebuilded APK is avalible in Releases section.

**Note 2:** Ensure the target application (here: SmartTube) is pre-installed on the device with the matching package name.

