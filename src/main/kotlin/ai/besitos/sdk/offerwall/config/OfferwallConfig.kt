package ai.besitos.sdk.offerwall.config

/**
 * Configuration object for the Besitos Offerwall.
 *
 * @property partnerId Your unique partner identifier provided by Besitos.
 * @property userId Unique identifier for the current user in your system.
 * @property placementId Optional identifier for the specific location in your app.
 * @property extraParams Map of additional custom tracking parameters.
 * @property subId Optional sub-publisher identifier.
 * @property deviceId Optional hardware device identifier.
 * @property idfa Optional Apple Advertising ID (IDFA).
 * @property gdfa Optional Google Advertising ID (GAID).
 * @property info Optional additional custom metadata in string format.
 * @property hideHeader Whether to hide the top navigation header in the offerwall.
 * @property hideFooter Whether to hide the bottom navigation footer in the offerwall.
 * @property onlyOffers Whether to open the offers-only route instead of the default route.
 */
data class OfferwallConfig(
    val partnerId: String,
    val userId: String,
    val placementId: String? = null,
    val extraParams: Map<String, String> = emptyMap(),
    val subId: String? = null,
    val deviceId: String? = null,
    val idfa: String? = null,
    val gdfa: String? = null,
    val info: String? = null,
    val hideHeader: Boolean = false,
    val hideFooter: Boolean = false,
    val onlyOffers: Boolean = false,
)
