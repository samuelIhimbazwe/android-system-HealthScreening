# Quick Start Guide - Health Screening App

## 🚀 5-Minute Setup

### Prerequisites
- ✅ Android Studio (latest version)
- ✅ JDK 11 or higher
- ✅ Android device or emulator (API 26+)

### Setup Steps

1. **Open Project**
   ```
   File → Open → Select HealthScreening folder
   ```

2. **Wait for Gradle Sync**
   - Android Studio will automatically sync dependencies
   - This may take 2-3 minutes on first run

3. **Run the App**
   - Click the green Run button (▶️)
   - Select your device/emulator
   - App will install and launch

## 📱 First Run Experience

### Welcome Screen (Onboarding)
- Beautiful gradient background (blue → teal → purple)
- Swipe through introduction screens
- Tap "Next" to progress, "Skip" to jump to app

### Main Interface (5 Tabs)

#### 🏠 Dashboard
- **Welcome message** in vibrant blue
- **Statistics cards** showing:
  - Total students
  - Total screenings
  - Weekly progress (with green progress bar)
- **Referral summary** in purple
- **Screening trends** in teal
- **Generate Report** button (purple)

#### 👥 Students
- **Search bar** at top
- **Student list** with clean white cards
- **Add New Student** button (blue with + icon)
- Tap any student to view details

#### 🏥 Screening
- Choose **First Screening** or **Follow-Up**
- Forms with Material Design inputs
- Color-coded buttons:
  - **Save Student** (blue)
  - **Add Another Student** (outlined)
  - **Generate Report** (purple)

#### 📋 Referrals
- **Filter buttons**: All / Pending / Completed
- **Create Referral** form (purple header)
- Fill in student info, type, and notes
- **Send Referral** button (purple)
- **Referral History** list (teal header)

#### ⚙️ Settings
- **Dark Mode** toggle
- **QR Codes** button (blue)
- **Backup & Restore** button (teal)

## 🎨 Color Guide at a Glance

| Color | Hex Code | Usage |
|-------|----------|-------|
| 🔵 Blue | #00B4D8 | Headers, primary actions |
| 🟣 Purple | #7209B7 | Important actions |
| 🟢 Green | #06FFA5 | Success, completed |
| 🟡 Yellow | #FFD60A | Pending, in-progress |
| 🔴 Pink | #F72585 | Warnings, errors |

## 📝 Testing the Prototype

### Add a Student
1. Tap **Students** tab
2. Tap **Add New Student**
3. Fill in: Name, ID, Class, Gender
4. Add health observations
5. Enter height, weight, vision
6. Check hygiene/deworming boxes
7. Tap **Save Student**

### Perform a Screening
1. Tap **Screening** tab
2. Choose **First Screening**
3. Follow same steps as "Add a Student"
4. Data is saved to local database

### Create a Referral
1. Tap **Referrals** tab
2. Enter Student ID and Name
3. Add referral type (e.g., "Eye Specialist")
4. Add notes about the referral
5. Tap **Send Referral**
6. View in Referral History below

### Generate Report
1. Go to **Dashboard**
2. Scroll to bottom
3. Tap **Generate Report** (purple button)
4. Excel file will be created
5. (Check app data folder for export)

## 🎯 Key Features to Notice

### Visual Design
- ✨ **Gradient toolbar** - Blue to purple gradient
- 🎴 **Rounded cards** - All cards have 16dp rounded corners
- 🔘 **Rounded buttons** - All buttons have 12dp rounded corners
- 📊 **Color-coded sections** - Each section has its theme color
- 🎨 **Elevation & shadows** - Cards float above background

### User Experience
- 📱 **Bottom navigation** - 5 tabs with icons
- 🔍 **Search functionality** - Quick student lookup
- 📈 **Progress tracking** - Visual progress bars
- 💾 **Local database** - All data persists
- 📤 **Export capability** - Generate Excel reports

### Material Design 3
- ✅ Latest design system
- ✅ Proper spacing and typography
- ✅ Accessibility considerations
- ✅ Consistent animations
- ✅ Touch target sizes

## 🔧 Troubleshooting

### Gradle Sync Failed
```
Solution: File → Invalidate Caches → Restart
```

### App Won't Build
```
Solution: Build → Clean Project → Rebuild Project
```

### Colors Look Different
```
Check: Device is not in Dark Mode
Check: app/src/main/res/values/colors.xml matches documentation
```

### Java Not Found
```
Solution: Install JDK 11+
Set JAVA_HOME environment variable
Restart Android Studio
```

## 📚 Learn More

- **Full Documentation**: See [README.md](README.md)
- **Color Palette**: See [COLOR_PALETTE.md](COLOR_PALETTE.md)
- **Design Guide**: See [DESIGN_GUIDE.md](DESIGN_GUIDE.md)
- **All Changes**: See [PROTOTYPE_ENHANCEMENTS.md](PROTOTYPE_ENHANCEMENTS.md)

## 💡 Tips & Tricks

### Customizing Colors
1. Open `app/src/main/res/values/colors.xml`
2. Change hex values for any color
3. Rebuild project
4. Colors update throughout app

### Modifying Layouts
1. Find layout in `app/src/main/res/layout/`
2. Edit XML in Android Studio
3. Use Design view for visual editing
4. Preview shows real-time changes

### Testing on Real Device
1. Enable Developer Options on Android device
2. Enable USB Debugging
3. Connect via USB
4. Device appears in Android Studio
5. Run app directly on device

## 🎉 You're Ready!

The prototype is complete with:
- ✅ Beautiful, modern UI
- ✅ Attractive color scheme
- ✅ All screens styled
- ✅ Navigation working
- ✅ Database structure ready
- ✅ Full documentation

Now you can:
- 📱 Demo the prototype
- 🎨 Customize the design
- 💻 Add backend functionality
- 🚀 Deploy to production

**Enjoy exploring the Health Screening app!** 🏥✨
