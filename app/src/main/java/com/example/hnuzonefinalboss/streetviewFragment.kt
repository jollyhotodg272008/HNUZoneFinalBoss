package com.example.hnuzonefinalboss

import android.annotation.SuppressLint
import android.content.pm.ApplicationInfo
import android.os.Bundle
import android.util.Log
import android.view.LayoutInflater
import android.view.View
import android.view.ViewGroup
import android.webkit.WebChromeClient
import android.webkit.WebSettings
import android.webkit.WebView
import android.webkit.WebViewClient
import android.widget.Button
import android.widget.Toast
import androidx.fragment.app.Fragment

private const val ARG_PARAM1 = "param1"
private const val ARG_PARAM2 = "param2"

class streetviewFragment : Fragment() {

    private lateinit var webView: WebView
    private val streetViewUrl = "file:///android_asset/index.html"

    private lateinit var buttonBack: Button
    private lateinit var buttonForward: Button
    private lateinit var buttonReload: Button

    private var param1: String? = null
    private var param2: String? = null

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        arguments?.let {
            param1 = it.getString(ARG_PARAM1)
            param2 = it.getString(ARG_PARAM2)
        }
        if (requireActivity().applicationInfo.flags and ApplicationInfo.FLAG_DEBUGGABLE != 0) {
            WebView.setWebContentsDebuggingEnabled(true)
        }
    }
    override fun onCreateView(
        inflater: LayoutInflater, container: ViewGroup?,
        savedInstanceState: Bundle?
    ): View? {
        // Inflate the layout for this fragment
        val view = inflater.inflate(R.layout.fragment_street_view, container, false)

        webView = view.findViewById(R.id.webView)
        buttonBack = view.findViewById(R.id.button_back_webview)
        buttonForward = view.findViewById(R.id.button_forward_webview)
        buttonReload = view.findViewById(R.id.button_reload_webview)

        setupWebView()
        setupButtons()

        webView.loadUrl(streetViewUrl)
        return view
    }

    @SuppressLint("SetJavaScriptEnabled")
    private fun setupWebView() {
        val webSettings: WebSettings = webView.settings
        webSettings.javaScriptEnabled = true
        webSettings.domStorageEnabled = true
        webSettings.allowFileAccess = true
        webSettings.allowContentAccess = true
        webSettings.cacheMode = WebSettings.LOAD_DEFAULT
        webSettings.setSupportZoom(true)
        webSettings.builtInZoomControls = true
        webSettings.displayZoomControls = false
        webSettings.useWideViewPort = true
        webSettings.loadWithOverviewMode = true

        webView.webViewClient = object : WebViewClient() {
            override fun onReceivedError(
                view: WebView?,
                errorCode: Int,
                description: String?,
                failingUrl: String?
            ) {
                super.onReceivedError(view, errorCode, description, failingUrl)
                Log.e("WebViewError", "Error ($errorCode): $description, URL: $failingUrl")
                Toast.makeText(activity, "WebView Error: $description", Toast.LENGTH_LONG).show()
            }

            override fun onPageFinished(view: WebView?, url: String?) {
                super.onPageFinished(view, url)
                updateNavigationButtons()
            }
        }
        webView.webChromeClient = WebChromeClient()
    }

    private fun setupButtons() {
        buttonBack.setOnClickListener {
            if (webView.canGoBack()) {
                webView.goBack()
            }
        }

        buttonForward.setOnClickListener {
            if (webView.canGoForward()) {
                webView.goForward()
            }
        }

        buttonReload.setOnClickListener {
            webView.reload()
        }
        // ... other button setups if needed
    }

    private fun updateNavigationButtons() {
        buttonBack.isEnabled = webView.canGoBack()
        buttonForward.isEnabled = webView.canGoForward()
    }

    override fun onPause() {
        super.onPause()
        webView.onPause() // Good practice
    }

    override fun onResume() {
        super.onResume()
        webView.onResume() // Good practice
    }

    override fun onDestroyView() {
        // Important to avoid memory leaks
        // Check if webView has been initialized before calling destroy
        if (::webView.isInitialized) {
            webView.destroy()
        }
        super.onDestroyView()
    }

    // Companion object from your original streetviewFragment
    companion object {
        /**
         * Use this factory method to create a new instance of
         * this fragment using the provided parameters.
         *
         * @param param1 Parameter 1 (could be a URL, for example).
         * @param param2 Parameter 2.
         * @return A new instance of fragment streetviewFragment.
         */
        @JvmStatic
        fun newInstance(param1: String, param2: String): streetviewFragment { // Return type matches class name
            return streetviewFragment().apply {
                arguments = Bundle().apply {
                    putString(ARG_PARAM1, param1)
                    putString(ARG_PARAM2, param2)
                }
            }
        }

        // You might want a simpler newInstance if you don't need two parameters
        // or if one is specifically the URL:
        @JvmStatic
        fun newInstanceWithUrl(url: String): streetviewFragment {
            return streetviewFragment().apply {
                arguments = Bundle().apply {
                    putString(ARG_PARAM1, url) // Assuming param1 is used for URL
                }
            }
        }
    }
}