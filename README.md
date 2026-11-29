
# CareLink

![Version](https://img.shields.io/badge/Version-1.0.0-blue)
![Platform](https://img.shields.io/badge/Platform-Android-green)
![Language](https://img.shields.io/badge/Language-Kotlin-purple)
![Status](https://img.shields.io/badge/Status-Capstone%20Pre--release-orange)

[![Download CareLink APK](https://img.shields.io/badge/Download-CareLink%20APK-brightgreen?style=for-the-badge&logo=android)](https://github.com/H3yitsRJ/CareLink/releases/download/v1.0.0/app-release.apk)

## About CareLink

CareLink is an Android healthcare coordination application designed to help individuals and caregivers organize important health-related information in one convenient location. The goal of CareLink is to make managing medications, appointments, care tasks, and health concerns easier and more accessible.

Managing healthcare information can become difficult when information is spread across calendars, notes, medication bottles, and other applications. CareLink provides a centralized application where users can keep track of this information and quickly view what needs their attention.

CareLink is designed with simplicity and accessibility in mind. The interface uses clear navigation, readable text, and easy-to-understand screens so that users of different ages and technical experience levels can use the application.

CareLink was developed as part of the 2026 Computer Science Capstone Project at Full Sail University.

## Download CareLink

The initial CareLink release is now available for download through GitHub Releases.

| Release Information | Details |
|---|---|
| Version | 1.0.0 |
| Version Code | 1 |
| Release Date | November 29, 2026 |
| Platform | Android |
| APK Size | 3.34 MB |
| Release Type | Educational Capstone Pre-release |
| Digital Signature | Verified |

[Download CareLink v1.0.0 APK](https://github.com/H3yitsRJ/CareLink/releases/download/v1.0.0/app-release.apk)

[View Release Notes](https://github.com/H3yitsRJ/CareLink/releases/tag/v1.0.0)

## Features

### User Accounts

- User registration and login with Firebase Authentication
- User profile creation and management
- Personalized dashboard with live user information
- Secure account logout

### Medication Management

- Add, edit, view, and delete medications
- Track medication names, dosages, and schedules
- Schedule medication reminders and notifications
- Record medication dose history
- Track medication refills and remaining quantities

### Appointment Management

- Add, edit, and view healthcare appointments
- View appointment details
- Track upcoming appointments

### Care Tasks and Health Concerns

- Create and manage care tasks
- Assign low, medium, or high task priorities
- Record and manage health concerns
- View important healthcare information

### Caregiver Access

- Connect caregivers with care recipients
- Manage caregiver access permissions
- Allow authorized caregivers to view patient information
- Support access to medications and health concerns

### Care History

- View recorded healthcare activities
- Track medication dose history
- View caregiver access activity
- Filter care history by activity type

### User Interface

- Navigation between major application screens
- Consistent CareLink colors and styling
- Readable text and accessible screen layouts
- User-friendly interface for patients and caregivers

## Technologies

CareLink was developed using the following technologies:

- **Android Studio** - Primary development environment
- **Kotlin** - Android programming language
- **Jetpack Compose** - Application user interface
- **Firebase** - Backend application services
- **Firebase Authentication** - User account authentication
- **Cloud Firestore** - Cloud-based application data storage
- **Git** - Version control
- **GitHub** - Source code management and team collaboration
- **GitHub Actions** - Continuous integration and automated build checks
- **Figma** - Wireframes and user interface design
- **Gradle** - Build automation and dependency management
- **R8** - Release code shrinking, optimization, and obfuscation
- **Android Keystore** - Secure cryptographic key storage
- **AES-256-GCM** - Encryption for supported locally stored data

## Installation

CareLink is available as a signed Android APK through GitHub Releases. Android Studio is not required to install the released application.

### Install on an Android Device

1. Open the CareLink GitHub release page on a compatible Android device.
2. Download the `app-release.apk` file.
3. Open the downloaded APK.
4. If prompted, allow installation from the application used to download the APK.
5. Select **Install**.
6. Open CareLink after installation is complete.
7. Create an account or sign in using an existing account.
8. Grant notification permissions if you want to receive medication reminders.

CareLink is not currently available through the Google Play Store.

### Installation Notes

- CareLink requires a compatible Android device.
- An internet connection is required for Firebase-backed services.
- Notification permissions are required for supported reminder notifications.
- Previously installed debug builds may need to be removed before installing the signed release APK because the signing certificates differ.
- Uninstalling an existing application removes its locally stored application data.
- Download the APK only from the official CareLink GitHub repository.

## Development Setup

Developers working on CareLink should have the following installed:

- Android Studio
- Android SDK
- Git
- A GitHub account

### Clone the Repository

Clone the CareLink repository using the following command:

    git clone https://github.com/H3yitsRJ/CareLink.git

After cloning the repository, open the CareLink project folder in Android Studio.

### Build the Project

1. Allow Android Studio to complete Gradle synchronization.
2. Install any requested Android SDK components.
3. Allow the required project dependencies to download.
4. Configure the Firebase connection if required.
5. Start an Android emulator or connect an Android device.
6. Select the device from Android Studio.
7. Click **Run** to compile and launch CareLink.

Developers should pull the latest version of the project from GitHub before beginning new work. Completed changes should be pushed back to the repository according to the team's Git workflow.

### Build a Release APK

On Windows, run the following command from the project directory:

    .\gradlew assembleRelease

On macOS or Linux:

    ./gradlew assembleRelease

To generate a signed APK, use Android Studio's **Generate Signed App Bundle or APK** option and select the release build variant.

Official release signing credentials must be stored securely and must never be committed to the GitHub repository.

## Testing and Quality Assurance

CareLink underwent development testing, usability evaluation, release build validation, and manual functionality testing.

### Release Validation

- [x] Successful Android release build
- [x] R8 release optimization enabled
- [x] Signed release APK generated
- [x] APK digital signature verified
- [x] Release APK installed on Android emulator
- [x] Application launch verified
- [x] Firebase login and connectivity tested
- [x] Manual application functionality testing completed
- [x] GitHub Actions CI checks passed
- [x] GitHub release published
- [x] Public APK download verified

### Usability Testing

Usability testing was conducted to evaluate application navigation, feature accessibility, and the overall user experience.

Feedback gathered during testing helped identify opportunities to improve application functionality, interface consistency, and usability.

## Security and Privacy

CareLink incorporates security features intended to help protect application data and control access to healthcare information.

These features include:

- Firebase Authentication
- Firestore security rules
- Caregiver authorization and permission controls
- Android Keystore-backed encryption
- AES-256-GCM encryption for supported local data
- Digitally signed release APK
- R8 release code obfuscation

CareLink is an educational application and has not undergone an independent healthcare security or regulatory compliance audit.

Users should avoid entering sensitive personal or medical information when evaluating the application.

## Project Status

**Current Status: Version 1.0.0 - Capstone Pre-release**

CareLink has progressed from initial planning and interface design to a functional Android application with Firebase integration.

The initial signed APK has been generated, verified, tested, and published through GitHub Releases.

### Completed Development

- Created application wireframes and interface designs in Figma
- Established the Android Studio project and GitHub repository
- Integrated Firebase Authentication and Cloud Firestore
- Implemented user registration, login, and profile management
- Connected the dashboard to live user information
- Implemented medication management and reminders
- Added medication refill tracking
- Implemented appointment and care task management
- Added health concern tracking
- Implemented caregiver access and permission controls
- Added Care History records and filtering
- Improved application colors and interface consistency
- Implemented local data encryption features
- Configured GitHub Actions continuous integration
- Conducted usability and functionality testing
- Generated and verified the signed release APK
- Published CareLink v1.0.0 through GitHub Releases

## Known Issues and Limitations

Although the initial CareLink release is available for installation and evaluation, additional testing and improvements would be required before production deployment.

### Current Limitations

- Additional testing across different Android devices and versions is recommended.
- Caregiver permissions would benefit from further independent security testing.
- Medication reminder reliability should be evaluated across different device configurations.
- Additional accessibility and performance testing is recommended.
- Some workflows may benefit from improved error handling.
- The application is not currently available through the Google Play Store.
- Healthcare regulatory compliance has not been independently verified.

### Resolved Issues

- Resolved Firebase Firestore permission errors affecting caregiver access to patient information.
- Fixed medication saving and deletion issues.
- Corrected medication reminder scheduling problems.
- Improved caregiver selection and patient data access.
- Resolved issues with Care History data retrieval.
- Fixed several application build and navigation errors.
- Improved release build configuration and application distribution.

## Roadmap

### Completed Milestones

- [x] Create application wireframes in Figma
- [x] Set up Android Studio and GitHub repository
- [x] Integrate Firebase Authentication
- [x] Connect application data to Cloud Firestore
- [x] Implement user registration and login
- [x] Create user profiles and dashboard
- [x] Implement medication management
- [x] Add medication reminders and dose tracking
- [x] Implement medication refill tracking
- [x] Implement appointment management
- [x] Implement care task management
- [x] Add health concern tracking
- [x] Implement caregiver access permissions
- [x] Add Care History records and filtering
- [x] Configure continuous integration
- [x] Conduct usability testing
- [x] Complete manual release functionality testing
- [x] Generate signed release APK
- [x] Verify APK digital signature
- [x] Publish initial GitHub release
- [x] Verify public APK download

### Future Development Opportunities

- [ ] Expand automated test coverage
- [ ] Conduct additional security testing
- [ ] Test medication reminders across more Android devices
- [ ] Expand accessibility features
- [ ] Improve application performance
- [ ] Enhance error handling and user feedback
- [ ] Explore additional healthcare coordination features
- [ ] Evaluate requirements for production deployment
- [ ] Explore Google Play Store distribution

## Contributors

CareLink was developed as a collaborative Computer Science Capstone Project.

**Project Team:**

- Timothy Jackson
- Katie Lavely
- Robert Tobiasz
- RJ Vogel

**University:** Full Sail University

**Project Year:** 2026

## License

CareLink was developed as an educational capstone project.

The project is not currently distributed under an open-source license. Public access to the repository and APK does not grant permission to redistribute, modify, or commercially use the application beyond applicable legal permissions.

A license may be selected if CareLink is developed beyond the capstone project.

## Support

CareLink is an educational capstone project and does not currently have a dedicated public support system.

Issues may be reported through the project's GitHub Issues page, if enabled.

[CareLink GitHub Repository](https://github.com/H3yitsRJ/CareLink)

## Medical Disclaimer

CareLink is intended for educational and healthcare organization purposes only.

The application is not a medical device and is not intended to diagnose, treat, cure, or prevent medical conditions. It should not replace professional medical advice, prescribed treatment, or emergency medical services.

Users should not rely exclusively on CareLink for critical medication reminders or healthcare decisions.

---

**CareLink | 2026 Computer Science Capstone Project | Full Sail University**
