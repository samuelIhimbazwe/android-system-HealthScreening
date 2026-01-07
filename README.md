# Health Screening App 🏥

A modern, vibrant Android application for tracking student health screenings in schools and healthcare facilities.

![Version](https://img.shields.io/badge/version-1.0-blue)
![Android](https://img.shields.io/badge/platform-Android-green)
![Material Design](https://img.shields.io/badge/design-Material%203-purple)

## 📱 Overview

Health Screening is a comprehensive mobile application designed to help healthcare workers and school administrators track, manage, and monitor student health screenings efficiently. The app features a beautiful, modern UI with an attractive color scheme inspired by healthcare and wellness.

## ✨ Features

### Core Functionality
- 📊 **Dashboard**: Real-time statistics and screening trends
- 👥 **Student Management**: Add, view, and search student records
- 🏥 **Health Screenings**: Comprehensive screening forms with multiple health parameters
- 📋 **Referrals**: Track and manage student health referrals
- ⚙️ **Settings**: Customize app preferences, backup/restore data

### Health Screening Parameters
- Basic information (name, ID, class, gender)
- Physical measurements (height, weight)
- Vision screening (left/right eye)
- Hygiene assessment
- Deworming status
- Health observations and notes

### Data Management
- 📤 **Excel Export**: Generate reports for external use
- 💾 **Backup & Restore**: Secure local data backup
- 🔍 **Search & Filter**: Quick access to student records
- 📊 **Statistics**: Track screening completion and trends

## 🎨 Design

The app features a modern, healthcare-inspired color scheme:

### Primary Colors
- **Vibrant Blue** (#00B4D8): Main brand color
- **Teal** (#48CAE4): Supporting accent
- **Purple** (#7209B7): Action highlights

### Design Features
- ✅ Gradient toolbar (blue → teal → purple)
- ✅ Rounded corners on all buttons and cards
- ✅ Material 3 Design System
- ✅ Elevated cards with shadows
- ✅ Color-coded sections for easy navigation
- ✅ Icon-based bottom navigation

See [COLOR_PALETTE.md](COLOR_PALETTE.md) for complete color reference.  
See [DESIGN_GUIDE.md](DESIGN_GUIDE.md) for detailed design documentation.

## 🏗️ Tech Stack

- **Language**: Java
- **Min SDK**: Android 8.0 (API 26)
- **Target SDK**: Android 13+ (API 36)
- **Design**: Material Design 3
- **Database**: SQLite (via DatabaseHelper)
- **Export**: Apache POI for Excel generation

### Dependencies
- AndroidX AppCompat
- Material Components
- ConstraintLayout
- Apache POI (5.2.5) for Excel export

## 📂 Project Structure

```
app/
├── src/main/
│   ├── java/com/example/healthscreening/
│   │   ├── data/           # Data layer (DB, repositories)
│   │   │   ├── DatabaseHelper.java
│   │   │   ├── StudentRepository.java
│   │   │   ├── ReferralRepository.java
│   │   │   └── ReportExporter.java
│   │   ├── ui/             # UI layer (activities, fragments, adapters)
│   │   │   ├── MainActivity.java
│   │   │   ├── DashboardFragment.java
│   │   │   ├── StudentsFragment.java
│   │   │   ├── ScreeningFragment.java
│   │   │   ├── ReferralsFragment.java
│   │   │   ├── SettingsFragment.java
│   │   │   └── *Adapter.java
│   │   └── MainActivity.java
│   └── res/
│       ├── drawable/       # Gradients, backgrounds, icons
│       ├── layout/         # XML layouts for all screens
│       ├── menu/           # Bottom navigation menu
│       ├── values/
│       │   ├── colors.xml  # Complete color palette
│       │   ├── themes.xml  # Material 3 theme configuration
│       │   ├── styles.xml  # Reusable styles
│       │   └── strings.xml # App strings
│       └── xml/            # Backup rules, data extraction
```

## 🚀 Getting Started

### Prerequisites
- Android Studio Arctic Fox or later
- JDK 11 or later
- Android SDK with API 26+

### Installation

1. **Clone the repository**
   ```bash
   git clone <repository-url>
   cd HealthScreening
   ```

2. **Open in Android Studio**
   - File → Open → Select the project folder
   - Wait for Gradle sync to complete

3. **Build the project**
   ```bash
   ./gradlew assembleDebug
   ```

4. **Run on device/emulator**
   - Connect your Android device or start an emulator
   - Click Run (▶️) in Android Studio

## 📖 Usage

### Adding a Student
1. Navigate to **Students** tab
2. Tap **Add New Student** button
3. Fill in student information
4. Save the record

### Performing a Screening
1. Go to **Screening** tab
2. Select screening type (First/Follow-up)
3. Enter or select student
4. Complete all health parameters
5. Save the screening

### Managing Referrals
1. Open **Referrals** tab
2. Fill in referral form
3. Select referral type and add notes
4. Tap **Send Referral**
5. Track status in Referral History

### Generating Reports
1. Navigate to **Dashboard**
2. Tap **Generate Report**
3. Select date range (if applicable)
4. Report exports as Excel file

## 🎯 Prototype Features

This is a **prototype version** with the following focus:
- ✅ Complete UI/UX design with attractive colors
- ✅ All navigation flows implemented
- ✅ Core data structures in place
- ✅ Local database for persistence
- ✅ Excel export functionality
- ⏳ Network sync (future enhancement)
- ⏳ Cloud backup (future enhancement)
- ⏳ Multi-user support (future enhancement)

## 🎨 Customization

### Changing Colors
Edit `app/src/main/res/values/colors.xml` to customize the color scheme.

### Modifying Layouts
All layouts are in `app/src/main/res/layout/`. Edit XML files to adjust UI.

### Adding New Screening Parameters
1. Update `DatabaseHelper.java` to add columns
2. Modify form layouts in `activity_first_screening.xml`
3. Update data models and repositories

## 📝 License

This project is a prototype for educational and demonstration purposes.

## 🤝 Contributing

As this is a prototype, contributions are welcome for:
- UI/UX improvements
- Additional health screening parameters
- Enhanced data visualization
- Performance optimizations
- Bug fixes

## 📧 Contact

For questions or support, please create an issue in the repository.

## 🙏 Acknowledgments

- Material Design icons and components by Google
- Apache POI for Excel generation
- Color palette inspired by modern healthcare design trends

---

**Built with ❤️ using Android & Material Design 3**
