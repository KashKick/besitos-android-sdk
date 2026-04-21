# Keep public API
-keep public class ai.besitos.sdk.offerwall.Offerwall { *; }
-keep public class ai.besitos.sdk.offerwall.config.OfferwallConfig { *; }

# Keep WebView and JavaScript interfaces
-keepclassmembers class * {
    @android.webkit.JavascriptInterface <methods>;
}

# General Android rules
-dontwarn android.webkit.**
-keepattributes *Annotation*
-keepattributes SourceFile,LineNumberTable
