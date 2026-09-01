# 🛡️ Women Safety App

An Android-based Women Safety Application designed to provide quick and accessible safety features during emergency situations.

The application provides tools such as SOS assistance, emergency contacts, location services, voice-based detection, fake calls, and emergency alerts to help users respond quickly in unsafe situations.

## ✨ Features

### 🚨 SOS Emergency Assistance
- Quick SOS functionality for emergency situations
- Sends emergency alerts to saved contacts
- Uses the device location to assist in emergency response

### 📍 Location Services
- Retrieves the user's current location
- Uses GPS/location services for emergency assistance
- Location can be used while sending emergency alerts

### 👥 Emergency Contacts
- Add and manage emergency contacts
- Maintain a list of trusted contacts
- Quickly access contacts during emergency situations

### 📞 Fake Call
- Provides a fake incoming call feature
- Can be used as a safety tool to help users exit uncomfortable situations

### 🔊 Emergency Siren
- Provides an emergency siren feature
- Can attract attention during potentially unsafe situations

### 🔐 User Authentication
- User registration and login
- Firebase Authentication is used for account management

### ☁️ Firebase Database
- Firebase Realtime Database is used for storing application data
- Supports cloud-based data management

## 🛠️ Technologies Used

### Android Development
- Java
- Android Studio
- Android SDK
- Gradle

### Firebase
- Firebase Authentication
- Firebase Realtime Database

### Google Services
- Google Play Services Location API

### Android Components
- Activities
- Services
- Utility classes
- Runtime permissions

## 📱 Application Permissions

The application uses Android permissions required for its safety-related features:

- Location access
- SMS
- Phone calls
- Microphone/audio access

These permissions are used to support emergency communication, location services, voice detection, and other safety features.

## 📂 Project Structure

```text
women-s_safety_app/
│
├── app/
│   └── src/
│       └── main/
│           ├── java/
│           │   └── com/example/womensafetyai/
│           │       ├── activities/
│           │       ├── ai/
│           │       ├── services/
│           │       ├── utils/
│           │       └── voice/
│           │
│           ├── res/
│           └── AndroidManifest.xml
│
├── gradle/
├── build.gradle.kts
├── gradle.properties
├── gradlew
├── gradlew.bat
├── settings.gradle.kts
└── README.md
