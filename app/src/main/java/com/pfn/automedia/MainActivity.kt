package com.pfn.automedia

import android.app.Activity
import android.app.AlertDialog
import android.content.Intent
import android.content.pm.PackageManager
import android.graphics.Color
import android.graphics.Typeface
import android.graphics.drawable.GradientDrawable
import android.net.Uri
import android.os.Bundle
import android.os.Build
import android.content.ClipData
import android.content.ClipboardManager
import android.text.InputType
import android.view.Gravity
import android.view.View
import android.view.ViewGroup
import android.view.inputmethod.EditorInfo
import android.view.inputmethod.InputMethodManager
import android.webkit.WebChromeClient
import android.webkit.WebResourceRequest
import android.webkit.WebSettings
import android.webkit.WebView
import android.webkit.WebViewClient
import android.widget.Button
import android.widget.EditText
import android.widget.FrameLayout
import android.widget.LinearLayout
import android.widget.ScrollView
import android.widget.TextView
import android.widget.Toast
import java.util.concurrent.Executors

class MainActivity : Activity() {
    private val bg = Color.rgb(16,20,29)
    private val panel = Color.rgb(32,40,55)
    private val red = Color.rgb(197,35,49)
    private val muted = Color.rgb(184,194,210)
    private lateinit var root: FrameLayout
    private lateinit var content: LinearLayout
    private lateinit var results: LinearLayout
    private lateinit var status: TextView
    private lateinit var query: EditText
    private val wideLayout get() = ScreenLayout.useTwoColumns(resources.configuration.screenWidthDp, resources.configuration.screenHeightDp)
    private var key = "" // Test key is session-only; never bundled or logged.
    private var lastQuery = ""
    private var lastResults = emptyList<VideoResult>()
    private var generation = 0
    private var player: WebView? = null
    private var fullView: View? = null
    private var fullCallback: WebChromeClient.CustomViewCallback? = null
    private val worker = Executors.newSingleThreadExecutor()
    private val automotive by lazy { packageManager.hasSystemFeature(PackageManager.FEATURE_AUTOMOTIVE) }

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        root = FrameLayout(this).apply { setBackgroundColor(bg) }
        root.setOnApplyWindowInsetsListener { v, insets ->
            @Suppress("DEPRECATION")
            v.setPadding(insets.systemWindowInsetLeft, insets.systemWindowInsetTop,
                insets.systemWindowInsetRight, insets.systemWindowInsetBottom)
            insets
        }
        content = LinearLayout(this).apply { orientation = LinearLayout.VERTICAL }
        root.addView(content, FrameLayout.LayoutParams(-1,-1))
        setContentView(root)
        showHome()
    }
    private fun dp(n: Int) = (n * resources.displayMetrics.density + .5f).toInt()
    private fun label(s: String, size: Float = 16f, bold: Boolean = false, color: Int = Color.WHITE) = TextView(this).apply {
        text = s; textSize = size; setTextColor(color)
        if (bold) setTypeface(null, Typeface.BOLD)
    }
    private fun shape(color: Int) = GradientDrawable().apply { setColor(color); cornerRadius = dp(12).toFloat() }
    private fun button(s: String, primary: Boolean = false, action: () -> Unit) = Button(this).apply {
        text = s; isAllCaps = false; textSize = 16f; setTextColor(Color.WHITE)
        minHeight = dp(if (wideLayout) 64 else 52); background = shape(if (primary) red else panel)
        setPadding(dp(14),dp(8),dp(14),dp(8)); setOnClickListener { action() }
    }
    private fun row() = LinearLayout(this).apply { gravity = Gravity.CENTER_VERTICAL }
    private fun col() = LinearLayout(this).apply { orientation = LinearLayout.VERTICAL }
    private fun LinearLayout.addBlock(v: View, top: Int = 8) {
        addView(v, LinearLayout.LayoutParams(-1,-2).apply { topMargin = dp(top) })
    }
    private fun showHome() {
        generation++
        closePlayer()
        content.removeAllViews(); content.visibility = View.VISIBLE
        val page = col().apply { setPadding(dp(16),dp(12),dp(16),dp(12)) }
        content.addView(page, LinearLayout.LayoutParams(-1,-1))
        val header = row()
        header.addView(label("PFN AUTO MEDIA",22f,true), LinearLayout.LayoutParams(0,-2,1f))
        header.addView(button("Ekran testi") { diagnostics() })
        page.addBlock(header,0)
        page.addBlock(label("YouTube  •  W214 Superscreen prototipi  •  v0.0.3",14f,false,muted),4)
        val body = LinearLayout(this).apply { orientation = if (wideLayout) LinearLayout.HORIZONTAL else LinearLayout.VERTICAL }
        page.addView(body, LinearLayout.LayoutParams(-1,0,1f).apply { topMargin = dp(12) })
        val controls = col()
        val scroll = ScrollView(this).apply { isFillViewport = false }
        scroll.addView(controls)
        body.addView(scroll, if (wideLayout) LinearLayout.LayoutParams(0,-1, 0.40f) else LinearLayout.LayoutParams(-1,0,0.62f))
        controls.addBlock(label(if (automotive) "Araç Android ortamı • Yalnızca sistem izin verdiğinde" else "Android ortamı • MBUX / Android Auto bağlantısı doğrulanmadı",13f,false,muted),0)
        query = EditText(this).apply {
            hint = "Video ara veya bağlantı gir"
            setHintTextColor(muted); setTextColor(Color.WHITE); textSize = 16f
            setSingleLine(true); imeOptions = EditorInfo.IME_ACTION_SEARCH
            setPadding(dp(12),dp(10),dp(12),dp(10)); background = shape(panel)
            setText(lastQuery)
            setOnEditorActionListener { _, actionId, _ ->
                if (actionId == EditorInfo.IME_ACTION_SEARCH) { submit(); true } else false
            }
        }
        controls.addView(query, LinearLayout.LayoutParams(-1,dp(if (wideLayout) 64 else 54)).apply { topMargin = dp(12) })
        controls.addBlock(button("Aç / Ara",true) { submit() })
        controls.addBlock(button("▶ Örnek videoyu oynat",true) { openVideo("M7lc1UVf-VE","YouTube IFrame API örneği") })
        controls.addBlock(button("API anahtarı") { keyDialog() })
        status = label(if (key.isEmpty()) "Örnek video ve bağlantı için anahtar gerekmez. Kelimeyle arama için API anahtarı gir." else "YouTube Data API araması hazır.",14f,false,muted)
        controls.addBlock(status,12)
        val resultPanel = col().apply { setPadding(if (wideLayout) dp(16) else 0,dp(8),0,0) }
        body.addView(resultPanel, if (wideLayout) LinearLayout.LayoutParams(0,-1,0.60f) else LinearLayout.LayoutParams(-1,0,0.38f))
        resultPanel.addBlock(label("YouTube videoları",18f,true),0)
        val resultScroll = ScrollView(this).apply { isFillViewport = true }
        results = col()
        resultScroll.addView(results)
        resultPanel.addView(resultScroll,LinearLayout.LayoutParams(-1,0,1f))
        renderResults(lastResults)
    }
    private fun diagnostics() {
        val c = resources.configuration
        val web = WebView.getCurrentWebViewPackage()?.versionName ?: "Bilinmiyor"
        val report = listOf(
            "PFN Auto Media 0.0.3 • W214 prototip",
            "Android API: ${Build.VERSION.SDK_INT}",
            "Pencere: ${c.screenWidthDp} × ${c.screenHeightDp} dp",
            "Düzen: ${if (wideLayout) "İki sütun" else "Tek sütun"}",
            "Automotive özelliği: ${if (automotive) "Var" else "Yok"}",
            "WebView: $web",
            "Yolcu ekranı yetkisi: Doğrulanmadı (ekran boyutundan belirlenemez)",
            "Android Auto projeksiyonu: Bu sürümde yok"
        ).joinToString("\n")
        AlertDialog.Builder(this).setTitle("Ekran ve ortam testi").setMessage(report)
            .setPositiveButton("Kapat",null).setNeutralButton("Kopyala") { _, _ ->
                (getSystemService(CLIPBOARD_SERVICE) as ClipboardManager).setPrimaryClip(ClipData.newPlainText("PFN ekran testi",report))
            }.show()
    }
    private fun keyDialog() {
        val input = EditText(this).apply {
            hint = "YouTube Data API v3 anahtarı"; setSingleLine(true)
            inputType = InputType.TYPE_CLASS_TEXT or InputType.TYPE_TEXT_VARIATION_PASSWORD
            setText(key)
        }
        AlertDialog.Builder(this).setTitle("YouTube API anahtarı")
            .setMessage("Sadece kelimeyle arama için. Anahtar bu oturumda bellekte tutulur; APK'ya veya GitHub'a yazılmaz.")
            .setView(input).setPositiveButton("Kaydet") { _, _ ->
                generation++; key = input.text.toString().trim()
                status.text = if (key.isEmpty()) "Anahtar kaldırıldı." else "Anahtar girildi. Arama yapabilirsin."
            }.setNegativeButton("İptal",null).show()
    }
    private fun submit() {
        val s = query.text.toString().trim()
        if (s.isEmpty()) { status.text = "Bir arama kelimesi veya video bağlantısı gir."; return }
        lastQuery = s
        (getSystemService(INPUT_METHOD_SERVICE) as InputMethodManager).hideSoftInputFromWindow(query.windowToken,0)
        VideoId.parse(s)?.let { openVideo(it,"YouTube videosu"); return }
        if (s.startsWith("http://") || s.startsWith("https://")) { status.text = "Geçerli bir YouTube video bağlantısı gir."; return }
        if (key.isEmpty()) { keyDialog(); return }
        val token = ++generation
        val sessionKey = key
        status.text = "YouTube aranıyor…"; lastResults = emptyList(); renderResults(lastResults)
        worker.execute {
            val response = runCatching { YouTubeSearch.search(s,sessionKey) }
            runOnUiThread {
                if (isDestroyed || token != generation || player != null) return@runOnUiThread
                response.fold(onSuccess = {
                    lastResults = it; status.text = if (it.isEmpty()) "Sonuç bulunamadı." else "YouTube • ${it.size} video"
                    renderResults(it)
                },onFailure = {
                    status.text = if (it is IllegalStateException) it.message ?: "API hatası" else "Arama başarısız. İnternet bağlantısını ve API erişimini kontrol et."
                })
            }
        }
    }
    private fun renderResults(items: List<VideoResult>) {
        results.removeAllViews()
        if (items.isEmpty()) {
            results.addBlock(label("Arama sonuçları burada görünecek.",15f,false,muted),12)
        }
        for (item in items) {
            val tile = row().apply {
                background = shape(panel); setPadding(dp(12),dp(10),dp(12),dp(10)); minimumHeight = dp(if (wideLayout) 84 else 68)
                isFocusable = true; isClickable = true; setOnClickListener { openVideo(item.id,item.title) }
            }
            tile.addView(label("▶",22f,true),LinearLayout.LayoutParams(dp(40),-2))
            val info = col()
            info.addView(label(item.title,16f,true)); info.addView(label(item.channel,13f,false,muted))
            tile.addView(info,LinearLayout.LayoutParams(0,-2,1f))
            results.addBlock(tile,8)
        }
    }
    @Suppress("SetJavaScriptEnabled")
    private fun openVideo(id: String, title: String) {
        if (!VideoId.isValid(id)) return
        generation++; closePlayer(); content.removeAllViews()
        val bar = row().apply { setPadding(dp(8),dp(4),dp(8),dp(4)) }
        bar.addView(button("‹ Videolar") { showHome() })
        bar.addView(label(title,16f,true).apply { maxLines = 2; setPadding(dp(12),0,0,0) },LinearLayout.LayoutParams(0,-2,1f))
        content.addView(bar,LinearLayout.LayoutParams(-1,-2))
        val w = WebView(this).apply {
            setBackgroundColor(Color.BLACK)
            settings.javaScriptEnabled = true; settings.domStorageEnabled = true
            settings.mediaPlaybackRequiresUserGesture = true
            settings.allowFileAccess = false; settings.allowContentAccess = false
            settings.mixedContentMode = WebSettings.MIXED_CONTENT_NEVER_ALLOW
            settings.javaScriptCanOpenWindowsAutomatically = false
            settings.setSupportMultipleWindows(false)
            webViewClient = object : WebViewClient() {
                override fun shouldOverrideUrlLoading(view: WebView, request: WebResourceRequest): Boolean {
                    if (!request.isForMainFrame) return false
                    // Do not turn the player into a general-purpose in-app browser.
                    if (request.hasGesture() && request.url.scheme == "https") {
                        try { startActivity(Intent(Intent.ACTION_VIEW,request.url)) }
                        catch (_: Exception) { Toast.makeText(this@MainActivity,"Bağlantıyı açacak uygulama yok.",Toast.LENGTH_SHORT).show() }
                    }
                    return true
                }
            }
            webChromeClient = object : WebChromeClient() {
                override fun onShowCustomView(view: View, callback: CustomViewCallback) {
                    if (fullView != null) { callback.onCustomViewHidden(); return }
                    fullView = view; fullCallback = callback; content.visibility = View.GONE
                    root.addView(view,FrameLayout.LayoutParams(-1,-1))
                }
                override fun onHideCustomView() { exitFull() }
            }
        }
        player = w
        content.addView(w,LinearLayout.LayoutParams(-1,0,1f))
        content.addView(label("YouTube • Resmi oynatıcı. Video açılmazsa başka bir video dene.",13f,false,muted).apply { setPadding(dp(10),dp(6),dp(10),dp(6)) })
        val origin = "https://$packageName"
        val html = """<!doctype html><html><head><meta name="viewport" content="width=device-width,initial-scale=1"><meta name="referrer" content="strict-origin-when-cross-origin"><style>html,body{margin:0;width:100%;height:100%;background:#000}body{display:flex;align-items:center;justify-content:center}iframe{width:100%;height:100%;border:0}</style></head><body><iframe title="YouTube video player" src="https://www.youtube.com/embed/$id?playsinline=1&amp;controls=1&amp;fs=1&amp;autoplay=0" allow="accelerometer; encrypted-media; gyroscope; picture-in-picture; web-share" referrerpolicy="strict-origin-when-cross-origin" allowfullscreen></iframe></body></html>"""
        w.loadDataWithBaseURL("$origin/",html,"text/html","UTF-8",null)
    }
    private fun exitFull() {
        val v = fullView ?: return
        val callback = fullCallback
        fullView = null; fullCallback = null
        root.removeView(v); content.visibility = View.VISIBLE; callback?.onCustomViewHidden()
    }
    private fun closePlayer() {
        exitFull()
        val w = player ?: return
        player = null; w.onPause(); w.stopLoading(); w.loadUrl("about:blank")
        (w.parent as? ViewGroup)?.removeView(w); w.destroy()
    }
    override fun onPause() {
        // No background playback and no distraction-optimized activity declaration.
        // The automotive host applies its own UX restrictions.
        if (player != null) showHome()
        super.onPause()
    }
    override fun onDestroy() { generation++; closePlayer(); worker.shutdownNow(); super.onDestroy() }
    @Deprecated("Legacy back navigation for prototype")
    override fun onBackPressed() {
        when { fullView != null -> exitFull(); player != null -> showHome(); else -> super.onBackPressed() }
    }
}
