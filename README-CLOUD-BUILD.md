# Build the APK from an Android phone (cloud build)

1. Extract this ZIP on your phone.
2. Create a GitHub account at https://github.com if you do not have one.
3. On GitHub, create a new public or private repository named `DataSellIndia`.
4. Open the repository, choose **Add file → Upload files**, and upload the *contents* of the extracted project folder (including the hidden `.github` folder and its workflow file). If the phone file picker hides `.github`, create `.github/workflows/android-apk.yml` using **Add file → Create new file** and paste the contents from the included workflow file.
5. Commit the files to the `main` branch.
6. Open the repository's **Actions** tab. Select **Build DataSell India APK**, choose **Run workflow**, then confirm **Run workflow**.
7. Wait for the run to finish successfully. Open that run, scroll to **Artifacts**, and download `DataSellIndia-debug-apk`.
8. Extract the downloaded artifact ZIP; it contains `app-debug.apk`. Tap it to install. Android may ask you to allow installs from that browser/file manager.

The build creates a debug APK for testing, not a Play Store release. Keep your GitHub repository private if you do not want to publish the source code. Never upload signing keys, passwords, or payment credentials.
