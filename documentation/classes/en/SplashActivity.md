# Detailed Class Documentation: `SplashActivity`

---

## 1. General Information

* **Class Name:** `SplashActivity`
* **Type:** `Activity` (The initial splash/launch screen of the Android application).
* **Role in Application:** Serves as the launcher Activity that displays the application branding icon (`app_icon`) from `res/drawable` when the app opens. It pauses for 3 seconds (3000 milliseconds) using an asynchronous `Handler` and then automatically launches `MainActivity` and finishes itself.
* **Interaction with Other Components:**
  * Uses `activity_splash.xml` layout containing an `ImageView` with `@drawable/app_icon`.
  * Configured as the main launcher Activity in `AndroidManifest.xml` (`android.intent.action.MAIN` + `android.intent.category.LAUNCHER`).
  * Launches `MainActivity` using an `Intent` and terminates itself with `finish()`.

> **Term Glossary for Students:**
> * **Splash Screen:** An initial screen shown while an application is launching or preparing its resources.
> * **Handler:** A class used to schedule messages and runnables to be executed on a specific thread's message queue (in this case, the Main UI thread).
> * **Looper:** A loop manager that runs message loops for a thread. `Looper.getMainLooper()` targets the main application thread.

---

## 2. Variables (Class Fields)

| Name | Type | Purpose | Where Used |
| :--- | :--- | :--- | :--- |
| `ivSplashIcon` | `ImageView` | Displays the `app_icon` graphic centered on the splash screen. | Initialized in `onCreate()`. |

---

## 3. Class Methods

### Method Name: `onCreate`
* **Method Type:** `protected`
* **Return Value:** `void`
* **Parameters:**
  | Name | Type | Description |
  | :--- | :--- | :--- |
  | `savedInstanceState` | `Bundle` | Contains saved Activity state if restored. |

* **Detailed Execution Logic:**
  1. Calls `super.onCreate(savedInstanceState)`.
  2. Inflates layout `setContentView(R.layout.activity_splash)`.
  3. Binds `ivSplashIcon = findViewById(R.id.ivSplashIcon)`.
  4. Creates a `Handler(Looper.getMainLooper())` and schedules a `Runnable` task with `postDelayed(..., 3000)`:
     * Inside `run()`, creates an `Intent` targeting `MainActivity.class`.
     * Calls `startActivity(intent)`.
     * Calls `finish()` to close `SplashActivity` so pressing Back on `MainActivity` exits the app.

* **When Called:** Called automatically by Android OS when the user launches the application.

---

## 4. Activity Lifecycle

* **`onCreate()`**: Binds UI, displays splash graphic, schedules 3-second delayed transition.
* **`onStart()`**: Screen becomes visible.
* **`onResume()`**: Screen is active.
* **`onPause()`**: Transitioning away.
* **`onDestroy()`**: Screen closed after 3 seconds.

---

## 5. Interface Interaction (UI)

* **UI Widgets:** `ImageView` (`ivSplashIcon`).
* **Binding Mechanism:** `findViewById(R.id.ivSplashIcon)`.

---

## 6. Interaction with Other Components

* **Navigation (`Intent`):** Transition to `MainActivity` after 3000 ms.

---

## 7. General Logic of the Class

1. App opens `SplashActivity`.
2. Centered `app_icon` image is shown.
3. 3-second delay timer runs.
4. `MainActivity` is launched, and `SplashActivity` finishes.

---

## 8. Simplified Explanation ("Explanation in Simple Words")

### 💡 Analogy from Real Life
Imagine `SplashActivity` is the **Welcome Sign at the Entrance**:
* When you open the door to the building, you stand in the foyer for 3 seconds looking at the company logo (`app_icon`).
* After 3 seconds, the door automatically opens and leads you into the main hall (`MainActivity`), closing behind you so you don't walk backward into the entrance again!
