# Viśuddha App Wireframes

## App Flow Overview

```
Splash Screen → Login/Register → Dashboard → Collection Flow → History/Profile
```

## Screen Wireframes

### 1. Splash Screen
```
┌─────────────────────────────────┐
│                                 │
│            🌿                   │
│        (Green Circle)           │
│                                 │
│         Viśuddha                │
│   Trace Your Herbs, Trust       │
│        Your Source              │
│                                 │
│         [Loading...]            │
│                                 │
└─────────────────────────────────┘
```

### 2. Login Screen
```
┌─────────────────────────────────┐
│  ← Viśuddha                     │
│                                 │
│            🌿                   │
│                                 │
│      Welcome to Viśuddha        │
│        Sign in to continue      │
│                                 │
│  ┌─────────────────────────────┐ │
│  │ 📧 Email                    │ │
│  └─────────────────────────────┘ │
│                                 │
│  ┌─────────────────────────────┐ │
│  │ 🔒 Password          👁     │ │
│  └─────────────────────────────┘ │
│                                 │
│  ┌─────────────────────────────┐ │
│  │        LOGIN                │ │
│  └─────────────────────────────┘ │
│                                 │
│    Don't have an account?       │
│           Register              │
└─────────────────────────────────┘
```

### 3. Dashboard Screen
```
┌─────────────────────────────────┐
│  Viśuddha ● (Online)     👤     │
│                                 │
│  ┌─────────────────────────────┐ │
│  │ Welcome back!               │ │
│  │ Ready to record your next   │ │
│  │ herb collection?            │ │
│  └─────────────────────────────┘ │
│                                 │
│  Quick Actions                  │
│                                 │
│  ┌─────────────┐ ┌─────────────┐ │
│  │     ➕      │ │    ☁️📤     │ │
│  │   New       │ │  Pending    │ │
│  │ Collection  │ │  Uploads    │ │
│  │             │ │     (3)     │ │
│  └─────────────┘ └─────────────┘ │
│                                 │
│  ┌─────────────┐ ┌─────────────┐ │
│  │    📊       │ │    ⚙️       │ │
│  │  History    │ │  Profile    │ │
│  │             │ │             │ │
│  └─────────────┘ └─────────────┘ │
│                                 │
│  Recent Activity                │
│  ┌─────────────────────────────┐ │
│  │ No recent collections       │ │
│  │ Start by recording your     │ │
│  │ first herb collection       │ │
│  └─────────────────────────────┘ │
└─────────────────────────────────┘
```

### 4. Collection Flow - Step 1
```
┌─────────────────────────────────┐
│  ← New Collection               │
│                                 │
│  Step 1 of 5                    │
│  ████████░░ 80%                 │
│                                 │
│  ┌─────────────────────────────┐ │
│  │     Select Herb Species     │ │
│  │                             │ │
│  │ Select the herb species     │ │
│  │ you are collecting          │ │
│  │                             │ │
│  │ ┌─────────────────────────┐ │ │
│  │ │ 🔍 Search herbs...      │ │ │
│  │ └─────────────────────────┘ │ │
│  │                             │ │
│  │ • Tulsi (Holy Basil)        │ │
│  │ • Ashwagandha               │ │
│  │ • Neem                      │ │
│  │ • Amla                      │ │
│  └─────────────────────────────┘ │
│                                 │
│  ┌─────────────┐ ┌─────────────┐ │
│  │    Back     │ │    Next     │ │
│  └─────────────┘ └─────────────┘ │
└─────────────────────────────────┘
```

### 5. Collection Flow - Step 2
```
┌─────────────────────────────────┐
│  ← New Collection               │
│                                 │
│  Step 2 of 5                    │
│  ████████░░ 80%                 │
│                                 │
│  ┌─────────────────────────────┐ │
│  │     Capture Location        │ │
│  │                             │ │
│  │ Capture your current        │ │
│  │ location for traceability   │ │
│  │                             │ │
│  │ ┌─────────────────────────┐ │ │
│  │ │ 📍 Getting location...  │ │ │
│  │ │                         │ │ │
│  │ │ Latitude: 28.6139°N     │ │ │
│  │ │ Longitude: 77.2090°E    │ │ │
│  │ │                         │ │ │
│  │ │ [Map Preview]           │ │ │
│  │ └─────────────────────────┘ │ │
│  │                             │ │
│  │ [Manual Location Entry]     │ │
│  └─────────────────────────────┘ │
│                                 │
│  ┌─────────────┐ ┌─────────────┐ │
│  │    Back     │ │    Next     │ │
│  └─────────────┘ └─────────────┘ │
└─────────────────────────────────┘
```

### 6. Collection Flow - Step 3
```
┌─────────────────────────────────┐
│  ← New Collection               │
│                                 │
│  Step 3 of 5                    │
│  ████████░░ 80%                 │
│                                 │
│  ┌─────────────────────────────┐ │
│  │       Take Photos           │ │
│  │                             │ │
│  │ Take photos of the          │ │
│  │ collected herbs             │ │
│  │                             │ │
│  │ ┌─────────────────────────┐ │ │
│  │ │     📷 Camera           │ │ │
│  │ │                         │ │ │
│  │ │   [Camera Preview]      │ │ │
│  │ │                         │ │ │
│  │ │ [Capture] [Gallery]     │ │ │
│  │ └─────────────────────────┘ │ │
│  │                             │ │
│  │ Photos: 2/5                 │ │
│  │ [Photo 1] [Photo 2] [+]     │ │
│  └─────────────────────────────┘ │
│                                 │
│  ┌─────────────┐ ┌─────────────┐ │
│  │    Back     │ │    Next     │ │
│  └─────────────┘ └─────────────┘ │
└─────────────────────────────────┘
```

