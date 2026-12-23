package com.pfn.automedia

import android.app.Activity
import android.content.ActivityNotFoundException
import android.content.pm.PackageManager
import android.graphics.Color
import android.os.Build
import android.os.Bundle
import android.view.Gravity
import android.widget.Button
import android.widget.LinearLayout
import android.widget.ScrollView
import android.widget.TextView
import androidx.car.app.connection.CarConnection
import androidx.lifecycle.LiveData
import androidx.lifecycle.Observer

class MainActivity : Activity() {
    private var connection: LiveData<Int>? = null
    private var state = ConnectionState.UNKNOWN
    private lateinit var status: TextView
    private lateinit var details: TextView
    private lateinit var launchButton: Button
    private lateinit var diagnostics: TextView
    private val automotive by lazy { packageManager.hasSystemFeature(PackageManager.FEATURE_AUTOMOTIVE) }
    private val observer = Observer<Int> { type ->
        state = ConnectionState.from(type)
        renderConnection()
    }

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        val page = LinearLayout(this).apply {
            orientation = LinearLayout.VERTICAL
            gravity = Gravity.CENTER_HORIZONTAL
            setPadding(dp(24), dp(28), dp(24), dp(28))
            setBackgroundColor(Color.rgb(16,20,29))
        }
        val scroll = ScrollView(this).apply {
            isFillViewport = true
            setBackgroundColor(Color.rgb(16,20,29))
            addView(page)
        }
        page.addView(label("PFN AUTO MEDIA • v0.0.6", 24f))
        page.addView(label("Citroën Jumper 2026 • Android Auto bağlantı testi", 18f))
        status = label("", 20f)
        page.addView(status)
        details = label("", 16f)
        page.addView(details)
        launchButton = Button(this).apply {
            text = "YouTube'u telefonda aç"
            isAllCaps = false
            minHeight = dp(56)
            isEnabled = false
            setOnClickListener { launchYouTube() }
        }
        page.addView(launchButton, LinearLayout.LayoutParams(-1,-2))
        page.addView(label("Android API: ${Build.VERSION.SDK_INT}\nAraç işletim sistemi: ${if (automotive) "Automotive" else "Telefon / tablet"}\nBu sürüm araç ekranına video göndermez.", 14f))
        page.addView(label("Sistem teşhisi", 20f))
        diagnostics = label("", 15f)
        page.addView(diagnostics)
        page.addView(Button(this).apply {
            text = "Teşhisi yenile"
            isAllCaps = false
            setOnClickListener { refreshDiagnostics() }
        }, LinearLayout.LayoutParams(-1, -2))
        setContentView(scroll)
        refreshDiagnostics()
        connection = try { CarConnection(this).type } catch (_: RuntimeException) { null }
        renderConnection()
    }

    override fun onStart() {
        super.onStart()
        state = ConnectionState.UNKNOWN
        renderConnection()
        try { connection?.observeForever(observer) }
        catch (_: RuntimeException) {
            state = ConnectionState.UNKNOWN
            renderConnection()
        }
    }

    override fun onResume() {
        super.onResume()
        refreshDiagnostics()
    }

    private fun refreshDiagnostics() {
        val autoVersion = try {
            packageManager.getPackageInfo("com.google.android.projection.gearhead", 0).versionName ?: "Bilinmiyor"
        } catch (_: PackageManager.NameNotFoundException) { "Bulunamadı" }
          catch (_: SecurityException) { "Okunamadı" }
        diagnostics.text = "Android Auto sürümü: $autoVersion\n" + PrivilegeDiagnostics.report(this)
    }

    override fun onStop() {
        connection?.removeObserver(observer)
        state = ConnectionState.UNKNOWN
        renderConnection()
        super.onStop()
    }

    private fun dp(value: Int): Int = (value * resources.displayMetrics.density + .5f).toInt()
    private fun label(value: String, size: Float) = TextView(this).apply {
        text = value
        textSize = size
        setTextColor(Color.WHITE)
        gravity = Gravity.CENTER
        setPadding(0, dp(12), 0, dp(12))
    }

    private fun renderConnection() {
        status.text = state.label
        details.text = when {
            automotive || state == ConnectionState.NATIVE ->
                "Araçta üreticinin onaylı YouTube uygulamasını kullanın."
            state == ConnectionState.PROJECTED ->
                "Telefon araç ekranına bağlı. PFN video projeksiyonu desteklenmiyor. Bağlantı, yolcu ekranı izni değildir."
            state == ConnectionState.DISCONNECTED ->
                "Resmi YouTube uygulaması yalnızca telefonda açılır. Araç kullanırken kullanmayın."
            else -> "Bağlantı doğrulanana kadar YouTube başlatma kapalı."
        }
        launchButton.isEnabled = state.canLaunchPhoneYouTube(automotive)
    }

    private fun launchYouTube() {
        if (!state.canLaunchPhoneYouTube(automotive)) return
        val launch = packageManager.getLaunchIntentForPackage("com.google.android.youtube")
        if (launch == null) {
            details.text = "Resmi YouTube uygulaması yüklü değil veya devre dışı."
            return
        }
        try { startActivity(launch) }
        catch (_: ActivityNotFoundException) { details.text = "YouTube açılamadı." }
        catch (_: SecurityException) { details.text = "Sistem YouTube açılışına izin vermedi." }
    }
}
