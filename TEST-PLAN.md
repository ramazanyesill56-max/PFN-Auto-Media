# PFN Auto Media — W214 doğrulama planı

Bu liste sonuç değil, test prosedürüdür. Testler park halinde başlatılır; hareketli test yalnızca üreticinin onaylı yolcu ekranı ortamında, sürücü uygulamayı kullanmadan yapılır.

| Test | Beklenen | Durum |
|---|---|---|
| Saf Kotlin video ID doğrulaması | 6 geçerli, 7 geçersiz giriş | Yerel JVM kontrolü geçti |
| Saf Kotlin ekran düzeni | 2 geniş, 4 kompakt/portre örneği | Yerel JVM kontrolü geçti |
| GitHub Actions APK | JDK 17, SDK 35, Gradle 8.9, JUnit, APK | Bekliyor |
| Android telefon | Örnek video, URL, oynat/duraklat, tam ekran, ses | Bekliyor |
| API arama | Kullanıcının API anahtarıyla video sonuçları | Bekliyor |
| Yatay emülatör | İki sütun, kaydırma, klavye, tam ekran | Bekliyor |
| AAOS emülatörü | Park halinde video, sistem kısıtında uygulama kapanır/engellenir | Bekliyor |
| MBUX dağıtımı | Appning/Mercedes onayı ve resmi test kurulumu | Bekliyor |
| W214 park halinde | Yolcu ekranında uygulama, ses, görüntü, dokunma | Bekliyor |
| W214 hareket halinde | Yalnızca OEM tarafından izinli bağımsız yolcu ekranında video; sürücü ekranında video yok | Bekliyor, OEM izni gerekli |

## Gerçek araç testi için kaydedilecek bilgiler
Model yılı, Superscreen donanımı, ülke, MBUX yazılım sürümü, uygulamanın resmi kurulum yöntemi, ekran testi raporu, video oynatma sonucu. API anahtarı, VIN, hesap bilgisi veya kişisel veri paylaşılmamalı.

## Kabul koşulları
Üretici yolcu ekranı yetkisi vermiyorsa veya sürücüye video gösteriliyorsa hareketli video testi yapılmaz. APK, Android Auto video projeksiyonunu içermez. Ekran testi raporu yolcu yetkisinin kanıtı değildir.
