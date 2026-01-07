# Health Screening App - Color Palette Reference

## 🎨 Quick Color Reference

### Primary Healthcare Colors
```
Primary Blue:       #00B4D8  ██████████  Main brand, headers, primary buttons
Primary Blue Dark:  #0096C7  ██████████  Emphasis, status bar
Primary Blue Light: #90E0EF  ██████████  Backgrounds, subtle highlights
Secondary Teal:     #48CAE4  ██████████  Supporting color
```

### Vibrant Accent Colors
```
Accent Purple:      #7209B7  ██████████  Special actions (Generate Report, Send Referral)
Accent Purple Lt:   #B5179E  ██████████  Lighter variant
Accent Pink:        #F72585  ██████████  Warnings, important alerts
Accent Green:       #06FFA5  ██████████  Success, completion
Accent Yellow:      #FFD60A  ██████████  Pending, in-progress
```

### Neutral & Background
```
Surface Light:      #F8F9FA  ██████████  Main app background
Surface White:      #FFFFFF  ██████████  Cards, elevated surfaces
Text Primary:       #023047  ██████████  Main text
Text Secondary:     #6C757D  ██████████  Supporting text
```

## 🎯 Color Usage Guide

| Element | Color | Hex Code |
|---------|-------|----------|
| Toolbar Gradient | Blue → Teal → Purple | Multi-color |
| Dashboard Cards | White w/ shadows | #FFFFFF |
| Dashboard Title | Primary Blue | #00B4D8 |
| Section Headers | Primary Blue | #00B4D8 |
| Primary Buttons | Primary Blue | #00B4D8 |
| Action Buttons | Accent Purple | #7209B7 |
| Success Indicators | Accent Green | #06FFA5 |
| Pending Status | Accent Yellow | #FFD60A |
| Warning/Error | Accent Pink | #F72585 |
| Progress Bars | Accent Green | #06FFA5 |
| Navigation Icons | Primary Blue | #00B4D8 |
| Body Text | Text Primary | #023047 |
| Supporting Text | Text Secondary | #6C757D |

## 🎭 Theme Combinations

### Dashboard Theme
- Title: Primary Blue (#00B4D8)
- Statistics Card: Purple accent (#7209B7)
- Trends Card: Secondary Teal (#48CAE4)
- Progress: Accent Green (#06FFA5)

### Student Section
- Headers: Primary Blue (#00B4D8)
- Cards: White (#FFFFFF) with subtle shadows
- Add Button: Primary Blue (#00B4D8) with icon

### Screening Forms
- Background: Surface Light (#F8F9FA)
- Title: Primary Blue (#00B4D8)
- Save Button: Primary Blue (#00B4D8)
- Report Button: Accent Purple (#7209B7)

### Referrals
- Title: Primary Blue (#00B4D8)
- Section Headers: Accent Purple (#7209B7) / Teal (#48CAE4)
- Send Button: Accent Purple (#7209B7)
- Status Badges: Yellow (pending) / Green (completed)

### Settings
- Title: Primary Blue (#00B4D8)
- QR Button: Primary Blue (#00B4D8)
- Backup Button: Secondary Teal (#48CAE4)

## 💡 Design Tips

1. **Consistency**: Use Primary Blue for all main headers
2. **Hierarchy**: Purple for important actions, Teal for supporting features
3. **Status**: Yellow (pending), Green (success), Pink (warning)
4. **Contrast**: Always ensure text has sufficient contrast (WCAG AA minimum)
5. **Gradients**: Use sparingly (toolbar) for maximum impact
6. **Elevation**: Cards at 6dp, Bottom nav at 8dp

## 🚀 Getting Started

All colors are defined in:
- `app/src/main/res/values/colors.xml`

Gradients and backgrounds:
- `app/src/main/res/drawable/bg_*.xml`

Themes:
- `app/src/main/res/values/themes.xml`

Styles:
- `app/src/main/res/values/styles.xml`
