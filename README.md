# 🌊 Habit Tracker (Liquid Glass UI)

A modern, production-ready Habit Tracker Android app built with Kotlin, Jetpack Compose, Room Database, and MVVM Architecture. Features a stunning "Liquid Glass" animated background and gamification.

## 📱 Features
- **Liquid Glass UI**: Glassmorphism and dynamic animated gradients based on system theme.
- **Habit Management**: Create, view, and track daily habits interactively.
- **Gamification**: Earn points for completing habits directly from the dashboard.
- **Statistics**: Best streak calculation and history.
- **Clean Architecture**: MVVM, Room Database, Hilt DI, Coroutines Flow.

## 🚀 How to Run in Android Studio
1. Open **Android Studio**.
2. Click **File > Open** and select the directory: `/Users/aahilshaaravg/Files/habbit_tracker`
3. Wait for Gradle to finish syncing the project (this fetches Compose, Room, Hilt, etc.).
4. Select an emulator or a physical device from the target drop-down toolbar.
5. Click the **Run** ▶️ button (or press `Shift + F10`).

## 🛠 Tech Stack
- **Kotlin 1.9.22**
- **Jetpack Compose** (UI ToolKit via Material 3)
- **Room Database 2.6.1** (Local Storage)
- **Dagger Hilt 2.51** (Dependency Injection)
- **KSP** (Kotlin Symbol Processing API)
- **Coroutines & StateFlow** (Asynchronous Operations and State Management)

## 💡 Future Enhancements
- Use WorkManager for executing Daily Reminders and Notifications in the background.
- Include Firebase Authentication and Cloud Sync integration.
- Include Achievement Badges UI unlocked via gamification points.
- Build Android App Widgets tailored for the Home Screen.
