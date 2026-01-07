# Health Screening App - Design Guide

## Color Palette

This app uses a modern, vibrant healthcare-inspired color scheme designed to be both professional and energetic.

### Primary Colors (Healthcare Blue/Teal)
- **Primary Blue**: `#00B4D8` - Main brand color, used for headers and primary actions
- **Primary Blue Dark**: `#0096C7` - Darker variant for emphasis
- **Primary Blue Light**: `#90E0EF` - Lighter tint for backgrounds and accents
- **Secondary Teal**: `#48CAE4` - Supporting color for variety
- **Secondary Teal Dark**: `#00B4D8` - Darker teal variant

### Accent Colors (Vibrant and Energetic)
- **Accent Purple**: `#7209B7` - For special actions and highlights
- **Accent Purple Light**: `#B5179E` - Lighter purple variant
- **Accent Orange/Pink**: `#F72585` - Warning states and attention-grabbing elements
- **Accent Green**: `#06FFA5` - Success states and positive indicators
- **Accent Yellow**: `#FFD60A` - Pending states and cautionary indicators

### Background & Surface Colors
- **Surface Light**: `#F8F9FA` - Main background color
- **Surface White**: `#FFFFFF` - Card backgrounds
- **Surface Dark**: `#023047` - Dark mode elements
- **Surface Gradient Start**: `#CAF0F8` - For gradient effects
- **Surface Gradient End**: `#ADE8F4` - For gradient effects

### Text Colors
- **Text Primary**: `#023047` - Main text color
- **Text Secondary**: `#6C757D` - Secondary/supporting text
- **Text Light**: `#ADB5BD` - Disabled or less important text
- **Text White**: `#FFFFFF` - Text on dark backgrounds

### Status Colors
- **Pending**: `#FFD60A` (Yellow) - Items awaiting action
- **Completed**: `#06FFA5` (Green) - Finished items
- **Warning**: `#F72585` (Pink) - Error or attention needed
- **Info**: `#48CAE4` (Teal) - Informational states
- **Success**: `#06D6A0` (Green) - Successful operations

## Key Features

### Visual Elements
1. **Gradient Toolbar**: Uses a beautiful gradient from blue to teal to purple
2. **Rounded Corners**: All buttons (12dp radius) and cards (16dp radius) have soft, rounded corners
3. **Elevated Cards**: Material cards with 6dp elevation for depth
4. **Colorful Buttons**: Each section uses thematically appropriate colors
5. **Modern Typography**: Bold headers (24sp) with clear hierarchy

### Navigation
- **Bottom Navigation**: Clean white background with colored icons
- **5 Main Sections**: Dashboard, Students, Screening, Referrals, Settings
- Icons for each navigation item for quick recognition

### Screens

#### Dashboard
- Welcome message in primary blue
- Cards showing:
  - Student statistics (blue theme)
  - Referral information (purple theme)
  - Weekly trends (teal theme)
- Progress bars with green completion color
- Generate Report button in accent purple

#### Students
- Search functionality
- Student cards with clean, minimal design
- Add New Student button with icon in primary blue

#### Screening
- Comprehensive form with Material Design text inputs
- Gradient background for visual appeal
- Three action buttons:
  - Save Student (primary blue)
  - Add Another (outlined)
  - Generate Report (purple)

#### Referrals
- Filter buttons for All/Pending/Completed
- Create referral form
- History list with status indicators
- Send Referral button in accent purple

#### Settings
- Dark mode toggle
- QR Codes button (primary blue)
- Backup & Restore button (secondary teal)

## Design Principles

1. **Healthcare-Focused**: Blues and teals evoke trust and professionalism
2. **Vibrant Accents**: Purple and pink add energy without compromising professionalism
3. **Clear Hierarchy**: Color-coded sections help users navigate intuitively
4. **Accessibility**: High contrast ratios ensure readability
5. **Modern Material Design**: Follows Material 3 guidelines with custom theming

## Implementation Notes

- All colors are defined in `colors.xml`
- Themes configured in `themes.xml` with Material 3
- Reusable styles in `styles.xml`
- Gradient drawables in `drawable/` folder
- Consistent button styling across the app
- All measurements use dp for consistency across devices

## Future Enhancements

- Custom illustrations for onboarding screens
- Animated transitions between screens
- Custom app icon matching the color scheme
- Dark mode theme variant
- Data visualization charts using the chart color palette
