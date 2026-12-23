# v0.0.6 test planı

- CI: her iki flavor için birim testleri ve APK derlemesi.
- Standard: Shizuku yokken açılış, Android Auto sürüm/bağlantı bilgisi ve telefon YouTube başlatma.
- Diagnostics: Shizuku yüklü değil, yüklü ama çalışmıyor, ADB ile çalışıyor, varsa root ile çalışıyor. Teşhisi yenile; sonuçları karşılaştır. İzin istememeli, sistem ayarı değiştirmemeli.
- Root belirtisi yoksa kesin rootsuz iddiası yapılmamalı.
- Jumper park halindeyken Android Auto bağla, durum güncellemesini kontrol et; bağlantı kesilince tekrar kontrol et.
- Her iki sürümde bağlantı varken veya belirsizken PFN YouTube başlatma kapalı.
- Araç ekranı video/menü entegrasyonu kapsam dışı; gerçek cihaz testi bekleniyor.
