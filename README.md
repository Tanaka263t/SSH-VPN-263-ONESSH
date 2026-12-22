# Build steps

1. Upload `part1-app.zip` to `part4-lib-x86_64.zip` to the repository root. Do not unzip them.
2. Add file > Create new file, name it `.github/workflows/build.yml`, paste the contents of build.yml, and commit.
3. Open Actions > Build APK > Run workflow (branch: main).
4. Download the `apks` artifact. Most phones need `onessh-arm64-v8a.apk`.

## Notes
- The APK is packed from the existing `classes.dex`. Editing files in `sources/` does not change the app.
- Without signing secrets, each build gets a new temporary key, so uninstall the old app first.
  For a fixed key, add the secrets KEYSTORE_BASE64, KEYSTORE_PASSWORD (store and key password) and KEY_ALIAS.