### 7. Collection Flow - Step 4
```
┌─────────────────────────────────┐
│  ← New Collection               │
│                                 │
│  Step 4 of 5                    │
│  ████████░░ 80%                 │
│                                 │
│  ┌─────────────────────────────┐ │
│  │     Quality Metrics         │ │
│  │                             │ │
│  │ Enter quality metrics       │ │
│  │ and notes                   │ │
│  │                             │ │
│  │ Moisture %                  │ │
│  │ ┌─────────────────────────┐ │ │
│  │ │ 15.5                    │ │ │
│  │ └─────────────────────────┘ │ │
│  │                             │ │
│  │ Quantity (kg)               │ │
│  │ ┌─────────────────────────┐ │ │
│  │ │ 2.5                     │ │ │
│  │ └─────────────────────────┘ │ │
│  │                             │ │
│  │ Notes                       │ │
│  │ ┌─────────────────────────┐ │ │
│  │ │ Fresh leaves, good      │ │ │
│  │ │ quality...              │ │ │
│  │ └─────────────────────────┘ │ │
│  └─────────────────────────────┘ │
│                                 │
│  ┌─────────────┐ ┌─────────────┐ │
│  │    Back     │ │    Next     │ │
│  └─────────────┘ └─────────────┘ │
└─────────────────────────────────┘
```

### 8. Collection Flow - Step 5
```
┌─────────────────────────────────┐
│  ← New Collection               │
│                                 │
│  Step 5 of 5                    │
│  ██████████ 100%                │
│                                 │
│  ┌─────────────────────────────┐ │
│  │     Review & Submit         │ │
│  │                             │ │
│  │ Review your collection      │ │
│  │ and submit                  │ │
│  │                             │ │
│  │ Herb: Tulsi (Holy Basil)    │ │
│  │ Location: Farm Plot A       │ │
│  │ Photos: 3                   │ │
│  │ Moisture: 15.5%             │ │
│  │ Quantity: 2.5 kg            │ │
│  │ Notes: Fresh leaves...      │ │
│  │                             │ │
│  │ [View Photos] [Edit]        │ │
│  └─────────────────────────────┘ │
│                                 │
│  ┌─────────────┐ ┌─────────────┐ │
│  │    Back     │ │   Submit    │ │
│  └─────────────┘ └─────────────┘ │
└─────────────────────────────────┘
```

### 9. History Screen
```
┌─────────────────────────────────┐
│  ← History                      │
│                                 │
│  ┌─────────────────────────────┐ │
│  │ Tulsi (Holy Basil)    ✅    │ │
│  │ Farm Plot A                 │ │
│  │ 2024-01-15          Retry   │ │
│  └─────────────────────────────┘ │
│                                 │
│  ┌─────────────────────────────┐ │
│  │ Ashwagandha          ⏳     │ │
│  │ Wild Collection Area        │ │
│  │ 2024-01-14          Retry   │ │
│  └─────────────────────────────┘ │
│                                 │
│  ┌─────────────────────────────┐ │
│  │ Neem                ❌      │ │
│  │ Farm Plot B                 │ │
│  │ 2024-01-13          Retry   │ │
│  └─────────────────────────────┘ │
└─────────────────────────────────┘
```

### 10. Profile Screen
```
┌─────────────────────────────────┐
│  ← Profile & Settings           │
│                                 │
│  ┌─────────────────────────────┐ │
│  │            👤               │ │
│  │                             │ │
│  │        John Farmer          │ │
│  │   john.farmer@example.com   │ │
│  │                             │ │
│  │        [Farmer]             │ │
│  └─────────────────────────────┘ │
│                                 │
│  ┌─────────────────────────────┐ │
│  │ 👤 Personal Information  >  │ │
│  └─────────────────────────────┘ │
│  ┌─────────────────────────────┐ │
│  │ 🌐 Language Settings     >  │ │
│  └─────────────────────────────┘ │
│  ┌─────────────────────────────┐ │
│  │ 🔄 Sync Settings         >  │ │
│  └─────────────────────────────┘ │
│  ┌─────────────────────────────┐ │
│  │ ❓ Help & Support        >  │ │
│  └─────────────────────────────┘ │
│  ┌─────────────────────────────┐ │
│  │ ℹ️ About                 >  │ │
│  └─────────────────────────────┘ │
│  ┌─────────────────────────────┐ │
│  │ 🚪 Logout                >  │ │
│  └─────────────────────────────┘ │
└─────────────────────────────────┘
```

## Status Indicators

### Connectivity Status
- 🟢 Online - Connected to internet
- 🔴 Offline - No internet connection

### Sync Status
- ✅ Synced - Successfully uploaded to blockchain
- ⏳ Pending - Waiting to sync
- ❌ Error - Failed to sync
- 🔄 Syncing - Currently uploading

## Color Coding
- **Green**: Success, synced, primary actions
- **Orange**: Pending, warnings, secondary actions
- **Red**: Errors, destructive actions
- **Blue**: Information, links
- **Gray**: Disabled, secondary text
