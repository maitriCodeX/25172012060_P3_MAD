Name: Maitri Patel
En.no: 25172012060
Class: CE-IOT_I

# Practical 3 – Implicit and Explicit Intent

## Aim

To create an Android application demonstrating the use of **Implicit Intent** and **Explicit Intent** for performing different actions such as making a phone call, opening URLs, accessing the call log and gallery, setting an alarm, opening the camera, and navigating between Activities.

---

## Objective

The application demonstrates how Android Intents can be used to:

1. Make a call to a specific number.
2. Open a specific URL.
3. Open the Call Log.
4. Open the Gallery.
5. Set an Alarm.
6. Open the Camera.
7. Open a Login Activity.

---

## Technologies Used

* **Language:** Kotlin
* **UI:** XML
* **IDE:** Android Studio
* **Platform:** Android
* **Layout:** ConstraintLayout / CoordinatorLayout

---

## Types of Intent

### 1. Implicit Intent

An **Implicit Intent** does not specify a particular Activity or application. Instead, it describes an action that another application can handle.

Examples used in this practical:

* Making a phone call
* Opening a website
* Opening Call Log
* Opening Gallery
* Setting an Alarm
* Opening Camera

Example:

```kotlin
val intent = Intent(Intent.ACTION_VIEW)
intent.data = Uri.parse("https://www.google.com")
startActivity(intent)
```

---

### 2. Explicit Intent

An **Explicit Intent** specifies the exact Activity or component that should be opened.

In this practical, an Explicit Intent is used to open the **Login Activity** from the main Activity.

Example:

```kotlin
val intent = Intent(this, LoginActivity::class.java)
startActivity(intent)
```

---

## Features Implemented

### 1. Make Call to Specific Number

Uses the `tel:` URI scheme to open the phone application with a specific number.

```text
tel:1234567890
```

The application requires the appropriate phone permission when making a direct call.

---

### 2. Open Specific URL

Uses an Implicit Intent with `ACTION_VIEW` to open a URL in the device's web browser.

```kotlin
val intent = Intent(Intent.ACTION_VIEW)
intent.data = Uri.parse("https://www.google.com")
startActivity(intent)
```

---

### 3. Open Call Log

Uses an Intent to open the device's Call Log application.

The following content type is studied:

```text
CallLog.Calls.CONTENT_TYPE
```

---

### 4. Open Gallery

Uses an Intent to select an image from the device gallery.

The MIME type used is:

```text
image/*
```

Example:

```kotlin
val intent = Intent(Intent.ACTION_GET_CONTENT)
intent.type = "image/*"
startActivity(intent)
```

---

### 5. Set Alarm

Uses an Intent to open the device's Alarm application and allows the user to set an alarm.

The appropriate Android alarm action is used to launch the alarm interface.

---

### 6. Open Camera

Uses an Intent to launch the device camera.

The application can use Android's Activity Result API to receive the result from the camera or other external Activity.

---

### 7. Open Login Activity

Uses an **Explicit Intent** to navigate from the Main Activity to a separate Login Activity.

```kotlin
val intent = Intent(this, LoginActivity::class.java)
startActivity(intent)
```

---

## Permissions

Some Intent operations require permissions to be declared in the `AndroidManifest.xml` file.

The practical demonstrates:

* Permission declaration in the Manifest.
* Checking permissions using `ContextCompat.checkSelfPermission()`.
* Requesting permissions using `ActivityCompat.requestPermissions()`.

Example:

```kotlin
if (ContextCompat.checkSelfPermission(
        this,
        Manifest.permission.CALL_PHONE
    ) != PackageManager.PERMISSION_GRANTED
) {
    ActivityCompat.requestPermissions(
        this,
        arrayOf(Manifest.permission.CALL_PHONE),
        100
    )
}
```

---

## Important Methods and Classes

| Method / Class                           | Purpose                                        |
| ---------------------------------------- | ---------------------------------------------- |
| `Intent`                                 | Used to communicate between Android components |
| `startActivity()`                        | Starts another Activity                        |
| `Intent.setData()`                       | Sets the data associated with an Intent        |
| `Intent.setType()`                       | Sets the MIME type of Intent data              |
| `Uri.parse()`                            | Converts a String into a URI                   |
| `ContextCompat.checkSelfPermission()`    | Checks whether a permission is granted         |
| `ActivityCompat.requestPermissions()`    | Requests runtime permissions                   |
| `ActivityResultContracts`                | Handles results returned from Activities       |
| `ContactsContract.Contacts.CONTENT_TYPE` | Contacts content type                          |
| `CallLog.Calls.CONTENT_TYPE`             | Call Log content type                          |

---

## UI Components

The application interface uses Android UI components such as:

* `Button`
* `ConstraintLayout`
* `CoordinatorLayout`

Each button performs a different Intent operation.

Example interface:

```text
-----------------------------------
|       IMPLICIT & EXPLICIT       |
|             INTENT              |
|                                 |
|       [ Make Call ]             |
|       [ Open URL ]              |
|       [ Call Log ]              |
|       [ Open Gallery ]          |
|       [ Set Alarm ]             |
|       [ Open Camera ]           |
|       [ Login Activity ]        |
|                                 |
-----------------------------------
```

---

## Activity Result API

The practical also introduces **ActivityResultContracts**, which provide a modern way to launch Activities and receive their results.

They can be used for operations such as:

* Selecting an image from Gallery
* Taking a picture using Camera
* Requesting permissions

---

## Concepts Studied

* Intent
* Implicit Intent
* Explicit Intent
* Intent Actions
* `Intent.setData()`
* `Intent.setType()`
* `Uri.parse()`
* `startActivity()`
* Activity Result API
* `ActivityResultContracts`
* Runtime Permissions
* `ContextCompat.checkSelfPermission()`
* `ActivityCompat.requestPermissions()`
* `ConstraintLayout`
* `CoordinatorLayout`
* Android Manifest Permissions
* `ContactsContract`
* `CallLog`
* MIME Types

---

## Expected Output

The application provides buttons for different operations. When a button is clicked, the corresponding Android application or Activity is launched.

For example:

```text
Make Call       → Phone application
Open URL        → Web Browser
Call Log        → Call Log
Open Gallery    → Gallery/Image Picker
Set Alarm       → Alarm application
Open Camera     → Camera
Login Activity  → Login Activity
```

---

## Conclusion

This practical demonstrates the use of **Implicit and Explicit Intents** in Android applications. It provides hands-on experience with launching external applications, navigating between Activities, handling URI and MIME-type data, requesting runtime permissions, and using the modern **Activity Result API**.


<img width="325" height="704" alt="Screenshot 2026-08-24 233902" src="https://github.com/user-attachments/assets/66cca60b-8be6-4d43-acbf-3f9f9af8d25f" />

<img width="318" height="711" alt="Screenshot 2026-08-24 233930" src="https://github.com/user-attachments/assets/e36c4afc-85ac-4d59-925a-225eac05a784" />

