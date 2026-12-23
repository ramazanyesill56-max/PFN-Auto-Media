# PFN Auto Media — FermataX Mobile development

Eski PFN v0.0.6 uygulama kaynakları main dalından kaldırıldı. Git geçmişi korunur; ayrı yedek dal oluşturulmadı.

Temel: FermataX 2.2.1 (GPL-3.0), upstream https://github.com/chuoinho/FermataX/tree/b9e6a091ef87a4cc100d38cf37438eb2f6b3dd5b. Bu commit, kullanıcının FermataX-main.zip arşivinin ZIP yorumunda belirtilen commit ile aynıdır.

Bu depo şu anda upstream kaynaklarını kopyalamaz; CI sabit commit'i ayrı çalışma dizinine indirir. Yerel değişiklikler scripts/ altında tutulur. İlk hedef yalnızca telefon Mobile debug derlemesidir. Auto projeksiyon, Xposed, kablosuz ADB ve sürüş kısıtlaması aşma bileşenleri derlenmez. Telefon testinde Android Auto ilanı manifestten kaldırılır. Bu APK araç ekranı uygulaması değildir.

## Build
GitHub Actions > FermataX Mobile test build. JDK 17, SDK 36, NDK 29.0.14206865, upstream Gradle wrapper 9.5.1. Release imzası yok. Debug APK kimliği me.app.fermataX.debug.

## Lisans
Upstream GPL-3.0 ve üçüncü taraf bildirimleri korunur. Auto'ya özgü ikili kütüphaneler ve SPAKE2 bağımlılığı Mobile derlemesinde kullanılmaz. APK yayınlama öncesi tam karşılık gelen kaynak ve tüm üçüncü taraf dağıtım koşulları ayrıca doğrulanmalıdır. CI bu aşamada derleme ve doğrulama yapar; genel APK release yayımlamaz.
