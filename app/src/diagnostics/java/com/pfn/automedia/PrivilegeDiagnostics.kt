package com.pfn.automedia

import android.content.Context
import android.content.pm.PackageManager
import rikka.shizuku.Shizuku

object PrivilegeDiagnostics {
    fun report(context: Context): String {
        val installed = try {
            context.packageManager.getPackageInfo("moe.shizuku.privileged.api", 0)
            true
        } catch (_: PackageManager.NameNotFoundException) { false }
          catch (_: SecurityException) { false }
        val service = try {
            if (!Shizuku.pingBinder()) {
                "Shizuku / Sui servisi: bağlı değil"
            } else if (Shizuku.isPreV11()) {
                "Shizuku / Sui servisi: eski API, desteklenmiyor"
            } else {
                val granted = Shizuku.checkSelfPermission() == PackageManager.PERMISSION_GRANTED
                val uid = try { Shizuku.getUid() } catch (_: RuntimeException) { null }
                "Shizuku / Sui servisi: bağlı\nÇalışma modu: ${DiagnosticLabels.backend(uid)}\nPFN izni: ${if (granted) "verilmiş" else "verilmemiş"}"
            }
        } catch (_: RuntimeException) {
            "Shizuku / Sui servisi: durum okunamadı"
        }
        return "Shizuku uygulaması: ${if (installed) "yüklü" else "bulunamadı"}\n$service\nRoot kontrolü: ${DiagnosticLabels.rootIndicator(RootDiagnostics.hasSuIndicator())}\nSalt okunur teşhis; yükseltilmiş komut veya izin isteği yok."
    }
}
