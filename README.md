# TaskManager

TaskManager is an Android application built with **Kotlin** and **Jetpack Compose**, designed to manage and display events. It features event creation, filtering by category and location, and detailed event views.  

---

## Features

- **Event Listing:** View all events with title, image, category, date/time, and location.  
- **Event Details:** Tap an event to see detailed information including categories, date/time, location, and ticket price.  
- **Category Filter:** Filter events by category using `FilterChip`s.  
- **Location Filter:** Filter events by location using an `ExposedDropdownMenuBox`.  
- **Date & Time Pickers:** Select event date and time when adding events.  
- **Navigation:** Navigate between Home, Event Details, and Add Event screens using Jetpack Navigation Compose.  
- **ViewModel Integration:** Uses `EventViewModel` to manage event data and state.  

---

## Project Structure

```
TaskManager/
├─ app/
│  ├─ src/main/java/com/example/taskmanager/
│  │  ├─ components/          # Reusable UI components (EventCard, filters, pickers)
│  │  ├─ features/            # Screens (HomeScreen, EventDetailScreen, AddEventScreen)
│  │  ├─ data/                # EventViewModel and dummy data
│  │  └─ MainActivity.kt      # Entry point of the app
│  ├─ build.gradle.kts        # Module-level Gradle configuration
├─ build.gradle.kts            # Project-level Gradle configuration
├─ gradle/                     # Gradle wrapper files
├─ gradlew                     # Gradle wrapper script
├─ gradlew.bat                 # Gradle wrapper script (Windows)
```

---

## Prerequisites

- **Android Studio Flamingo or later**  
- **JDK 11+**  
- **Android SDK 24+**  

---

## Setup & Run

1. **Clone the repository**  
   ```bash
   git clone <repository-url>
   cd TaskManager
   ```

2. **Open in Android Studio**  
   - Choose *Open an Existing Project*.  
   - Select the `TaskManager` folder.

3. **Sync Gradle**  
   - Click *Sync Now* if prompted.  
   - Ensure all dependencies are downloaded.

4. **Run the App**  
   - Connect an Android device or start an emulator.  
   - Click the *Run* button (green triangle) in Android Studio.  

---

## Notes

- **ViewModel usage:** The app uses `EventViewModel` to manage state between screens.  
- **Navigation:** Implemented using `NavHost` and `NavController` from Jetpack Navigation Compose.  
- **Filtering:** Users can filter events by category (Music, Sports, Workshop, Exhibition) and location.  
