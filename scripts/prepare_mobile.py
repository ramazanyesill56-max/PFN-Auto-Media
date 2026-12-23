"""Prepare a phone-only FermataX test checkout. No elevated privileges."""
from pathlib import Path
import re
import sys

root = Path(sys.argv[1]).resolve()
manifest = root / "fermata/src/main/AndroidManifest.xml"
text = manifest.read_text(encoding="utf-8")
# Remove Android Auto discovery metadata for this phone-only test.
for name in (
    "com.google.android.gms.car.application",
    "com.google.android.gms.car.notification.SmallIcon",
    "androidx.car.app.TintableAttributionIcon",
    "com.google.android.gms.car.application.theme",
):
    pattern = r'<meta-data\s+android:name="' + re.escape(name) + r'"\s+[^>]*?/>'
    text, count = re.subn(pattern, "", text)
    if count != 1:
        raise SystemExit("Unexpected manifest layout: " + name)
manifest.write_text(text, encoding="utf-8")
print("Phone-only manifest prepared")
