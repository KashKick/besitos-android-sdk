package ai.besitos.sdk.offerwall.webview

import ai.besitos.sdk.offerwall.Offerwall
import ai.besitos.sdk.offerwall.config.OfferwallConfig
import ai.besitos.sdk.offerwall.url.UrlBuilder
import android.annotation.SuppressLint
import android.content.Context
import android.content.Intent
import android.graphics.Color
import android.os.Build
import android.os.Bundle
import android.util.Log
import android.view.View
import android.webkit.WebChromeClient
import android.webkit.WebResourceError
import android.webkit.WebResourceRequest
import android.webkit.WebSettings
import android.webkit.WebView
import android.webkit.WebViewClient
import android.widget.FrameLayout
import android.widget.ImageButton
import android.widget.ProgressBar
import android.widget.TextView
import androidx.appcompat.app.AppCompatActivity
import androidx.core.view.ViewCompat
import androidx.core.view.WindowCompat
import androidx.core.view.WindowInsetsCompat

class OfferwallActivity : AppCompatActivity() {

    private lateinit var webView: OfferwallWebView
    private lateinit var progressBar: ProgressBar
    private lateinit var errorView: FrameLayout
    private lateinit var errorText: TextView
    private lateinit var retryButton: TextView

    private var offerwallUrl: String = ""

    companion object {
        private const val EXTRA_CONFIG = "extra_config_url"

        fun launch(context: Context, config: OfferwallConfig) {
            val url = UrlBuilder.build(config)
            val intent = Intent(context, OfferwallActivity::class.java).apply {
                putExtra(EXTRA_CONFIG, url)
                // AC1: Flags to avoid partner configuration issues
                addFlags(Intent.FLAG_ACTIVITY_NEW_TASK)
            }
            context.startActivity(intent)
        }
    }

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)

        WindowCompat.setDecorFitsSystemWindows(window, false)

        offerwallUrl = intent.getStringExtra(EXTRA_CONFIG) ?: run {
            finish()
            return
        }

        buildUi()
        setupWebView()
        loadUrl()
    }

    private fun buildUi() {
        val root = FrameLayout(this).apply {
            setBackgroundColor(Color.WHITE)
            layoutParams = FrameLayout.LayoutParams(
                FrameLayout.LayoutParams.MATCH_PARENT,
                FrameLayout.LayoutParams.MATCH_PARENT
            )
        }

        webView = OfferwallWebView(this).apply {
            layoutParams = FrameLayout.LayoutParams(
                FrameLayout.LayoutParams.MATCH_PARENT,
                FrameLayout.LayoutParams.MATCH_PARENT
            )
        }
        // ... (rest of buildUi is mostly the same, keep it)

        progressBar = ProgressBar(this, null, android.R.attr.progressBarStyleLarge).apply {
            isIndeterminate = true
            layoutParams = FrameLayout.LayoutParams(
                FrameLayout.LayoutParams.WRAP_CONTENT,
                FrameLayout.LayoutParams.WRAP_CONTENT
            ).also { it.gravity = android.view.Gravity.CENTER }
        }

        errorView = FrameLayout(this).apply {
            visibility = View.GONE
            layoutParams = FrameLayout.LayoutParams(
                FrameLayout.LayoutParams.MATCH_PARENT,
                FrameLayout.LayoutParams.MATCH_PARENT
            )
            setBackgroundColor(Color.WHITE)
        }

        errorText = TextView(this).apply {
            text = "Failed to load offerwall. Please try again."
            textSize = 16f
            setTextColor(Color.parseColor("#1A1A1A"))
            gravity = android.view.Gravity.CENTER
            layoutParams = FrameLayout.LayoutParams(
                FrameLayout.LayoutParams.WRAP_CONTENT,
                FrameLayout.LayoutParams.WRAP_CONTENT
            ).also {
                it.gravity = android.view.Gravity.CENTER
                it.bottomMargin = 120
            }
        }

        retryButton = TextView(this).apply {
            text = "TRY AGAIN"
            textSize = 14f
            setTextColor(Color.WHITE)
            setBackgroundColor(Color.parseColor("#EF0000"))
            setPadding(48, 24, 48, 24)
            layoutParams = FrameLayout.LayoutParams(
                FrameLayout.LayoutParams.WRAP_CONTENT,
                FrameLayout.LayoutParams.WRAP_CONTENT
            ).also { it.gravity = android.view.Gravity.CENTER }
            setOnClickListener { retryLoad() }
        }

        errorView.addView(errorText)
        errorView.addView(retryButton)
        root.addView(webView)
        root.addView(progressBar)
        root.addView(errorView)
        setContentView(root)

        ViewCompat.setOnApplyWindowInsetsListener(root) { view, insets ->
            val systemBars = insets.getInsets(WindowInsetsCompat.Type.systemBars())
            view.setPadding(
                systemBars.left,
                systemBars.top,
                systemBars.right,
                systemBars.bottom
            )
            insets
        }
    }

    private fun setupWebView() {
        webView.webChromeClient = WebChromeClient()
        webView.webViewClient = object : WebViewClient() {

            override fun onPageStarted(view: WebView?, url: String?, favicon: android.graphics.Bitmap?) {
                super.onPageStarted(view, url, favicon)
                progressBar.visibility = View.VISIBLE
                errorView.visibility = View.GONE
                if (Offerwall.isLoggingEnabled) {
                    Log.d("OfferwallActivity", "Loading: $url")
                }
            }

            override fun onPageFinished(view: WebView?, url: String?) {
                super.onPageFinished(view, url)
                progressBar.visibility = View.GONE
            }

            override fun onReceivedError(
                view: WebView?,
                request: WebResourceRequest?,
                error: WebResourceError?
            ) {
                super.onReceivedError(view, request, error)
                if (request?.isForMainFrame == true) {
                    progressBar.visibility = View.GONE
                    errorView.visibility = View.VISIBLE
                    if (Offerwall.isLoggingEnabled) {
                        Log.e("OfferwallActivity", "Error loading main frame: $error")
                    }
                }
            }

            override fun shouldOverrideUrlLoading(view: WebView?, request: WebResourceRequest?): Boolean {
                // Allow redirects to handle offer transitions
                return false
            }
        }
    }

    private fun loadUrl() {
        progressBar.visibility = View.VISIBLE
        errorView.visibility = View.GONE
        webView.loadUrl(offerwallUrl)
    }

    private fun retryLoad() {
        loadUrl()
    }

    override fun onBackPressed() {
        if (webView.canGoBack()) {
            webView.goBack()
        } else {
            super.onBackPressed()
        }
    }

    override fun onDestroy() {
        webView.destroy()
        super.onDestroy()
    }
}
