
package com.nightmare.store

import android.app.Activity
import android.os.Bundle
import android.graphics.Color
import android.view.Gravity
import android.view.View
import android.webkit.WebView
import android.webkit.WebViewClient
import android.widget.*

class MainActivity : Activity() {

    private val bg = Color.rgb(12, 12, 16)
    private val red = Color.rgb(190, 25, 40)

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        showHome()
    }

    private fun makeText(value: String, size: Float): TextView {
        return TextView(this).apply {
            text = value
            textSize = size
            setTextColor(Color.WHITE)
            gravity = Gravity.CENTER
            setPadding(16, 16, 16, 16)
        }
    }

    private fun makeButton(value: String, action: () -> Unit): Button {
        return Button(this).apply {
            text = value
            setTextColor(Color.WHITE)
            setBackgroundColor(red)
            setOnClickListener { action() }
        }
    }

    private fun showHome() {
        val layout = LinearLayout(this).apply {
            orientation = LinearLayout.VERTICAL
            gravity = Gravity.CENTER
            setPadding(24, 24, 24, 24)
            setBackgroundColor(bg)
        }

        layout.addView(makeText("NIGHTMARE STORE", 30f))
        layout.addView(makeText("دنیای تاریک Nightmare منتظر توست...", 16f))

        layout.addView(makeButton("▶ اجرای نسخه وب بازی") {
            openGame()
        })

        layout.addView(makeButton("🛒 فروشگاه") {
            showStore()
        })

        layout.addView(makeButton("🎒 Inventory") {
            showInventory()
        })

        setContentView(layout)
    }

    private fun showStore() {
        val layout = LinearLayout(this).apply {
            orientation = LinearLayout.VERTICAL
            setPadding(20, 20, 20, 20)
            setBackgroundColor(bg)
        }

        layout.addView(makeText("فروشگاه Nightmare", 26f))
        layout.addView(makeText("به‌زودی آیتم‌های بازی در این بخش قرار می‌گیرند.", 16f))
        layout.addView(makeButton("بازگشت") { showHome() })

        setContentView(layout)
    }

    private fun showInventory() {
        val layout = LinearLayout(this).apply {
            orientation = LinearLayout.VERTICAL
            gravity = Gravity.CENTER
            setPadding(20, 20, 20, 20)
            setBackgroundColor(bg)
        }

        layout.addView(makeText("INVENTORY", 28f))
        layout.addView(makeText("هنوز آیتمی دریافت نکرده‌ای.", 16f))
        layout.addView(makeButton("بازگشت") { showHome() })

        setContentView(layout)
    }

    private fun openGame() {
        val webView = WebView(this)

        webView.settings.javaScriptEnabled = true
        webView.settings.domStorageEnabled = true
        webView.webViewClient = WebViewClient()

        webView.loadUrl("https://requiem-horror-br76.zai-ai.site/")

        setContentView(webView)
    }

    override fun onBackPressed() {
        val current = window.decorView.findViewById<View>(android.R.id.content)
        val webView = findWebView(current)

        if (webView != null && webView.canGoBack()) {
            webView.goBack()
        } else {
            showHome()
        }
    }

    private fun findWebView(view: View): WebView? {
        if (view is WebView) return view
        if (view is LinearLayout) {
            for (i in 0 until view.childCount) {
                val result = findWebView(view.getChildAt(i))
                if (result != null) return result
            }
        }
        return null
    }
}
