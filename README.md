# Flutter Widgets App

A comprehensive Flutter application designed to showcase various Material Design widgets, animations, and state management techniques using **Riverpod**. This project serves as a reference for implementing common UI patterns and controls in Flutter.

## Features

This application demonstrates the implementation and usage of the following widgets and concepts:

*   **Buttons**: Examples of different button styles and interactions.
*   **Cards**: Custom card designs with images and text.
*   **Progress Indicators**: Circular and linear progress bars.
*   **Snackbars & Dialogs**: displaying alerts and temporary messages.
*   **Animated Container**: Demonstrations of implicit animations.
*   **UI Controls**: Switches, Checkboxes, and Radio buttons.
*   **App Tutorial**: Onboarding slides logic.
*   **Infinite Scroll**: Pagination and pull-to-refresh implementations.
*   **Counter**: Simple state management example.
*   **Theme Customization**:
    *   Dynamic Color Selection.
    *   Dark/Light Mode Toggle.
    *   Managed globally via **Flutter Riverpod**.

## Tech Stack

*   **Flutter**: UI Toolkit.
*   **GoRouter**: For handling navigation and routing.
*   **Flutter Riverpod**: For robust and scalable state management.
*   **Animate Do**: For easy and beautiful animations.

## Getting Started

To run this project locally, follow these steps:

1.  **Clone the repository:**

    ```bash
    git clone https://github.com/your-username/widgets_app.git
    cd widgets_app
    ```

2.  **Install dependencies:**

    ```bash
    flutter pub get
    ```

3.  **Run the app:**

    ```bash
    flutter run
    ```

## Project Structure

```
lib/
├── config/             # App configuration (Router, Theme)
├── presentation/       # UI Layer
│   ├── providers/      # Riverpod providers
│   ├── screens/        # Application screens (Home, Buttons, Cards, etc.)
│   └── widgets/        # Reusable custom widgets
└── main.dart           # Application entry point
```

## State Management

The application uses `Riverpod` for state management, specifically for:
*   Managing the global app theme (Dark Mode & Color Schemes).
*   Handling application state in various screens.

## License

This project is open-source and available for educational purposes.
