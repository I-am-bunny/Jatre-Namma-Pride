# Jatre – Namma Pride 🛕
### Android App | Digital Guide to the Village Fair

---

## How to Open in Android Studio

1. **Unzip** the project folder (JatreApp)
2. Open **Android Studio** → `File` → `Open`
3. Navigate to the `JatreApp` folder and click **OK**
4. Wait for Gradle sync to complete (~1–2 min first time)
5. Select an emulator or plug in your Android phone
6. Click **▶ Run**

---

## Project Structure

```
JatreApp/
├── app/src/main/
│   ├── java/com/jatre/nammapride/
│   │   ├── data/
│   │   │   └── MockDataRepository.kt   ← All mock data lives here
│   │   ├── model/
│   │   │   └── Models.kt               ← Data classes
│   │   └── ui/
│   │       ├── SplashActivity.kt
│   │       ├── MainActivity.kt
│   │       ├── schedule/               ← Live Schedule screen
│   │       ├── lostandfound/           ← Lost & Found screen
│   │       ├── parking/                ← Parking & Safety screen
│   │       └── cultural/               ← Cultural Stories screen
│   └── res/
│       ├── layout/                     ← All XML layouts
│       ├── navigation/nav_graph.xml    ← Navigation setup
│       ├── menu/bottom_nav_menu.xml    ← Bottom nav tabs
│       └── values/                     ← Colors, strings, themes
```

---

## Features

| Screen | What it does |
|--------|-------------|
| 📅 Live Schedule | Shows all day's events; highlights the current LIVE event |
| 🔍 Lost & Found | View reports, post new ones, mark as Resolved |
| 🅿️ Parking & Safety | Parking zones, First-Aid posts, entry/exit points |
| 🎭 Cultural Stories | Legends behind the Jatre, expandable "Read the Legend" |

---

## Adding Firebase (Optional – for real-time data)

1. Go to [Firebase Console](https://console.firebase.google.com)
2. Create a new project → Add Android app with package `com.jatre.nammapride`
3. Download `google-services.json` → place it in `app/` folder
4. In `app/build.gradle`, uncomment the Firebase lines
5. In root `build.gradle`, uncomment the google-services plugin
6. Replace `MockDataRepository` calls with Firestore queries

---

## Dependencies Used

- AndroidX Navigation Component
- Material Components
- RecyclerView + CardView
- ViewBinding
- Glide (for future image loading)

---

## Minimum Requirements

- Android Studio Hedgehog (2023.1.1) or newer
- Android SDK 34
- Kotlin 1.9.0
- Min Android version: Android 7.0 (API 24)
