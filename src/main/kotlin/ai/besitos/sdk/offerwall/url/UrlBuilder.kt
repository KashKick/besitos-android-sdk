package ai.besitos.sdk.offerwall.url

import ai.besitos.sdk.offerwall.SdkConfig
import ai.besitos.sdk.offerwall.config.OfferwallConfig
import java.net.URLEncoder

internal object UrlBuilder {

    fun build(config: OfferwallConfig): String {
        val params = mutableListOf<Pair<String, String>>()
        params.add("userid" to config.userId)
        
        config.placementId?.let { params.add("placement_id" to it) }
        
        // Add extra parameters
        config.extraParams.forEach { (k, v) ->
            params.add(k to v)
        }

        // Legacy/Direct parameters
        config.subId?.takeIf { it.isNotBlank() }?.let { params.add("subid" to it) }
        config.deviceId?.takeIf { it.isNotBlank() }?.let { params.add("device_id" to it) }
        config.idfa?.takeIf { it.isNotBlank() }?.let { params.add("idfa" to it) }
        config.gdfa?.takeIf { it.isNotBlank() }?.let { params.add("gdfa" to it) }
        config.info?.takeIf { it.isNotBlank() }?.let { params.add("info" to it) }
        
        if (config.hideHeader) params.add("hide_header" to "1")
        if (config.hideFooter) params.add("hide_footer" to "1")

        val query = params.joinToString("&") { (k, v) ->
            "${encode(k)}=${encode(v)}"
        }

        val partnerPath = encode(config.partnerId)
        val urlPath = if (config.onlyOffers) "/offers" else "/v2"
        return "${SdkConfig.BASE_URL}$urlPath/$partnerPath?$query"
    }

    private fun encode(value: String): String =
        URLEncoder.encode(value, "UTF-8").replace("+", "%20")
}
