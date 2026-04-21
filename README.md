# Besitos Offerwall SDK for Android

[![Maven Central](https://img.shields.io/maven-central/v/io.github.kashkick/besitos-android-sdk.svg)](https://central.sonatype.com/artifact/io.github.kashkick/besitos-android-sdk)
[![License](https://img.shields.io/badge/license-MIT-blue.svg?style=flat-square)](LICENSE)

Native Android SDK for launching the Besitos offerwall inside a managed `WebView`.

## Features

- Kotlin-first API with Java interop
- Managed `Activity` and `WebView` lifecycle
- Safe URL construction with parameter encoding
- Optional offer-only route via `onlyOffers`
- Built-in loading and error states
- Optional debug logging

## Requirements

- Android API 21+
- `compileSdk` 35
- Java 17 / Kotlin JVM target 17
- Internet permission

The SDK manifest already declares:

```xml
<uses-permission android:name="android.permission.INTERNET" />
```

## Installation

Ensure `mavenCentral()` is available in your project repositories:

```kotlin
dependencyResolutionManagement {
    repositories {
        google()
        mavenCentral()
    }
}
```

Add the dependency:

```kotlin
dependencies {
    implementation("io.github.kashkick:besitos-android-sdk:1.0.0")
}
```

## Quick Start

### Kotlin

Use the convenience overload when your placement identifier is also the partner path used by the SDK:

```kotlin
import ai.besitos.sdk.offerwall.Offerwall

Offerwall.show(
    context = this,
    userId = "user_123",
    placementId = "CwI606dZ"
)
```

Open the offers-only route:

```kotlin
Offerwall.show(
    context = this,
    userId = "user_123",
    placementId = "CwI606dZ",
    onlyOffers = true
)
```

### Java

```java
import ai.besitos.sdk.offerwall.Offerwall;
import java.util.Collections;

Offerwall.INSTANCE.show(
    this,
    "user_123",
    "CwI606dZ",
    null,
    null,
    null,
    null,
    Collections.emptyMap(),
    false
);
```

## Advanced Configuration

Use `OfferwallConfig` when you need the full set of options, including a separate `partnerId`, custom placement ID, extra parameters, or header/footer flags.

```kotlin
import ai.besitos.sdk.offerwall.Offerwall
import ai.besitos.sdk.offerwall.config.OfferwallConfig

val config = OfferwallConfig(
    partnerId = "partner_abc",
    userId = "user_123",
    placementId = "home_screen",
    extraParams = mapOf("campaign" to "spring_launch"),
    subId = "publisher_1",
    deviceId = "device_123",
    idfa = "idfa_value",
    gdfa = "gaid_value",
    info = "custom metadata",
    hideHeader = true,
    hideFooter = false,
    onlyOffers = false
)

Offerwall.show(this, config)
```

## Route Behavior

The SDK builds one of these URLs:

- Default route: `https://wall.besitos.ai/v2/{partnerId}?...`
- Offers-only route: `https://wall.besitos.ai/offers/{partnerId}?...`

`onlyOffers = true` switches to the offers-only route.

## API

### Convenience API

```kotlin
Offerwall.show(
    context: Context,
    userId: String,
    placementId: String,
    subId: String? = null,
    deviceId: String? = null,
    idfa: String? = null,
    gdfa: String? = null,
    params: Map<String, String> = emptyMap(),
    onlyOffers: Boolean = false
)
```

Notes:

- In the convenience API, `placementId` is used both as the URL partner path and as the `placement_id` query parameter.
- If those values need to differ, use `OfferwallConfig`.

### Full Configuration

| Field | Type | Required | Description |
| :---- | :--- | :------: | :---------- |
| `partnerId` | `String` | ✅ | Partner identifier used in the URL path |
| `userId` | `String` | ✅ | Unique user identifier |
| `placementId` | `String?` | ❌ | Optional placement identifier sent as `placement_id` |
| `extraParams` | `Map<String, String>` | ❌ | Additional query parameters |
| `subId` | `String?` | ❌ | Optional sub-publisher identifier |
| `deviceId` | `String?` | ❌ | Optional device identifier |
| `idfa` | `String?` | ❌ | Optional advertising identifier |
| `gdfa` | `String?` | ❌ | Optional Google advertising identifier |
| `info` | `String?` | ❌ | Optional custom metadata |
| `hideHeader` | `Boolean` | ❌ | Sends `hide_header=1` when `true` |
| `hideFooter` | `Boolean` | ❌ | Sends `hide_footer=1` when `true` |
| `onlyOffers` | `Boolean` | ❌ | Uses `/offers/{partnerId}` instead of `/v2/{partnerId}` |

## Validation Rules

The SDK validates:

- `partnerId` must be non-blank and contain only letters, numbers, `_`, or `-`
- `userId` must be non-blank and contain only letters, numbers, `_`, or `-`
- `subId`, `deviceId`, `idfa`, and `gdfa` use the same character restrictions when provided

Invalid input throws `IllegalArgumentException`.

## Logging

Enable SDK logging during integration:

```kotlin
Offerwall.isLoggingEnabled = true
```

## License

MIT. See [LICENSE](LICENSE).
