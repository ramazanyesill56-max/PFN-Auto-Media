# PFN Auto Media v0.0.3 — W214 Superscreen YouTube prototipi

Sıfırdan Kotlin ile yazılan yerel Android arayüzü. YouTube ana sitesi açılmaz: arama sonuçları yerel Android bileşenleriyle gösterilir, yalnızca resmi YouTube iframe oynatıcısı bir WebView içinde çalışır. Bu uygulama resmi YouTube uygulaması değildir. Video akışı çıkarma, reklam engelleme, arka planda ses, root veya sürüş kilidi kaldırma yoktur.

## W214 hedefi ve bu sürümdeki değişiklikler
- 720 dp ve üzeri, en az 320 dp yüksekliğindeki yatay pencerelerde iki sütunlu düzen (arama solda, sonuçlar sağda); diğer ekranlarda tek sütun.
- Geniş ekranda 64 dp düğmeler ve 84 dp video satırları. Ekran testi düğmesi ile Android API, pencere boyutu, WebView sürümü ve Automotive özelliği raporlanır; kişisel kimlik veya API anahtarı rapora dahil edilmez.
- Ekran boyutu veya Automotive özelliği yolcu ekranı izni anlamına gelmez. Uygulama ekran ataması yapmaz, sürüş kilidini kaldırmaz, araç hareket durumunu taklit etmez. Üretici güvenlik sistemi ve uygulama dağıtım izni gereklidir.
- MBUX W214 Android uyumluluk katmanı için aday uygulama; Mercedes SDK entegrasyonu veya sertifikası değildir. Android Auto projeksiyonu bu sürümde yoktur. W214 üzerinde APK kurulumu ve hareket halinde yolcu oynatması doğrulanmamıştır.

## Hızlı test (API anahtarı gerekmiyor)
1. APK'yı Android 9+ telefon/tablete yükle.
2. Örnek videoyu oynat düğmesine dokun, oynatıcıda Play'e bas. Veya bir YouTube video bağlantısını / video ID'sini girip Aç / Ara'ya bas.
3. Oynat/duraklat, ses, ileri sarma ve tam ekran kontrollerini dene. Kontroller YouTube'un kendi oynatıcısına aittir.
4. Geri tuşu veya Videolar ile oynatıcıyı kapat. Uygulama arka plana geçince oynatma sonlanır.

Bazı videolar gömülü oynatmaya izin vermez; ağ, ülke, yaş, cihaz bütünlüğü, WebView sürümü veya YouTube kısıtları nedeniyle oynatma başarısız olabilir. 101/150 hatasında başka video dene. 153 hatasında güncel WebView ve uygulama kimliğini kontrol et. Uygulama `loadDataWithBaseURL` ile kendi paket kimliğini referer olarak kullanacak şekilde hazırlanmıştır. Oynatma henüz cihazda doğrulanmamıştır.

## Kelimeyle arama (isteğe bağlı)
1. https://console.cloud.google.com/ adresinde kendi projenle YouTube Data API v3'ü etkinleştir.
2. APIs & Services > Credentials > Create credentials > API key. API restrictions bölümünde anahtarı yalnızca YouTube Data API v3 için sınırla. Kotaları takip et; bu prototipin doğrudan REST çağrısı için seçtiğin uygulama kısıtının uyumlu olması gerekir.
3. APK içindeki API anahtarı düğmesine kendi anahtarını gir. Anahtar yalnızca mevcut Activity oturumunun belleğinde tutulur, GitHub'a/APK'ya yazılmaz. Arama istekleri Google'a HTTPS üzerinden gider. Anahtarını paylaşma; bu prototip üretim için güvenli bir anahtar yönetim sistemi değildir.
4. Kelime yazıp Aç / Ara'ya bas. 20'ye kadar gömülebilir olarak işaretlenmiş video listelenir. Video satırına dokun.

Arama API kotasına tabidir. Hesap girişi, abonelikler, kişiselleştirilmiş öneriler, IPTV ve TV bu sürümde yoktur.

## GitHub Actions ile APK derleme
1. https://github.com/new adresinden `PFN-Auto-Media` adlı yeni, tercihen Private bir depo oluştur (main dalı, README ekle).
2. ZIP'i çıkar. İçindeki `app`, `.github`, `.gitignore`, `build.gradle.kts`, `settings.gradle.kts`, `gradle.properties` ve `README.md` dosyalarını deponun köküne yükle. ZIP'in kendisini yükleme. Gizli `.github/workflows/build-apk.yml` yolunu kontrol et; GitHub web arayüzüyle gerekirse bu dosyayı Create new file ile aynı yolda oluştur.
3. Actions > Build PFN Auto Media APK > Run workflow. Main dalına push da derlemeyi tetikler.
4. Workflow, JDK 17 / Gradle 8.9 / Android SDK 35 kurar, video bağlantısı ve ekran düzeni birim testlerini ve debug APK derlemesini çalıştırır. Başarılı olursa Artifacts > PFN-Auto-Media-v0.0.3-W214-debug indir, içinden `app-debug.apk` çıkar.

Yerel derleme: JDK 17, Gradle 8.9 ve Android SDK 35 ile `gradle :app:testDebugUnitTest :app:assembleDebug`. GitHub Actions Gradle'ı kurduğu için wrapper bu projede yoktur. Debug imzası farklıysa eski sürümü kaldırmak gerekebilir.

## Araç desteği ve sınırlar
- Telefon/tablet: doğrudan APK kurulumu; araç kullanırken sürücü tarafından kullanılmamalı.
- Android Automotive OS (AAOS): üreticinin doğrudan APK kurulumu izni varsa veya AAOS emülatöründe park halinde test edilebilir. Manifest video kategorisi bildirir, araç güvenlik kısıtlarını uygular. Yolcu ekranı desteği araç üreticisine bağlı ve doğrulanmamıştır.
- Standart Android Auto (telefon projeksiyonu): bu APK Android Auto başlatıcısında görünmez ve video projeksiyonu sağlamaz. AAOS ve Android Auto aynı platform değildir. Sürücü ekranında hareket halinde video kilidi aşılmaz.

Bu sürümde Android APK derlemesi, gerçek YouTube oynatma ve araç testi henüz yapılmamıştır. Kotlin/JVM üzerinde saf video ID ve ekran düzeni fonksiyonları ayrıca kontrol edilmiştir (TEST-PLAN.md). GitHub Actions çıktısı ve cihaz testleri ile doğrulanmalıdır.

Resmi belgeler:
- https://developers.google.com/youtube/v3/docs/search/list
- https://developers.google.com/youtube/iframe_api_reference
- https://developers.google.com/youtube/terms/required-minimum-functionality
- https://developer.android.com/training/cars/parked
- https://developer.android.com/training/cars/parked/video

## MBUX resmi dağıtım yolu
- Appning geliştirici portalı: https://appning.com/developers/
- Mercedes ile uygulama mağazası ortaklığı: https://appning.com/newsroom/forvia-partners-for-app-integration-with-a-major-german-car-manufacturer/
- Appning/Mercedes ile W214, Türkiye, model yılı ve yolcu ekranı video kategorisi için uygunluk teyidi; ardından üreticinin talep ettiği imza, paket, inceleme ve test adımları. Onay alınmadan doğrudan araç kurulumu mümkün kabul edilmemelidir.
- Google Android Auto video duyurusu park halinde kullanım içindir; özel üçüncü taraf W214 yolcu videosu izni anlamına gelmez. https://developer.android.com/training/cars/parked/auto
