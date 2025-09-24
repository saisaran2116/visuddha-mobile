# Viśuddha - Ayurvedic Herb Collection Tracker

A modern, user-friendly Android mobile application designed for farmers and wild collectors to trace Ayurvedic herb collection events with geo-tagging, photo capture, and blockchain integration for regulatory compliance.

## 🌿 Features

### Core Functionality
- **Herb Collection Tracking**: Record geo-tagged herb collection events with photos and quality data
- **Offline-First Design**: Works seamlessly with intermittent internet connectivity
- **Multi-Language Support**: Available in English and Hindi for rural users
- **Blockchain Integration**: Secure data sync to permissioned blockchain network
- **User-Friendly Interface**: Clean, intuitive UI optimized for low technical literacy users

### Key Screens
1. **Splash Screen**: Quick fade-in with Viśuddha logo and green leaf icon
2. **Authentication**: Simple login/registration with role selection (Farmer/Wild Collector)
3. **Dashboard**: Large, accessible buttons for main actions with connectivity status
4. **Collection Flow**: 5-step process for recording herb collections
5. **History & Records**: View previous collections with sync status
6. **Profile & Settings**: User management and app configuration

## 🎨 Design System

### Brand Colors
- **Primary**: Deep Green (#2E7D32) - Nature, health, and trust
- **Secondary**: Soft Beige (#F5F2E7) - Background color
- **Accent**: Orange (#FF9800) - Action buttons
- **Text**: Dark Charcoal (#333333) - Primary text
- **Borders**: Light Grey (#E0E0E0) - UI elements

### Typography
- Clean sans-serif fonts for clarity and readability
- Optimized for outdoor viewing conditions
- Consistent spacing and hierarchy

### UX Principles
- Large touch targets (minimum 48dp) for accessibility
- Gesture navigation and simple button layouts
- Offline-first experience with visual sync feedback
- Smooth animations and transitions
- Color-coded status indicators

## 🏗️ Architecture

### Technology Stack
- **UI Framework**: Jetpack Compose
- **Architecture**: MVVM with Repository pattern
- **Database**: Room for offline storage
- **Networking**: Retrofit with OkHttp
- **Navigation**: Navigation Compose
- **Image Loading**: Coil
- **Permissions**: Accompanist Permissions
- **Location**: Google Play Services Location
- **Camera**: CameraX

### Project Structure
```
app/src/main/java/com/example/ayurchain/
├── data/
│   ├── database/          # Room database setup
│   └── model/            # Data models
├── navigation/           # Navigation setup
├── ui/
│   ├── components/       # Reusable UI components
│   ├── screens/          # Screen implementations
│   └── theme/           # App theming
└── utils/               # Utility functions
```

## 📱 User Flow

### Collection Process
1. **Select Herb Species**: Choose from approved list with search
2. **Capture Location**: Auto-fetch GPS with manual override option
3. **Take Photos**: Minimum one required with gallery preview
4. **Input Quality Metrics**: Moisture percentage, quantity, notes
5. **Review & Submit**: Summary with blockchain submission

### Offline Capabilities
- Store collections locally when offline
- Visual indicators for sync status
- Automatic retry when connection restored
- Queue management for pending uploads

## 🔧 Setup & Installation

### Prerequisites
- Android Studio Arctic Fox or later
- Android SDK 24+ (Android 7.0)
- Kotlin 1.8+

### Installation Steps
1. Clone the repository
2. Open in Android Studio
3. Sync Gradle files
4. Build and run on device/emulator

### Required Permissions
- `INTERNET` - Network connectivity
- `ACCESS_FINE_LOCATION` - GPS location
- `ACCESS_COARSE_LOCATION` - Network location
- `CAMERA` - Photo capture
- `READ_EXTERNAL_STORAGE` - File access
- `WRITE_EXTERNAL_STORAGE` - File storage

## 🌐 Localization

The app supports multiple languages:
- **English** (default)
- **Hindi** (हिंदी)

Language can be changed in Profile > Language Settings.

## 🔒 Security & Privacy

- Data encryption for all user inputs
- Secure blockchain integration
- Local data protection
- User authentication and authorization

## 🚀 Future Enhancements

- SMS sync fallback for areas with poor internet
- QR code scanning for batch operations
- Advanced analytics and reporting
- Integration with government databases
- Weather data integration
- Market price tracking

## 📄 License

This project is licensed under the MIT License - see the LICENSE file for details.

## 🤝 Contributing

1. Fork the repository
2. Create a feature branch
3. Commit your changes
4. Push to the branch
5. Create a Pull Request

## 📞 Support

For support and questions:
- Email: support@visuddha.com
- Documentation: [docs.visuddha.com](https://docs.visuddha.com)

---

**Viśuddha** - Trace Your Herbs, Trust Your Source 🌿
