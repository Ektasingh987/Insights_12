# Insights - Premium Health Tracking UI

Insights is a high-fidelity, pixel-perfect Android application built with **Jetpack Compose** and **Material 3**. It features a state-of-the-art "Insights" dashboard designed to provide users with a deep understanding of their health metrics, stability patterns, and lifestyle correlations.

## 🚀 Key Features

### 1. Stability Tracking
- **Stability Score**: A real-time calculation of health stability displayed with high-impact typography.
- **Tiered Spline Area Chart**: A custom-built, multi-layered spline graph that visualizes stability trends over time (Jan - Apr). It includes:
  - Overlapping lavender area fills for a range-effect.
  - Interactive-style tooltips ("Stability Improving").
  - Precise data markers for key milestones.

### 2. Cycle Trends
- **Stacked Bar Visualization**: Multi-color bars representing different health metrics (Time, Flow, etc.) across a 6-month view.
- **Interactive Navigation**: Seamlessly toggle between different time periods.

### 3. Symptom Analysis
- **Premium Donut Chart**: A segmented visualization of symptom trends (Mood, Bloating, Fatigue, Acne) with floating badges and directional gradients.
- **Comparative Data**: Clear breakdown of percentage-based changes compared to previous cycles.

### 4. Lifestyle Impact Correlation
- **Correlation Grid**: A sophisticated heatmap/grid view that maps lifestyle factors (Sleep, Exercise, Caffeine, etc.) against health outcomes.
- **Strength Indicators**: Gradient-filled cells that represent the intensity of correlation.

### 5. Modern UI/UX
- **Glassmorphism Design**: Soft shadows, rounded surfaces, and a curated purple/lavender color palette.
- **Custom Navigation**: A sleek, bottom navigation bar with fluid interactions.
- **Responsive Layout**: Fully optimized for various Android screen sizes.

## 🛠️ Tech Stack

- **UI Framework**: [Jetpack Compose](https://developer.android.com/jetpack/compose)
- **Design System**: Material Design 3
- **Language**: Kotlin
- **Architecture**: MVVM (Model-View-ViewModel)
- **Drawing Engine**: Compose Canvas API for custom high-performance charts.

## 📂 Project Structure

- `com.hr.ui.insights`: Core package for the Insights feature.
  - `InsightsScreen.kt`: The main screen layout and state management.
  - `InsightsComponents.kt`: Reusable UI components including custom charts and cards.
  - `InsightsViewModel.kt`: Handles business logic and UI state.
  - `InsightsData.kt`: Data models and dummy data providers.
- `com.hr.ui.theme`: Centralized theme definition with a custom design system.

## ⚙️ Setup & Installation

1. Clone the repository:
   ```bash
   git clone https://github.com/Ektasingh987/Insights_12.git
   ```
2. Open the project in **Android Studio (Hedgehog or later)**.
3. Sync the project with Gradle files.
4. Run the `app` module on an emulator or physical device.

---

Designed with ❤️ for premium health tracking.
