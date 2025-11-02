# AdCash Pro - Android Money Earning App

A modern Android application built with Kotlin and Jetpack Compose where users can earn real money by watching rewarded video ads.

## 🚀 Features

### Core Functionality
- **User Authentication**: Email/password and Google Sign-In via Firebase Auth
- **Rewarded Ads**: Integration with Google AdMob for rewarded video ads
- **Earnings Tracking**: Real-time balance updates and transaction history
- **Daily Streaks**: Bonus earnings for consecutive daily usage
- **Withdrawal System**: Multiple payment methods (PayPal, Bank Transfer, Crypto, Gift Cards)
- **Referral Program**: Share referral codes to earn additional income
- **User Profile**: Comprehensive statistics and account management

### Technical Features
- **Modern UI**: Material Design 3 with beautiful gradients and animations
- **MVVM Architecture**: Clean separation of concerns
- **Reactive Programming**: Kotlin Coroutines and Flow
- **Dependency Injection**: Hilt for dependency management
- **Firebase Backend**: Firestore for data storage, Auth for authentication
- **Type-Safe Navigation**: Jetpack Navigation Compose

## 📱 Screenshots

The app includes:
1. **Splash Screen**: Animated app logo with gradient background
2. **Authentication**: Clean sign-in/sign-up interface
3. **Home Screen**: Balance card, daily streak, available ads counter
4. **Earnings Screen**: Transaction history with filters
5. **Profile Screen**: User stats, referral code, settings
6. **Withdraw Screen**: Payment method selection and withdrawal requests

## 🛠️ Tech Stack

- **Language**: Kotlin
- **UI Framework**: Jetpack Compose
- **Architecture**: MVVM (Model-View-ViewModel)
- **Dependency Injection**: Hilt
- **Backend**: Firebase (Auth, Firestore)
- **Ad Network**: Google AdMob
- **Navigation**: Jetpack Navigation Compose
- **Async**: Kotlin Coroutines & Flow

## 📦 Project Structure

```
app/
├── src/main/
│   ├── java/com/adcashpro/app/
│   │   ├── data/
│   │   │   ├── model/          # Data classes (User, Transaction, etc.)
│   │   │   └── repository/     # Repository layer for data operations
│   │   ├── di/                 # Hilt dependency injection modules
│   │   ├── navigation/         # Navigation graph and routes
│   │   ├── ui/
│   │   │   ├── components/     # Reusable UI components
│   │   │   ├── screens/        # App screens
│   │   │   └── theme/          # Material Design 3 theme
│   │   ├── utils/              # Utility classes (AdManager)
│   │   ├── viewmodel/          # ViewModels for each screen
│   │   ├── AdCashProApp.kt     # Application class
│   │   └── MainActivity.kt     # Main activity
│   └── res/                    # Resources (strings, themes, etc.)
└── build.gradle.kts
```

## 🔧 Setup Instructions

### Prerequisites
1. Android Studio Hedgehog or later
2. JDK 17
3. Android SDK 34
4. Firebase project

### Firebase Setup
1. Create a new Firebase project at [Firebase Console](https://console.firebase.google.com/)
2. Add an Android app to your Firebase project
3. Download `google-services.json` and replace the placeholder file in `app/`
4. Enable Authentication (Email/Password and Google Sign-In)
5. Create a Firestore database with the following collections:
   - `users`
   - `transactions`
   - `withdrawals`

### AdMob Setup
1. Create an AdMob account at [AdMob Console](https://apps.admob.com/)
2. Create a new app and add a Rewarded Ad unit
3. Replace the test Ad Unit ID in `AdManager.kt` with your production ID
4. Update the AdMob App ID in `AndroidManifest.xml`

### Build & Run
1. Clone the repository
2. Open the project in Android Studio
3. Sync Gradle files
4. Configure Firebase and AdMob as described above
5. Build and run on an emulator or physical device

```bash
./gradlew assembleDebug
```

## 💰 Monetization Model

### Revenue Sources
1. **Ad Revenue**: Primary income from AdMob rewarded ads
2. **User Payouts**: Users earn $0.05 base per ad watched
3. **Streak Bonuses**: Additional $0.01 per day of streak (max $0.10)
4. **Referral System**: Bonus earnings for referring new users

### Payout Structure
- **Base Reward**: $0.05 per ad
- **Daily Limit**: 50 ads per user per day
- **Minimum Withdrawal**: $10.00
- **Processing Time**: 3-5 business days

## 🔐 Security Considerations

1. **Firebase Security Rules**: Implement proper Firestore security rules
2. **Payment Verification**: Manual review of withdrawal requests
3. **Fraud Prevention**: Rate limiting, device fingerprinting
4. **Data Encryption**: All sensitive data encrypted in transit
5. **API Keys**: Never commit real API keys to version control

## 📊 Database Schema

### Users Collection
```kotlin
{
  uid: String
  email: String
  displayName: String
  balance: Double
  totalEarnings: Double
  adsWatched: Int
  dailyStreak: Int
  referralCode: String
  createdAt: Long
}
```

### Transactions Collection
```kotlin
{
  id: String
  userId: String
  type: TransactionType
  amount: Double
  description: String
  timestamp: Long
  status: TransactionStatus
}
```

### Withdrawals Collection
```kotlin
{
  id: String
  userId: String
  amount: Double
  paymentMethod: PaymentMethod
  paymentDetails: String
  status: WithdrawalStatus
  requestedAt: Long
}
```

## 🚀 Future Enhancements

1. **Push Notifications**: Notify users of new ads and earnings
2. **Leaderboards**: Gamification with top earners
3. **Achievements**: Badges and rewards for milestones
4. **Social Sharing**: Share earnings on social media
5. **Multiple Ad Networks**: Integrate additional ad providers
6. **In-App Purchases**: Premium features and ad-free experience
7. **Analytics**: Detailed user behavior tracking
8. **A/B Testing**: Optimize user experience and earnings

## 📝 License

This project is for demonstration purposes. Ensure compliance with:
- Google AdMob policies
- Firebase terms of service
- Local regulations regarding money-earning apps
- Payment processing regulations

## ⚠️ Important Notes

1. **Test Mode**: The app uses AdMob test ads by default
2. **Production**: Replace test IDs with production IDs before release
3. **Legal Compliance**: Consult legal counsel for money-earning apps
4. **Payment Processing**: Implement secure payment verification
5. **User Verification**: Add KYC/AML compliance for withdrawals

## 🤝 Contributing

This is a demonstration project. For production use:
1. Implement proper backend with Cloud Functions
2. Add comprehensive error handling
3. Implement analytics and monitoring
4. Add unit and integration tests
5. Conduct security audits

## 📧 Support

For issues or questions:
1. Check Firebase and AdMob documentation
2. Review Android development best practices
3. Consult Jetpack Compose guidelines

---

**Built with ❤️ using Kotlin and Jetpack Compose**
