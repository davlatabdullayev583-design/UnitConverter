# UnitConverter
A simple unit converter app built with Kotlin and Jetpack Compose.
# 🚀 Unit Converter App (Jetpack Compose)

A modern, fast, and interactive unit conversion application built with **Jetpack Compose**. This app allows users to convert between various length units with a seamless and intuitive user interface.

---

## ✨ Features

* **Real-time Calculation:** Results are updated instantly as you type.
* **Modern UI/UX:** Built using **Material Design 3**, featuring gradient backgrounds, card layouts, and rounded corners.
* **Smart Swap:** A dedicated swap button to instantly flip the input and output units and their respective values.
* **Smooth Animations:** Uses `animateContentSize` for fluid UI transitions when menus expand or values change.
* **Error Handling:** Safe numeric input processing using `toDoubleOrNull()` and the Elvis operator (`?:`) to prevent app crashes.

## 📏 Supported Units

The application currently supports the following length measurements:
* **Millimeters** (mm)
* **Centimeters** (cm)
* **Meters** (m)
* **Feet** (ft)

## 🛠 Tech Stack

* **Language:** [Kotlin](https://kotlinlang.org/)
* **UI Framework:** [Jetpack Compose](https://developer.android.com/jetpack/compose)
* **Design System:** Material 3
* **State Management:** `remember` and `mutableStateOf` for reactive UI updates.

---

## 🚀 How to Run

1.  **Clone the repository:**
    ```bash
    git clone [https://github.com/yourusername/unit-converter-android.git](https://github.com/yourusername/unit-converter-android.git)
    ```
2.  Open the project in **Android Studio** (Ladybug or newer recommended).
3.  **Important:** Ensure you have a vector asset named `swap_icon.xml` in your `res/drawable` folder for the swap button to display correctly.
4.  Build and run the app on an emulator or a physical Android device.

## 🧩 Code Overview

* **`MainActivity.kt`**: The entry point of the application setting the theme and content.
* **`UnitConverter()`**: The core Composable function managing the UI layout, state, and dropdown logic.
* **`convertUnits()`**: Internal logic that handles the mathematical conversion using specific conversion factors and `roundToInt()` for precision.

---

**Developed by:** [Davlatbek]  
**Version:** 1.0.0  
**License:** MIT
