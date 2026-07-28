# Grocery Planner - Festive Edition

A modern, well-structured Android application built with Kotlin and XML layouts to help users organize their grocery shopping with style and ease.

## Overview
Grocery Planner is a task-oriented application designed to streamline your shopping experience. Whether you're planning a party or managing daily essentials, this app provides a "festive" pink and white interface that makes organization feel like a celebration.

## Key Features
- **Festive UI/UX**: A clean, elegant pink-and-white theme using Material 3 components and rounded cards.
- **Dynamic Count Calculation**: Uses an explicit **loop-based logic** to calculate the total number of items in real-time.
- **Seamless Navigation**: Integrated with Jetpack Navigation for smooth transitions between Home, List, Add, and Detail screens.
- **Detailed Item Insights**: Each item includes specific details: Name, Category, Quantity, and custom Shopping Tips/Comments.
- **Smart Validation**: Built-in error handling prevents empty entries and provides constructive feedback via Toast and Layout errors.
- **Custom Launcher Icon**: A bespoke shopping basket icon that fits the app's aesthetic perfectly.

##  How It Works

### 1. The Core Logic (Arrays & Loops)
The app manages data using a `MutableList` of `GroceryItem` objects. To comply with core programming requirements:
- **Calculation**: Every time an item is added, a `for-loop` iterates through the collection to calculate the total count. This total is then reactively updated on the Home screen.

### 2. Navigation Flow
- **Home Screen**: Your central hub displaying the "Total Items to Buy" and providing quick-access buttons to add or view items.
- **Add Item Screen**: A clean form with real-time validation for adding new groceries.
- **Grocery List**: A high-performance `RecyclerView` showing all planned items.
- **Detail View**: A creative presentation of an item's details, including a specialized "Shopping Tips" card.

### 3. Error Handling
- **Input Guard**: The app prevents "Save" actions if the Name or Quantity fields are empty.
- **User Feedback**: Uses `TextInputLayout` error states to highlight exactly where the user needs to provide information.
- **Data Integrity**: If an item is not found during navigation, the app gracefully alerts the user and returns to the previous screen.

##  Theme & Design
- **Primary Color**: `#FFC0CB` (Pink)
- **Accent Color**: `#FF69B4` (Dark Pink)
- **Background**: `#FFFFFF` (White)
- **Components**: Utilizes `MaterialCardView` for a layered, professional look.

## Tech Stack
- **Language**: Kotlin
- **Architecture**: MVVM (Model-View-ViewModel)
- **UI Framework**: XML Layouts with Material Components
- **Navigation**: Jetpack Navigation Component
- **State Management**: LiveData & ViewModel

## References
For a detailed list of documentation, libraries, and resources used in this project, please refer to the [REFERENCES.md](./REFERENCES.md) file.

---
*Developed as a structured, finished-looking project in Android Studio.*
