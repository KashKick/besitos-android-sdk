package ai.besitos.sdk.offerwall

import ai.besitos.sdk.offerwall.config.OfferwallConfig
import ai.besitos.sdk.offerwall.validation.ValidationResult
import ai.besitos.sdk.offerwall.validation.ValidationUtil
import ai.besitos.sdk.offerwall.webview.OfferwallActivity
import android.content.Context
import android.util.Log

/**
 * Main entry point for the Besitos Offerwall SDK.
 */
object Offerwall {

    private const val TAG = "Offerwall"

    /**
     * Set to true to enable debug logging. Default is false.
     */
    var isLoggingEnabled: Boolean = false

    /**
     * Launches the Besitos Offerwall.
     *
     * @param context The Android Context (Activity or Application).
     * @param userId Unique identifier for the current user.
     * @param placementId Unique identifier for the offerwall placement.
     * @param params Optional additional parameters for tracking and analytics.
     * @param onlyOffers Whether to open the offers-only route instead of the default route.
     */
    @JvmOverloads
    fun show(
        context: Context,
        userId: String,
        placementId: String,
        subId: String? = null,
        deviceId: String? = null,
        idfa: String? = null,
        gdfa: String? = null,
        params: Map<String, String> = emptyMap(),
        onlyOffers: Boolean = false
    ) {
        val config = OfferwallConfig(
            partnerId = placementId,
            userId = userId,
            placementId = placementId,
            subId = subId,
            deviceId = deviceId,
            idfa = idfa,
            gdfa = gdfa,
            extraParams = params,
            onlyOffers = onlyOffers
        )
        show(context, config)
    }

    /**
     * Launches the Besitos Offerwall with a custom configuration object.
     *
     * @param context The Android Context.
     * @param config The [OfferwallConfig] object.
     */
    fun show(context: Context, config: OfferwallConfig) {
        if (isLoggingEnabled) {
            Log.d(TAG, "Launching Offerwall with config: $config")
        }
        when (val result = ValidationUtil.validate(config)) {
            is ValidationResult.Valid -> {
                OfferwallActivity.launch(context, config)
            }
            is ValidationResult.Invalid -> {
                if (isLoggingEnabled) {
                    Log.e(TAG, "Invalid config: ${result.reason}")
                }
                throw IllegalArgumentException("Offerwall: ${result.reason}")
            }
        }
    }
}
