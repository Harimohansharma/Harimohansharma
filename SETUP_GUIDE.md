# AdCash Pro - Complete Setup Guide

## 📋 Prerequisites

Before you begin, ensure you have:
- **Android Studio**: Hedgehog (2023.1.1) or later
- **JDK**: Version 17
- **Android SDK**: API Level 34
- **Git**: For version control
- **Google Account**: For Firebase and AdMob

## 🔥 Firebase Configuration

### Step 1: Create Firebase Project
1. Go to [Firebase Console](https://console.firebase.google.com/)
2. Click "Add project"
3. Enter project name: "AdCash Pro"
4. Enable Google Analytics (optional)
5. Click "Create project"

### Step 2: Add Android App
1. In Firebase Console, click "Add app" → Android
2. Enter package name: `com.adcashpro.app`
3. Enter app nickname: "AdCash Pro"
4. Download `google-services.json`
5. Place it in `app/` directory (replace existing placeholder)

### Step 3: Enable Authentication
1. In Firebase Console, go to "Authentication"
2. Click "Get started"
3. Enable "Email/Password" provider
4. Enable "Google" provider
   - Add your SHA-1 fingerprint (see below)
   - Download updated `google-services.json`

#### Get SHA-1 Fingerprint
```bash
# For debug keystore
keytool -list -v -keystore ~/.android/debug.keystore -alias androiddebugkey -storepass android -keypass android

# For release keystore
keytool -list -v -keystore /path/to/your/keystore -alias your-alias
```

### Step 4: Setup Firestore Database
1. In Firebase Console, go to "Firestore Database"
2. Click "Create database"
3. Start in "Test mode" (for development)
4. Choose a location close to your users
5. Click "Enable"

### Step 5: Configure Security Rules
Replace default Firestore rules with:

```javascript
rules_version = '2';
service cloud.firestore {
  match /databases/{database}/documents {
    // Users collection
    match /users/{userId} {
      allow read: if request.auth != null && request.auth.uid == userId;
      allow write: if request.auth != null && request.auth.uid == userId;
    }
    
    // Transactions collection
    match /transactions/{transactionId} {
      allow read: if request.auth != null && 
                     resource.data.userId == request.auth.uid;
      allow create: if request.auth != null && 
                       request.resource.data.userId == request.auth.uid;
    }
    
    // Withdrawals collection
    match /withdrawals/{withdrawalId} {
      allow read: if request.auth != null && 
                     resource.data.userId == request.auth.uid;
      allow create: if request.auth != null && 
                       request.resource.data.userId == request.auth.uid;
    }
  }
}
```

## 💰 AdMob Configuration

### Step 1: Create AdMob Account
1. Go to [AdMob Console](https://apps.admob.com/)
2. Sign in with Google account
3. Accept terms and conditions
4. Complete account setup

### Step 2: Add Your App
1. Click "Apps" → "Add app"
2. Select "Android"
3. Enter app name: "AdCash Pro"
4. Click "Add"
5. Note your **App ID** (format: ca-app-pub-XXXXXXXXXXXXXXXX~XXXXXXXXXX)

### Step 3: Create Ad Unit
1. In your app, click "Ad units" → "Add ad unit"
2. Select "Rewarded"
3. Enter ad unit name: "Main Rewarded Ad"
4. Click "Create ad unit"
5. Note your **Ad Unit ID** (format: ca-app-pub-XXXXXXXXXXXXXXXX/XXXXXXXXXX)

### Step 4: Update App Configuration
1. Open `app/src/main/AndroidManifest.xml`
2. Replace the AdMob App ID:
```xml
<meta-data
    android:name="com.google.android.gms.ads.APPLICATION_ID"
    android:value="YOUR_ADMOB_APP_ID"/>
```

3. Open `app/src/main/java/com/adcashpro/app/utils/AdManager.kt`
4. Replace the Ad Unit ID:
```kotlin
private const val AD_UNIT_ID = "YOUR_AD_UNIT_ID"
```

**Note**: For testing, you can use the test IDs already in the code:
- Test App ID: `ca-app-pub-3940256099942544~3347511713`
- Test Ad Unit ID: `ca-app-pub-3940256099942544/5224354917`

## 🔨 Build Configuration

### Step 1: Open Project
1. Launch Android Studio
2. Click "Open" → Navigate to project directory
3. Wait for Gradle sync to complete

### Step 2: Verify Dependencies
Ensure all dependencies are downloaded:
```bash
./gradlew build --refresh-dependencies
```

### Step 3: Generate Signing Key (for Release)
```bash
keytool -genkey -v -keystore adcashpro-release.keystore -alias adcashpro -keyalg RSA -keysize 2048 -validity 10000
```

### Step 4: Configure Signing (Optional)
Create `keystore.properties` in project root:
```properties
storePassword=YOUR_STORE_PASSWORD
keyPassword=YOUR_KEY_PASSWORD
keyAlias=adcashpro
storeFile=../adcashpro-release.keystore
```

## 🚀 Running the App

### Debug Build
1. Connect Android device or start emulator
2. Click "Run" (▶️) in Android Studio
3. Select target device
4. Wait for build and installation

### Command Line
```bash
# Debug build
./gradlew assembleDebug

# Install on connected device
./gradlew installDebug

# Run tests
./gradlew test

# Release build
./gradlew assembleRelease
```

## 🧪 Testing

### Test User Flow
1. **Sign Up**: Create account with email/password
2. **Watch Ad**: Click "Watch Ad & Earn" button
3. **Check Balance**: Verify earnings are added
4. **View Transactions**: Navigate to Earnings screen
5. **Request Withdrawal**: Go to Withdraw screen (need $10 minimum)
6. **Profile**: Check stats and referral code

### Test Accounts
Create test accounts in Firebase Console:
- Email: `test@adcashpro.com`
- Password: `Test123456`

## 🐛 Troubleshooting

### Common Issues

#### 1. Google Sign-In Not Working
- Verify SHA-1 fingerprint is added to Firebase
- Check package name matches exactly
- Download updated `google-services.json`

#### 2. Ads Not Loading
- Verify AdMob App ID is correct
- Check internet connection
- Use test ad IDs for development
- Wait 24 hours after creating AdMob account

#### 3. Firestore Permission Denied
- Check security rules are configured
- Verify user is authenticated
- Check userId matches in documents

#### 4. Build Errors
```bash
# Clean and rebuild
./gradlew clean
./gradlew build

# Invalidate caches in Android Studio
File → Invalidate Caches → Invalidate and Restart
```

#### 5. Gradle Sync Failed
- Check internet connection
- Update Android Studio
- Sync project with Gradle files
- Check `gradle.properties` configuration

## 📱 Device Requirements

### Minimum Requirements
- Android 7.0 (API 24) or higher
- 2GB RAM
- 100MB free storage
- Internet connection

### Recommended
- Android 10.0 (API 29) or higher
- 4GB RAM
- Active Google Play Services

## 🔒 Security Checklist

Before production release:
- [ ] Replace test AdMob IDs with production IDs
- [ ] Configure proper Firestore security rules
- [ ] Enable App Check for Firebase
- [ ] Implement rate limiting for ad requests
- [ ] Add ProGuard rules for release builds
- [ ] Remove all debug logs
- [ ] Implement SSL pinning
- [ ] Add user verification for withdrawals
- [ ] Set up Firebase Cloud Functions for backend logic
- [ ] Configure proper error tracking (Firebase Crashlytics)

## 📊 Monitoring & Analytics

### Firebase Analytics
Already integrated. View events in Firebase Console:
- User sign-ups
- Ad watches
- Withdrawal requests
- Screen views

### Crashlytics (Optional)
Add to `app/build.gradle.kts`:
```kotlin
plugins {
    id("com.google.firebase.crashlytics")
}

dependencies {
    implementation("com.google.firebase:firebase-crashlytics-ktx")
}
```

## 🚢 Production Deployment

### Pre-Launch Checklist
1. Test on multiple devices and Android versions
2. Verify all Firebase services are working
3. Test payment flow end-to-end
4. Review and update privacy policy
5. Prepare app store listing
6. Create promotional materials
7. Set up customer support channels

### Google Play Console
1. Create developer account
2. Create new app
3. Complete store listing
4. Upload APK/AAB
5. Set up pricing and distribution
6. Submit for review

### Post-Launch
1. Monitor crash reports
2. Track user feedback
3. Analyze user behavior
4. Plan feature updates
5. Optimize ad performance

## 📞 Support Resources

- **Firebase Documentation**: https://firebase.google.com/docs
- **AdMob Help**: https://support.google.com/admob
- **Android Developers**: https://developer.android.com
- **Jetpack Compose**: https://developer.android.com/jetpack/compose
- **Kotlin Documentation**: https://kotlinlang.org/docs

## 🎉 Success!

Your AdCash Pro app is now ready! Start earning by watching ads and building your user base.

---

**Need Help?** Check the PROJECT_README.md for detailed technical documentation.
