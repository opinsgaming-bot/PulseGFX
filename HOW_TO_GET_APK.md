# PulseGFX APK Kaise Banayein aur Install Karein (Beginners Guide)

Is guide mein bataya gaya hai ki bina coding ya developer knowledge ke aap **PulseGFX** ka installable APK kaise bana sakte hain aur apne phone mein install kar sakte hain.

---

## Route A: Sirf Browser Se (Sabse Aasaan — Bina PC/Android Studio Ke)

### Step 1: GitHub Account Banayein
1. Apne phone ya laptop ke browser mein [github.com](https://github.com) kholein.
2. **Sign up** par tap karein, apna email, password aur username daal kar free account bana lein.

### Step 2: Naya Repository (Project Folder) Banayein
1. Login karne ke baad upar right side mein **`+`** icon par tap karein aur **New repository** chunein.
2. **Repository name** mein `PulseGFX` likhein.
3. **Public** ya **Private** chunein (dono chalenge).
4. **Create repository** button par tap karein.

### Step 3: Project Files Upload Karein
1. Naye repo page par **"uploading an existing file"** link par tap karein (agar computer par hain toh poora `PulseGFX` folder ke andar ki saari files—`.github` folder samet—drag & drop kar dein).
2. **Dhyan dein**: `.github/workflows/build-apk.yml` file upload hona zaroori hai, isi se APK automatic banta hai.
3. Neeche **Commit changes** par tap karein.

### Step 4: APK Build Chalayein (GitHub Actions)
1. Push/upload hote hi GitHub apne aap build shuru kar dega.
2. Check karne ke liye repo ke upar **Actions** tab par tap karein.
3. Agar build khud shuru na ho, toh left side mein **Build PulseGFX APK** par tap karein aur **Run workflow** → **Run workflow** dabayein.
4. 3–5 minute wait karein jab tak green tick (✔) na aa jaye.

### Step 5: APK Download Karein
Aapke paas 2 tarike hain:
- **Tarika 1 (Releases se — Sabse Seedha):** Repo ke main page par right side mein **Releases** par tap karein. Sabse upar wale release mein **`PulseGFX-debug.apk`** aur **`SHA256SUMS.txt`** mil jayega. **`PulseGFX-debug.apk`** download karein.
- **Tarika 2 (Actions Artifacts se):** **Actions** tab mein green tick wale build par tap karein → neeche **Artifacts** mein **PulseGFX-APKs** download karke unzip karein.

### Step 6: Phone Mein Install Karein
1. Phone ke **Files / Downloads** folder mein jaakar `PulseGFX-debug.apk` par tap karein.
2. Agar **"Install from unknown sources" / "Allow from this source"** pooche, toh **Settings** mein jaakar is browser/file manager ko allow karein.
3. Agar **Google Play Protect** warning dikhaye ("Unrecognized app"), toh **More details** → **Install anyway** par tap karein (yeh normal hai kyunki app Play Store par nahi hai).
4. App install ho jayega!

---

## Route B: Android Studio Se (PC / Mac Par)

1. [Android Studio](https://developer.android.com/studio) install karein (JDK 17 aur Android SDK 35 ke saath).
2. **Open** par click karein aur `PulseGFX` folder select karein.
3. Gradle sync poora hone dein.
4. Terminal mein chalayein (ya **Build → Build Bundle(s) / APK(s) → Build APK(s)** menu use karein):
   ```bash
   gradle assembleDebug
   ```
5. APK yahan milega:
   `app/build/outputs/apk/debug/app-debug.apk`

---

## Optional: Release APK Sign Karne Ka Guide (Advanced)

`PulseGFX-debug.apk` bina kisi setup ke seedha phone mein install ho jata hai. Agar aap apna khud ka signed **Release APK** chahte hain:

1. PC par ek keystore banayein:
   ```bash
   keytool -genkey -v -keystore pulsegfx-release.jks -keyalg RSA -keysize 2048 -validity 10000 -alias pulsegfx
   ```
2. Keystore ko Base64 text mein badlein:
   ```bash
   base64 -w 0 pulsegfx-release.jks > keystore_base64.txt
   ```
3. GitHub repo mein **Settings → Secrets and variables → Actions → New repository secret** mein yeh 4 secrets add karein:
   - `KEYSTORE_BASE64`: `keystore_base64.txt` ka poora text
   - `KEYSTORE_PASSWORD`: aapka keystore password
   - `KEY_ALIAS`: `pulsegfx`
   - `KEY_PASSWORD`: aapka key password
4. Ab har build mein signed `PulseGFX-release.apk` bhi banega!
