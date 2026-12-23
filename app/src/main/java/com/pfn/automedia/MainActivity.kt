package com.pfn.automedia

import android.app.Activity
import android.content.ActivityNotFoundException
import android.content.pm.PackageManager
import android.graphics.Color
import android.os.Bundle
import android.view.Gravity
import android.widget.Button
import android.widget.LinearLayout
import android.widget.TextView

class MainActivity : Activity() {
    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        val automotive = packageManager.hasSystemFeature(PackageManager.FEATURE_AUTOMOTIVE)
        val page = LinearLayout(this).apply {
            orientation = LinearLayout.VERTICAL
            gravity = Gravity.CENTER
            setPadding(32, 32, 32, 32)
            setBackgroundColor(Color.rgb(16,20,29))
        }
        page.addView(TextView(this).apply {
            text = "PFN AUTO MEDIA • v0.0.4"
            textSize = 24f
            setTextColor(Color.WHITE)
            gravity = Gravity.CENTER
        })
        val status = TextView(this).apply {
            text = if (automotive) "Araçta üreticinin onaylı YouTube uygulamasını kullanın." else "Resmi YouTube uygulamasını telefonda açar. Android Auto video aktarımı sağlamaz."
            setTextColor(Color.WHITE)
            textSize = 16f
            gravity = Gravity.CENTER
        }
        page.addView(Button(this).apply {
            text = "YouTube'u aç"
            isAllCaps = false
            isEnabled = !automotive
            setOnClickListener {
                val launch = packageManager.getLaunchIntentForPackage("com.google.android.youtube")
                if (launch == null) {
                    status.text = "Resmi YouTube uygulaması yüklü değil veya devre dışı."
                } else {
                    try { startActivity(launch) }
                    catch (_: ActivityNotFoundException) { status.text = "YouTube açılamadı." }
                    catch (_: SecurityException) { status.text = "Sistem YouTube açılışına izin vermedi." }
                }
            }
        }, LinearLayout.LayoutParams(-1,-2))
        page.addView(status)
        setContentView(page)
    }
}
