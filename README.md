# Besitos Offerwall SDK for Android

[![Maven Central](https://img.shields.io/maven-central/v/io.github.kashkick/besitos-android-sdk.svg)](https://central.sonatype.com/artifact/io.github.kashkick/besitos-android-sdk)
[![License](https://img.shields.io/badge/license-MIT-blue.svg?style=flat-square)](LICENSE)

The Besitos Offerwall SDK for Android provides a lightweight, pure Kotlin implementation to integrate high-performance offerwalls into your native Android applications.

---

## 🚀 Features

- **⚡ Frictionless Setup**: Single-function call integration (`Offerwall.show`).
- **🧬 Fully Managed UI**: Abstracted Activity lifecycle, WebView handling, and cleanup.
- **🛡️ Secure URL Construction**: Internal parameter sanitization and secure domain handling.
- **🔄 Intelligent Navigation**: Automated back-button behavior handles WebView history and closure cleanly.
- **🎨 Premium UX**: Native loading states, error views, and automated Safe Area handling.
- **📈 Debugging Tools**: Optional logging toggle for rapid integration development.
- **📦 Standardized Distribution**: Official AAR distributed via **Maven Central**.

---

## 📦 Installation

This SDK is distributed via **Maven Central**. Most Android projects already have this repository configured.

### 1. Add for all projects (Optional)

In your **Root Project** folder, ensure `mavenCentral()` is in your `settings.gradle.kts`:

```kotlin
// settings.gradle.kts
dependencyResolutionManagement {
    repositories {
        google()
        mavenCentral() // <--- Required
    }
}
```

### 2. Add the dependency

In your **App Module** file (`app/build.gradle.kts`):

```kotlin
dependencies {
    implementation("io.github.kashkick:besitos-android-sdk:1.0.0")
}
```

---

## 🛠️ Usage

### 🚀 Standard Integration (Kotlin)

```kotlin
import ai.besitos.sdk.offerwall.Offerwall

// Launch the offerwall
Offerwall.show(
    context = this, 
    userId = "USER_123", 
    placementId = "CwI606dZ", // Your Partner ID
    onlyOffers = true
)
```

### ☕ Java Integration

The SDK is fully compatible with Java:

```java
import ai.besitos.sdk.offerwall.Offerwall;

// Launch the offerwall
Offerwall.INSTANCE.show(context, "USER_123", "CwI606dZ", null, null, null, null, java.util.Collections.emptyMap(), true);
```

### ⚙️ Logging (for development)

Enable logging to see the final URL construction and errors:

```kotlin
Offerwall.isLoggingEnabled = true
```

---

## ⚙️ Parameter Descriptions

| Parameter     | Type   | Required | Description                       |
| :------------ | :----- | :------: | :-------------------------------- |
| `userId`      | String |    ✅    | Unique ID for the current user    |
| `placementId` | String |    ✅    | Your unique Partner ID            |
| `subId`       | String |    ❌    | Optional tracking sub-identifier  |
| `deviceId`    | String |    ❌    | Device hardware ID (if available) |
| `idfa`        | String |    ❌    | Advertising ID for Android (GAID) |
| `gdfa`        | String |    ❌    | Google Play Advertising ID        |
| `params`      | Map    |    ❌    | Additional key-value tracking     |
| `onlyOffers`  | Bool   |    ❌    | Opens the offers-only route       |

---

## 🛡️ Requirements

- **Minimum SDK**: API Level 21 (Android 5.0)
- **Compile SDK**: API Level 35
- **Permission**: Internet access (auto-merged with your manifest)

---

## 🧪 3-Step Quick Start

1. **Import**: `import ai.besitos.sdk.offerwall.Offerwall`
2. **Call**: `Offerwall.show(this, "user_123", "CwI606dZ")`
3. **Run**: Launch your app and see the offerwall appear!

---
© 2026 Besitos


