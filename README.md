# Android Intents and Broadcasts Demo

A simple yet comprehensive Android application developed in Java to demonstrate core Android concepts: **Intents** (Explicit and Implicit), **Intents with Extras**, and **Broadcast Receivers** (Dynamic and Static).

This project is designed as a practical, in-class demonstration tool for students of Mobile Application Development, corresponding to the topics covered in the "Intents and Broadcast Receivers" lecture.


## 📚 Concepts Demonstrated

This application provides hands-on examples of the following fundamental Android components:

1.  [cite_start]**Explicit Intents**: Starting a specific, known `Activity` within the same application.
2.  **Implicit Intents**:
    * [cite_start]Triggering a common action (`ACTION_VIEW`) and letting the Android system find a suitable app (e.g., a web browser) to handle the request.
    * Using the `ACTION_SEND` intent with an app chooser to share data with other applications on the device.
3.  [cite_start]**Passing Data with Intents**: Using `putExtra()` to send data from one `Activity` to another.
4.  **Receiving Data from Intents**: Using `getExtras()` to retrieve data in the receiving `Activity`.
5.  [cite_start]**Sending Custom Broadcasts**: Using `sendBroadcast()` to dispatch a custom, app-specific event.
6.  [cite_start]**Dynamic Broadcast Receivers**: Registering a `BroadcastReceiver` in code to listen for events only while the application is active.
7.  [cite_start]**Static Broadcast Receivers**: Declaring a `BroadcastReceiver` in the `AndroidManifest.xml` to listen for system-wide events (like power connection changes) even when the app is not running.

## ✨ Features

The application is organized into a single main screen that provides access to all demonstrations:

* **Open Second Activity**: A button that uses an **Explicit Intent** to navigate to a second screen.
* **Open Website**: A button that fires an **Implicit Intent** to open a URL in a web browser.
* **Share Text**: A button that uses an **Implicit Intent** to open the Android share sheet.
* **Send Message to Second Activity**: An `EditText` and a button to demonstrate passing data between activities using Intent extras.
* **Send Custom Broadcast**: A button to send an app-wide broadcast, which is captured by a dynamically registered receiver, displaying a `Toast` message.
* **System Event Listener**: A statically registered receiver that listens for device power connection/disconnection events and shows a `Toast`, demonstrating how an app can respond to system events.


## 🚀 How to Use for Demonstration

Follow these steps to demonstrate each concept in a live setting:

1.  **Explicit Intent**: Click the **"Open Second Activity"** button. Explain that the app is specifically calling the `SecondActivity.class`.
2.  **Implicit Intents**:
    * Click **"Open Website"**. Point out that the app itself doesn't have a browser; it asks the Android OS to handle a web link.
    * Click **"Share Text"**. Show the system's share dialog and explain that your app is interacting with other apps without knowing their specific class names.
3.  **Passing Data**: Type a message into the text box and click **"Send Message to Second Activity"**. Show the message displayed on the second screen.
4.  **Dynamic Broadcast**: Click the **"Send Custom Broadcast"** button. A `Toast` will appear. Explain that the message was sent from the `Activity` and received by a `BroadcastReceiver` that is only active while the app is running.
5.  **Static Broadcast**: With the app either open or closed, connect or disconnect the device/emulator from power. A `Toast` will appear. Explain that this receiver was declared in the `AndroidManifest.xml` and is always listening for that specific system event.


## 📂 Project Structure

A quick overview of the key files in this project:

| File                          | Role                                                                                        |
| ----------------------------- | ------------------------------------------------------------------------------------------- |
| `MainActivity.java`           | The main screen. Contains all the buttons and logic for sending Intents and Broadcasts.     |
| `SecondActivity.java`         | The destination for explicit intents. Displays data received via Intent extras.            |
| `CustomBroadcastReceiver.java`| A receiver registered **dynamically** in `MainActivity` to listen for custom broadcasts.    |
| `SystemBroadcastReceiver.java`| A receiver registered **statically** in the manifest to listen for system power events.     |
| `AndroidManifest.xml`         | Declares all activities and the static `SystemBroadcastReceiver` with its `intent-filter`.  |
| `activity_main.xml`           | The UI layout for the main demonstration screen.                                            |
| `activity_second.xml`         | The UI layout for the second screen, which displays received data.                          |

