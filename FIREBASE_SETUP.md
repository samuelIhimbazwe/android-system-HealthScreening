# Firebase Setup Guide

## Step 1: Create Firebase Project

1. Go to [Firebase Console](https://console.firebase.google.com/)
2. Click "Add Project"
3. Name it "Health Screening" or your preferred name
4. Enable Google Analytics (optional)
5. Click "Create Project"

## Step 2: Register Android App

1. In Firebase Console, click the Android icon
2. Enter package name: `com.example.healthscreening`
3. Enter app nickname: "Health Screening App"
4. Leave SHA-1 blank for now (optional for Auth)
5. Click "Register app"

## Step 3: Download google-services.json

1. Click "Download google-services.json"
2. Copy the file to:
   ```
   C:\Users\papia\Downloads\HealthScreening\HealthScreening\app\google-services.json
   ```
3. **IMPORTANT**: Place it in the `app/` folder, NOT the root folder

## Step 4: Enable Firebase Services

### Realtime Database
1. In Firebase Console, go to "Build" → "Realtime Database"
2. Click "Create Database"
3. Choose location (us-central1 recommended)
4. Start in **test mode** for development
5. Rules for test mode:
```json
{
  "rules": {
    ".read": "auth != null",
    ".write": "auth != null"
  }
}
```

### Authentication
1. Go to "Build" → "Authentication"
2. Click "Get Started"
3. Enable "Email/Password" provider
4. Click "Save"

### Storage (Optional for photos)
1. Go to "Build" → "Storage"
2. Click "Get Started"
3. Start in test mode
4. Click "Done"

## Step 5: Production Security Rules

### Realtime Database Rules (After Testing)
```json
{
  "rules": {
    "patients": {
      "$patientId": {
        ".read": "auth != null",
        ".write": "auth != null && (
          !data.exists() || 
          data.child('createdBy').val() == auth.uid
        )"
      }
    },
    "observations": {
      "$obsId": {
        ".read": "auth != null",
        ".write": "auth != null"
      }
    },
    "encounters": {
      "$encounterId": {
        ".read": "auth != null",
        ".write": "auth != null"
      }
    },
    "users": {
      "$uid": {
        ".read": "auth.uid == $uid",
        ".write": "auth.uid == $uid"
      }
    }
  }
}
```

## Step 6: Database Structure

```
healthscreening-db/
├── patients/
│   └── {patientId}/
│       ├── id
│       ├── resourceType
│       ├── identifier[]
│       ├── name[]
│       ├── gender
│       ├── birthDate
│       ├── schoolId
│       ├── className
│       └── createdAt
├── observations/
│   └── {observationId}/
│       ├── id
│       ├── resourceType
│       ├── subject (patientId)
│       ├── code{}
│       ├── valueQuantity{}
│       ├── valueString
│       └── effectiveDateTime
├── encounters/
│   └── {encounterId}/
│       ├── id
│       ├── resourceType
│       ├── status
│       ├── class
│       ├── subject (patientId)
│       ├── period{}
│       └── participant[]
├── immunizations/
│   └── {immunizationId}/
│       ├── id
│       ├── resourceType
│       ├── status
│       ├── vaccineCode{}
│       ├── patient (patientId)
│       └── occurrenceDateTime
└── users/
    └── {userId}/
        ├── email
        ├── displayName
        ├── role
        └── createdAt
```

## Step 7: Test Connection

After placing google-services.json in app/ folder:
1. Sync Gradle files in Android Studio
2. Build the project
3. Run the app
4. Check Firebase Console for connections

## Troubleshooting

### "google-services.json not found"
- Make sure file is in `app/` folder, not root
- File name must be exactly `google-services.json`
- Sync Gradle again

### "Failed to connect to Firebase"
- Check internet connection
- Verify package name matches in google-services.json
- Check Firebase Console for project status

### "Permission denied"
- Update Database Rules to allow read/write
- Make sure user is authenticated
- Check auth token is valid

## Next Steps

After Firebase is set up:
1. Create a test user account
2. Test adding a patient
3. Test adding observations
4. Verify data in Firebase Console
5. Test offline sync
6. Update security rules for production

## Support

For issues:
- Check Firebase Console logs
- Enable debug logging in Android Studio
- Review Logcat for error messages
