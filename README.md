# PersonalProfileManagerAPP

Developed by Dr. Zeeshan Bhatti

## Overview
`PersonalProfileManagerAPP` (package: `com.bsit.personalprofilemanagerapp`) is a three-activity Android Studio Java classroom example guiding users from a welcome screen (`MainActivity`) to a profile input form (`ProfileForm`) and a profile display screen (`DisplayProfile`).

## Learning Objectives
- Navigating across three activities using explicit `Intent`s.
- Collecting user input on a form activity (`ProfileForm`) and passing data to a display activity (`DisplayProfile`).

## Technologies Used
- **Language:** Java (Java 11)
- **UI & Layouts:** XML, `ConstraintLayout`, `Button`, `TextView`, `EditText`
- **AndroidX Libraries:** `appcompat` (1.7.1), `activity` (1.10.1), `constraintlayout` (2.2.1)
- **Design:** Material Components (`com.google.android.material:material` 1.12.0)
- **Build System:** Gradle 8.13 (Kotlin DSL) with Android Gradle Plugin 8.11.1
- **Testing Dependencies:** JUnit 4, AndroidX JUnit, Espresso

## Project Features
- **`MainActivity`:** Welcome screen (`"Welcome to Profile Manager"`) with `"Create Profile"` button navigating to `ProfileForm`.
- **`ProfileForm`:** Form screen collecting profile details and launching `DisplayProfile` via `Intent`.
- **`DisplayProfile`:** Displays the submitted profile and supports navigation via `Intent`.

## Project Structure
```text
PersonalProfileManagerAPP/
├── app/
│   ├── build.gradle.kts
│   └── src/main/
│       ├── AndroidManifest.xml
│       ├── java/com/bsit/personalprofilemanagerapp/
│       │   ├── MainActivity.java
│       │   ├── ProfileForm.java
│       │   └── DisplayProfile.java
│       └── res/layout/
│           ├── activity_main.xml
│           ├── activity_profile_form.xml
│           └── activity_display_profile.xml
├── gradle/
│   ├── libs.versions.toml
│   └── wrapper/
├── build.gradle.kts
├── settings.gradle.kts
├── gradle.properties
├── gradlew
└── gradlew.bat
```

## Requirements
- **Android Studio:** Compatible with AGP 8.11.1 (exact version Not specified in project files)
- **JDK:** Java 11
- **Gradle:** 8.13 (configured via Gradle Wrapper)
- **Android SDK:** `minSdk 24`, `compileSdk 36`, `targetSdk 36`

## How to Run
1. Clone or download this repository.
2. Open **Android Studio** and select **Open**.
3. Choose the `PersonalProfileManagerAPP` folder.
4. Wait for Gradle Sync to finish and run on an emulator or device (API 24+).

## Educational Purpose
This project is an educational example for teaching multi-activity workflows and form data passing in Android.

## Author
Dr. Zeeshan Bhatti

GitHub:
https://github.com/DrZeeshanBhatti
