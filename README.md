# PFN Auto Media v0.0.5 — Android Auto bağlantı testi

Telefon için resmi YouTube başlatıcısı ve Android Auto bağlantı teşhisi. API anahtarı, özel arama ve gömülü oynatıcı yoktur.

AndroidX Car App Library 1.7.0 CarConnection API'si ile bağlı değil / projeksiyon / yerel Automotive / bilinmiyor durumları gösterilir. Bu API kablolu ve kablosuz projeksiyonu birbirinden ayırmaz, ekran konumunu veya araç hareket durumunu bildirmez. Araç bağlantısı sırasında ve durum bilinmiyorken PFN'nin YouTube başlatma düğmesi devre dışıdır. Bu, resmi YouTube uygulamasının kendi davranışını değiştirmez.

Bu sürüm Android Auto başlatıcısına uygulama eklemez, video projeksiyonu yapmaz. Video için Android 17+ uyumlu araçlara yönelik duyuru bulunmakla birlikte genel geliştirici desteği doğrulanmadı. Oyun/medya kategorisi taklidi veya sürüş kilidi aşma yoktur. Mercedes W214 yolcu ekranı yetkisi ve uyumluluğu doğrulanmadı.

## Test
Android Auto bağlantısı kesikken PFN'yi aç; bağlantı durumunu kontrol et. Araç park halindeyken kablosuz Android Auto'yu bağla ve telefonda PFN'yi aç; projeksiyon durumunu ve düğmenin devre dışı kaldığını doğrula. Bağlantıyı kes ve tekrar kontrol et. Sonuçlar gerçek cihazda doğrulanmalıdır.

## Resmi belgeler
- https://developer.android.com/training/cars/apps/library/connection-api
- https://developer.android.com/training/cars/parked/auto
- https://developer.android.com/training/cars/parked
- https://android-developers.googleblog.com/2026/05/android-for-cars-unifying-platforms-premium-experiences.html

APK: GitHub Actions > başarılı derleme > Artifacts > PFN-Auto-Media-v0.0.5-W214-debug.
