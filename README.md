# Build steps

1. Open Actions > Build APK > Run workflow (branch: main).
2. Download the `apks` artifact. Most phones need `OneSSH-Pro-arm64-v8a.apk`.

## Notes
- App code lives in `app/src/main/java` and is compiled into the APK by the workflow.
- `part1-app.zip` contains Android resources; the other archives contain native tunnel libraries.
- The client applies no configured bandwidth cap; real throughput depends on the device, network, provider, and tunnel server.
- The app verifies its signing certificate, so builds require its original `KEYSTORE_BASE64`, `KEYSTORE_PASSWORD`, and `KEY_ALIAS` secrets.
