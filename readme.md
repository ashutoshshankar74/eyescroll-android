
# EyeScroll 👁️

**Control your scrolling experience using eye movements and blinks.**

EyeScroll is an experimental Android application designed to enable hands-free navigation of short-video feeds using computer vision and Android accessibility services.

The initial goal is to develop a personal prototype that can recognize eye movements and translate them into mobile gestures.

## 🎯 Project Objective

Build a mobile application that allows users to:

- Scroll to the next video by looking up.
- Scroll to the previous video by looking down.
- Execute configurable actions through left/right eye movements.
- Pause or resume content using intentional blinking.
- Control supported applications without touching the screen.

## 🛠️ Technology Stack

| Component | Technology |
|---|---|
| Language | Kotlin |
| UI Framework | Jetpack Compose |
| IDE | Android Studio / VS Code |
| Build System | Gradle |
| Camera | CameraX (planned) |
| Computer Vision | MediaPipe (planned) |
| Gesture Control | Android AccessibilityService (planned) |

## 📱 Target Platforms

- Android — Primary development platform.
- iOS — Future implementation using supported Apple accessibility capabilities.

## 🚀 Current Development Status

**Version:** 0.3.0

- [x] Initial Android project created.
- [x] Kotlin and Jetpack Compose configured.
- [x] Gradle build environment configured.
- [x] Initial debug APK generated.
- [x] Custom EyeScroll home screen.
- [x] CameraX dependencies integrated.
- [x] Camera permission handling implemented.
- [x] Front-camera preview implemented.
- [ ] Physical-device camera testing.
- [ ] Face and iris landmark detection.
- [ ] Gaze direction recognition.
- [ ] Blink detection.
- [ ] Calibration system.
- [ ] Android accessibility integration.
- [ ] Instagram and YouTube Shorts testing.

## 💻 Development Setup

### Prerequisites

- Windows 10/11
- Android Studio
- Visual Studio Code
- Git
- Android SDK
- Android device for physical testing

### Clone Repository

```bash
git clone https://github.com/ashutoshshankar74/eyescroll-android.git
cd eyescroll-android
```

### Build Application

On Windows:

```powershell
.\gradlew.bat assembleDebug
```

### APK Location

```text
app/build/outputs/apk/debug/app-debug.apk
```

## 🗂️ Project Structure

```text
eyescroll-android/
├── app/
├── gradle/
├── build.gradle.kts
├── settings.gradle.kts
├── gradlew
├── gradlew.bat
└── README.md
```

## 🔒 Privacy

The intended design is to process facial and eye-tracking data locally on the device. No camera footage should be uploaded to a remote server.

## 🛣️ Roadmap

1. Android application foundation.
2. Real-time camera integration.
3. Eye landmark detection.
4. Gaze estimation and calibration.
5. Blink recognition.
6. Accessibility-based gesture execution.
7. Real-world application testing.
8. iOS accessibility implementation.

## 👨‍💻 Author

Ashutosh Shankar

## 📄 License

License to be determined.
