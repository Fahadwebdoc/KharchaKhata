# Kharcha Khata — Android App

Apne mahine ke kharchay likhne ki app. Har 6 ghante baad notification aati hai: "Aaj ka kharcha likh lein".

- Internet ki zaroorat nahin, saara data sirf aapke phone mein rehta hai
- Android 8 aur us se naye phones par chalti hai

## APK kaise banayein (Tareeqa 1: GitHub, computer ki zaroorat nahin)

1. github.com par free account banayein (phone ke browser se bhi ho jata hai).
2. Naya repository banayein, naam: `KharchaKhata` (Public ya Private, dono theek).
3. "uploading an existing file" par click karein aur is zip ke andar ki **saari files aur folders** upload karein
   (`.github` folder zaroor shamil ho, warna APK nahin banegi). "Commit changes" dabayein.
4. Repository mein **Actions** tab kholein. "APK banao" chal raha hoga (5–8 minute).
5. Hara ✓ aane par us run ko kholein, neeche **Artifacts** mein `KharchaKhata-APK` download karein.
6. Download hui zip kholein, andar `KharchaKhata.apk` hai.

## APK kaise banayein (Tareeqa 2: Android Studio, computer par)

1. Android Studio install karein aur yeh folder "Open" karein.
2. Sync khatam hone par: Build → Build App Bundle(s) / APK(s) → Build APK(s).
3. APK yahan milegi: `app/build/outputs/apk/`.

## Phone mein install karna

1. `KharchaKhata.apk` phone mein kholein.
2. "Unknown apps / anjaan source se install" ki ijazat maangega — us file manager ya browser ko ijazat dein.
3. Play Protect warning aaye to "More details → Install anyway" dabayein (yeh aapki apni banai app hai).
4. App kholte hi notification ki ijazat maangegi — **Allow** karein.

## Zaroori baatein

- App uninstall karne se saara data mit jata hai. Kabhi kabhi "Share (CSV)" se hisaab WhatsApp ya email par bhej kar mehfooz kar lein.
- Kuch phones (Xiaomi, Oppo, Vivo, Realme, Infinix, Tecno) battery bachane ke liye notification rok dete hain.
  Settings → Apps → Kharcha Khata → Battery → "No restrictions" chunein, aur "Autostart" chalu karein.
- Android 6 ghante ko thora aage peeche kar sakta hai (battery bachane ke liye), is liye notification kuch minute late bhi aa sakti hai.
- Har GitHub build alag key se sign hoti hai. Nayi version install karne se pehle purani uninstall karni paregi (pehle CSV share kar lein).

## Files

- `app/src/main/assets/index.html` — app ki screen (kharchay, budget, categories)
- `app/src/main/java/com/kharcha/khata/` — Android code (notification, alarm, phone restart ke baad alarm dobara lagana)
- `.github/workflows/build-apk.yml` — GitHub par APK banane ka tareeqa
