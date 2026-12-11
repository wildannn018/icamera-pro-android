# iCamera Pro for Android

An Android camera-app starter project built with Kotlin and Jetpack Compose.

## Requirements

- Android Studio with Android SDK 36
- JDK 17

Open this directory in Android Studio and sync the Gradle project, or run
`gradle :app:assembleDebug` with Gradle installed.

## Project layout

- `app/src/main/java/com/example/iphonecamera/model`: camera and media models
- `app/src/main/java/com/example/iphonecamera/data`: media repository
- `app/src/main/java/com/example/iphonecamera/viewmodel`: screen state
- `app/src/main/java/com/example/iphonecamera/ui`: camera, editor, gallery, and settings screens

The screens are starter UI scaffolds; camera capture and photo editing are not
implemented yet.