# Build steps

1. Open Actions > Build APK > Run workflow (branch: main).
2. Download the `apks` artifact. Most phones need `OneSSH-Pro-arm64-v8a.apk`.

## Notes
- `part1-app.zip` contains the existing prebuilt `classes.dex` and Android resources; the other archives contain native tunnel libraries.
- The Java files under `app/src/main/java` are decompiled output, not the original buildable source. The workflow preserves the prebuilt DEX to avoid replacing working VPN code with an unsafe reconstruction. Changes in those Java files are therefore not included in the APK.
- The package ID and cloud profile format are unchanged, so existing cloud configs remain compatible with the repackaged APK.
- Without the original signing secrets, the workflow creates a temporary-signed test APK. It cannot update an official install, may require uninstalling (which can erase app data), and the app's certificate pin may block VPN connections. `BUILD_WARNING.txt` is included in that artifact.
- Applying runtime/UI changes safely requires the original Android Studio project and source files.
