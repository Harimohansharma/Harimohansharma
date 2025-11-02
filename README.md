# 💰 AdCash Pro - Android Money Earning App

<div align="center">

![Android](https://img.shields.io/badge/Android-3DDC84?style=for-the-badge&logo=android&logoColor=white)
![Kotlin](https://img.shields.io/badge/Kotlin-0095D5?style=for-the-badge&logo=kotlin&logoColor=white)
![Jetpack Compose](https://img.shields.io/badge/Jetpack%20Compose-4285F4?style=for-the-badge&logo=jetpack-compose&logoColor=white)
![Firebase](https://img.shields.io/badge/Firebase-FFCA28?style=for-the-badge&logo=firebase&logoColor=black)

**A modern Android app where users earn real money by watching ads**

[Features](#-features) • [Tech Stack](#-tech-stack) • [Setup](#-quick-start) • [Documentation](#-documentation)

</div>

---

## 📱 Overview

AdCash Pro is a production-ready Android application that allows users to earn real money by watching rewarded video advertisements. Built with modern Android development practices, it features a beautiful Material Design 3 UI, robust Firebase backend, and seamless AdMob integration.

## ✨ Features

### 🎯 Core Features
- **User Authentication** - Email/Password and Google Sign-In
- **Rewarded Ads** - Earn money by watching video ads
- **Real-time Balance** - Track earnings instantly
- **Daily Streaks** - Bonus rewards for consecutive daily usage
- **Transaction History** - Complete earnings tracking
- **Multiple Withdrawal Methods** - PayPal, Bank Transfer, Crypto, Gift Cards
- **Referral System** - Earn by inviting friends
- **User Profile** - Comprehensive statistics and settings

### 🎨 UI/UX Features
- **Material Design 3** - Modern, beautiful interface
- **Gradient Backgrounds** - Eye-catching visual design
- **Smooth Animations** - Polished user experience
- **Responsive Layout** - Works on all screen sizes
- **Dark Mode Support** - Automatic theme switching
- **Intuitive Navigation** - Easy to use bottom navigation

### 🔒 Security Features
- **Firebase Authentication** - Secure user management
- **Firestore Security Rules** - Protected data access
- **Transaction Verification** - Prevent fraud
- **Secure Withdrawals** - Manual review process

## 🛠️ Tech Stack

| Category | Technology |
|----------|-----------|
| **Language** | Kotlin |
| **UI Framework** | Jetpack Compose |
| **Architecture** | MVVM (Model-View-ViewModel) |
| **Dependency Injection** | Hilt |
| **Backend** | Firebase (Auth, Firestore) |
| **Ad Network** | Google AdMob |
| **Navigation** | Jetpack Navigation Compose |
| **Async** | Kotlin Coroutines & Flow |
| **Design** | Material Design 3 |

## 📂 Project Structure

```
AdCashPro/
├── app/
│   ├── src/main/
│   │   ├── java/com/adcashpro/app/
│   │   │   ├── data/
│   │   │   │   ├── model/          # Data models
│   │   │   │   └── repository/     # Data repositories
│   │   │   ├── di/                 # Dependency injection
│   │   │   ├── navigation/         # Navigation setup
│   │   │   ├── ui/
│   │   │   │   ├── components/     # Reusable components
│   │   │   │   ├── screens/        # App screens
│   │   │   │   └── theme/          # Material theme
│   │   │   ├── utils/              # Utilities
│   │   │   ├── viewmodel/          # ViewModels
│   │   │   ├── AdCashProApp.kt     # Application class
│   │   │   └── MainActivity.kt     # Main activity
│   │   ├── res/                    # Resources
│   │   └── AndroidManifest.xml
│   ├── build.gradle.kts
│   └── google-services.json
├── build.gradle.kts
├── settings.gradle.kts
├── PROJECT_README.md               # Technical documentation
└── SETUP_GUIDE.md                  # Complete setup guide
```

## 🚀 Quick Start

### Prerequisites
- Android Studio Hedgehog or later
- JDK 17
- Android SDK 34
- Firebase account
- AdMob account

### Installation

1. **Clone the repository**
```bash
git clone https://github.com/yourusername/adcashpro.git
cd adcashpro
```

2. **Configure Firebase**
   - Create a Firebase project
   - Add Android app with package name: `com.adcashpro.app`
   - Download `google-services.json` to `app/` directory
   - Enable Authentication (Email/Password, Google)
   - Create Firestore database

3. **Configure AdMob**
   - Create AdMob account
   - Create app and rewarded ad unit
   - Update App ID in `AndroidManifest.xml`
   - Update Ad Unit ID in `AdManager.kt`

4. **Build and Run**
```bash
./gradlew assembleDebug
./gradlew installDebug
```

For detailed setup instructions, see [SETUP_GUIDE.md](SETUP_GUIDE.md)

## 📖 Documentation

- **[SETUP_GUIDE.md](SETUP_GUIDE.md)** - Complete setup and configuration guide
- **[PROJECT_README.md](PROJECT_README.md)** - Technical documentation and architecture details

## 💰 Monetization

### Earning Structure
- **Base Reward**: $0.05 per ad watched
- **Streak Bonus**: +$0.01 per day (max $0.10)
- **Daily Limit**: 50 ads per user
- **Minimum Withdrawal**: $10.00
- **Processing Time**: 3-5 business days

### Revenue Model
The app generates revenue through AdMob ads while sharing a portion with users. Profitability depends on:
- Ad fill rates
- eCPM (effective cost per mille)
- User retention
- Daily active users

## 🎯 Key Screens

### 1. Splash Screen
Animated logo with gradient background

### 2. Authentication
- Email/Password sign-in
- Google Sign-In integration
- Clean, modern UI

### 3. Home Screen
- Balance card with gradient
- Daily streak tracker
- Available ads counter
- Watch ad button
- Tips section

### 4. Earnings Screen
- Transaction history
- Filter by type
- Beautiful transaction cards

### 5. Profile Screen
- User statistics
- Referral code
- Account settings
- Sign out option

### 6. Withdraw Screen
- Payment method selection
- Amount input
- Payment details
- Withdrawal history

## 🔧 Configuration

### Firebase Setup
```kotlin
// Already configured in the app
FirebaseAuth.getInstance()
FirebaseFirestore.getInstance()
```

### AdMob Integration
```kotlin
// Test Ad Unit ID (replace with production)
private const val AD_UNIT_ID = "ca-app-pub-3940256099942544/5224354917"
```

### Minimum Withdrawal
```kotlin
// Configurable in WithdrawalRepository
const val MINIMUM_WITHDRAWAL = 10.0
```

## 🧪 Testing

### Run Tests
```bash
./gradlew test
./gradlew connectedAndroidTest
```

### Test Accounts
Create test users in Firebase Console for testing

### Test Ads
The app uses AdMob test IDs by default for development

## 📊 Features Roadmap

- [x] User authentication
- [x] Rewarded ads integration
- [x] Balance tracking
- [x] Transaction history
- [x] Withdrawal system
- [x] Referral program
- [ ] Push notifications
- [ ] Leaderboards
- [ ] Achievements system
- [ ] Social sharing
- [ ] Multiple ad networks
- [ ] In-app purchases

## ⚠️ Important Notes

### For Development
- Uses AdMob test ads by default
- Firebase in test mode
- No real money transactions

### For Production
- Replace test AdMob IDs with production IDs
- Configure Firestore security rules
- Implement payment verification
- Add KYC/AML compliance
- Set up Cloud Functions for backend logic
- Enable Firebase App Check
- Implement rate limiting

## 🔐 Security

- Firebase Authentication for user management
- Firestore security rules for data protection
- Manual withdrawal verification
- Rate limiting on ad requests
- Encrypted data transmission
- ProGuard for code obfuscation

## 📄 License

This project is for demonstration purposes. Ensure compliance with:
- Google AdMob policies
- Firebase terms of service
- Local regulations for money-earning apps
- Payment processing regulations

## 🤝 Contributing

This is a demonstration project. For production use:
1. Implement comprehensive backend with Cloud Functions
2. Add proper error handling and logging
3. Implement analytics and monitoring
4. Add unit and integration tests
5. Conduct security audits
6. Add legal compliance features

## 📞 Support

For questions and support:
- Check [SETUP_GUIDE.md](SETUP_GUIDE.md) for setup issues
- Review [PROJECT_README.md](PROJECT_README.md) for technical details
- Consult Firebase and AdMob documentation

## 🎉 Acknowledgments

Built with:
- [Jetpack Compose](https://developer.android.com/jetpack/compose)
- [Firebase](https://firebase.google.com/)
- [Google AdMob](https://admob.google.com/)
- [Material Design 3](https://m3.material.io/)
- [Kotlin Coroutines](https://kotlinlang.org/docs/coroutines-overview.html)
- [Hilt](https://dagger.dev/hilt/)

---

<div align="center">

**Built with ❤️ using Kotlin and Jetpack Compose**

⭐ Star this repo if you find it helpful!

</div>
