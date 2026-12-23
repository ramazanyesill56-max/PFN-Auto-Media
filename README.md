# PFN Auto Media v0.0.6 — Citroën Jumper 2026

Telefon için Android Auto bağlantı teşhisi ve resmi YouTube başlatıcısı. İki bağımsız derleme:

- Standard: com.pfn.automedia, Shizuku/Root teşhis bağımlılığı yok.
- Diagnostics: com.pfn.automedia.diagnostics, Shizuku API/provider 13.1.5 ve salt okunur Root göstergeleri. Standard ile yan yana kurulabilir.

Diagnostics sürümü Shizuku/Sui binder bağlantısını, erişilebiliyorsa servis UID'sini (0 root, 2000 ADB), mevcut izin durumunu ve su dosyası belirtilerini gösterir. İzin talep etmez, su çalıştırmaz, sistem ayarlarını değiştirmez. Root göstergeleri kesin yetki testi değildir. Yenile düğmesi ve uygulamaya dönüşte durum tekrar okunur.

CarConnection API projeksiyon durumunu gösterir; kablolu/kablosuz, park/hareket veya ekran yetkisi bilgisi vermez. Araç bağlı veya bağlantı belirsizken YouTube başlatma düğmesi kapalıdır. Bu sürüm Android Auto menüsüne uygulama eklemez ve araç ekranına video aktarmaz. Jumper gerçek araç testi yapılmadı.

## Derleme
GitHub Actions iki debug APK ve test raporları üretir. Standard sürümün uygulama kimliği önceki sürümle aynı; Diagnostics ayrı kimlik kullanır. Debug imzası değişirse önceki kurulumun üzerine yükleme başarısız olabilir.

## Kaynaklar
- https://github.com/RikkaApps/Shizuku-API
- https://developer.android.com/training/cars/apps/library/connection-api
- https://developer.android.com/training/cars/parked/auto
