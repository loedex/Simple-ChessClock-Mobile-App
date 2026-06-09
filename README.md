<div align="center">

# ♟️ Chess Clock

### A clean, thread-safe, tap-controlled chess clock for Android

![Android](https://img.shields.io/badge/Platform-Android-3DDC84?style=for-the-badge&logo=android&logoColor=white)
![Java](https://img.shields.io/badge/Language-Java-ED8B00?style=for-the-badge&logo=openjdk&logoColor=white)
![XML](https://img.shields.io/badge/UI-XML-0061A8?style=for-the-badge&logo=xml&logoColor=white)
![Android Studio](https://img.shields.io/badge/IDE-Android%20Studio-3DDC84?style=for-the-badge&logo=androidstudio&logoColor=white)
![Status](https://img.shields.io/badge/Status-Complete-brightgreen?style=for-the-badge)

</div>

---

## 📖 About The Project

**Chess Clock Timer** is a native Android application that replicates the classic dual-timer experience used in competitive turn-based games like Chess, Scrabble, and Go. Each player controls their own half of the screen — a tap pauses their own timer and instantly starts their opponent's, creating a seamless, responsive game-management tool.

This project was built as a **semester capstone for a Mobile Application Development course**, with a strong focus on correctness: robust thread lifecycle management, strict state machine logic, and a polished, intuitive UI. The goal was not just to make a timer that _looks_ right, but one that _behaves_ right — no ghost threads, no race conditions, no surprises.

---

## ✨ Features

- **Tap-to-Switch Timers** — Each player owns one half of the screen. Tapping your side pauses your timer and immediately activates your opponent's countdown.

- **Strict State Management** — The app enforces a clear state machine: only one timer can run at any given time. Simultaneous countdowns are architecturally impossible.

- **Thread-Safe Timer Logic** — Timer threads are carefully managed to prevent multiple countdowns from launching in parallel. Each thread is cleanly stopped before a new one is ever created.

- **Master Reset Button** — A single reset action terminates all active threads and restores both timers to their original starting values, leaving the app in a clean, ready-to-play state.

- **Custom Launcher Icon** — A professionally designed app icon gives the application a polished, finished presence on the Android home screen.

---

## 📸 Screenshots

> 💡 _Drop your screenshots below by replacing each placeholder comment with a Markdown image tag:_
> `![Description](screenshots/your-image-name.png)`

<br>

<div align="center">

| Idle / Ready State | Player 1's Turn | Player 2's Turn |
|:------------------:|:---------------:|:---------------:|
| <!-- Add screenshot: idle_state.png --> `[ Idle Screen ]` | <!-- Add screenshot: player1_turn.png --> `[ Player 1 Active ]` | <!-- Add screenshot: player2_turn.png --> `[ Player 2 Active ]` |

</div>

<br>

> 📁 Recommended: Create a `/screenshots` folder at the root of your repository and place your image files there.

---

## 🛠️ Installation & Setup

Follow these steps to get the project running on your machine or device.

### Prerequisites

Make sure you have the following installed before you begin:

- [Android Studio](https://developer.android.com/studio) (Hedgehog 2023.1.1 or later recommended)
- [Git](https://git-scm.com/downloads)
- An Android device **or** the Android Emulator (API Level 24 / Android 7.0 or higher)

---

### Step 1 — Clone the Repository

Open a terminal (or Git Bash on Windows) and run:

```bash
git clone https://github.com/YOUR_USERNAME/chess-clock-timer.git
```

> 🔁 Replace `YOUR_USERNAME` with your actual GitHub username and `chess-clock-timer` with your exact repository name.

---

### Step 2 — Open in Android Studio

1. Launch **Android Studio**.
2. On the welcome screen, click **"Open"**.
3. Navigate to the folder where you cloned the project and select it.
4. Wait for Gradle to finish syncing (this may take a minute on the first open).

---

### Step 3 — Run the Application

**Option A — Using the Emulator:**
1. In Android Studio, click **"Device Manager"** (right-side panel or `View > Tool Windows > Device Manager`).
2. Create a virtual device if you don't have one (e.g., Pixel 6, API 33).
3. Click the green ▶️ **Run** button (or press `Shift + F10`).

**Option B — On a Physical Device:**
1. Enable **Developer Options** and **USB Debugging** on your Android phone.
2. Connect your phone via USB.
3. Select your device from the device dropdown in Android Studio.
4. Click the green ▶️ **Run** button.

---

### ⚙️ Generating a Standalone APK (for Direct Installation)

If you'd like to install the app directly on a phone without Android Studio:

1. In Android Studio, go to **`Build > Build Bundle(s) / APK(s) > Build APK(s)`**.
2. Once the build finishes, click **"locate"** in the notification to find the `.apk` file.
3. Transfer the `.apk` to your Android device (via USB, email, or Google Drive).
4. On the device, open the file and tap **"Install"**.
   > ⚠️ You may need to enable **"Install from Unknown Sources"** in your device settings to install APKs outside the Play Store.

---

## 🗂️ Project Structure

```
chess-clock-timer/
│
├── app/
│   ├── src/
│   │   └── main/
│   │       ├── java/          # Java source files (timer logic, activity)
│   │       ├── res/
│   │       │   ├── layout/    # XML UI layouts
│   │       │   ├── drawable/  # Icons and graphics
│   │       │   └── values/    # Colors, strings, themes
│   │       └── AndroidManifest.xml
│   └── build.gradle
│
├── screenshots/               # (Recommended) App screenshots
├── .gitignore
├── build.gradle
└── README.md
```

---

## 🙏 Acknowledgments

- **[Your Partner's Full Name]** — Huge thanks to my project partner for their collaboration, ideas, and hard work throughout the semester. This project wouldn't have come together without them.

- **[Your Professor's Name / Course Name]** — Thank you for the guidance and for designing a course that pushed us to build something real.

---

## 📄 License

This project was created for academic purposes. Feel free to reference it for learning, but please do not submit it as your own coursework.

---

<div align="center">

Made with ❤️ and a lot of thread debugging

</div>
