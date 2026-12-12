# sanctuaryn — Android Native Kotlin starter

Cyberpunk Neon Red Android UI foundation built with Kotlin and Jetpack Compose.

## Build APK with GitHub Actions
1. Create a GitHub repository.
2. Upload the contents of this project (not the ZIP file itself) to the repository's `main` branch.
3. Open the **Actions** tab.
4. Select **Build sanctuaryn APK** and choose **Run workflow**, or push a commit to `main`.
5. When the run completes, open it and download the `sanctuaryn-debug-apk` artifact.

The workflow uses Java 17, Android SDK 35, and Gradle 8.11.1. It builds a debug APK.

## Included
- Landscape-only activity
- Dark cyberpunk / neon red theme
- Dashboard, Game Library, Mapping, Sensitivity, Overlay, Settings screens
- Sensitivity sliders (currently in-memory only)
- Minimal edge overlay service scaffold
- GitHub Actions APK build workflow

## Not included
- Automated touch injection into third-party games
- Anti-cheat bypass or stealth behavior
- Macro / rapid-fire automation

## Notes
This is a starter foundation, not a finished production app. The overlay service is a minimal scaffold and still needs explicit permission handling, lifecycle testing, and device testing. No Gradle wrapper binaries are included; the GitHub workflow installs Gradle 8.11.1 directly.
