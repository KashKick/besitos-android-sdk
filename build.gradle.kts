plugins {
    id("com.android.library") version "8.5.1"
    id("org.jetbrains.kotlin.android") version "1.9.24"
    id("com.vanniktech.maven.publish") version "0.29.0"
}

android {
    namespace = "ai.besitos.sdk.offerwall"
    compileSdk = 35

    defaultConfig {
        minSdk = 21
        testInstrumentationRunner = "androidx.test.runner.AndroidJUnitRunner"
        consumerProguardFiles("consumer-rules.pro")
    }

    buildTypes {
        release {
            isMinifyEnabled = false
            proguardFiles(
                getDefaultProguardFile("proguard-android-optimize.txt"),
                "proguard-rules.pro"
            )
        }
    }

    compileOptions {
        sourceCompatibility = JavaVersion.VERSION_17
        targetCompatibility = JavaVersion.VERSION_17
    }

    kotlinOptions {
        jvmTarget = "17"
    }
}

dependencies {
    implementation("androidx.core:core-ktx:1.13.1")
    implementation("androidx.appcompat:appcompat:1.7.0")
    implementation("androidx.webkit:webkit:1.11.0")
    implementation("androidx.constraintlayout:constraintlayout:2.1.4")
}

mavenPublishing {
    publishToMavenCentral(com.vanniktech.maven.publish.SonatypeHost.CENTRAL_PORTAL)

    signAllPublications()

    coordinates(
        groupId = "io.github.kashkick",
        artifactId = "besitos-android-sdk",
        version = "1.0.0"
    )

    pom {
        name.set("Besitos Android SDK")
        description.set("Offerwall SDK for Android")
        url.set("https://github.com/KashKick/besitos-android-sdk")

        licenses {
            license {
                name.set("MIT License")
                url.set("https://opensource.org/licenses/MIT")
            }
        }

        developers {
            developer {
                id.set("kashkick")
                name.set("KashKick")
            }
        }

        scm {
            connection.set("scm:git:github.com/KashKick/besitos-android-sdk.git")
            developerConnection.set("scm:git:ssh://git@github.com/KashKick/besitos-android-sdk.git")
            url.set("https://github.com/KashKick/besitos-android-sdk/tree/main")
        }
    }
}
