CROSSOVER ROULETTE — ANDROID STUDIO PROJECT

This is an Android app project intended to be opened and built on a Windows PC using Android Studio.
It is not a Windows .exe. Windows is used to edit/build the Android app; the output will be an Android APK.

OPEN IT
1. Download and extract CrossoverRoulette-Windows-Android-Project.zip.
2. Install Android Studio if you do not already have it.
3. In Android Studio choose File > Open.
4. Select the extracted CrossoverRoulette folder (the one containing settings.gradle).
5. Allow Gradle sync. If Android Studio asks to install Android SDK Platform 35 or build tools, accept the installation.
6. To test: connect an Android phone with USB debugging enabled, or create an emulator in Device Manager, then press the green Run triangle.
7. To make an APK: choose Build > Build Bundle(s) / APK(s) > Build APK(s).
8. Android Studio will show a notification with a link to the generated APK. The usual location is app/build/outputs/apk/debug/app-debug.apk.

NOTES
- This is a starter fan-concept roulette app with original mystery character silhouettes and rarity-inspired colors.
- It uses no Fortnite/Epic Games artwork, logos, character assets, or official affiliation.
- Internet is needed the first time Gradle downloads the Android build plugin and SDK components.
- If Gradle sync fails, check that Android Studio is using JDK 17 and that Android SDK Platform 35 is installed.
