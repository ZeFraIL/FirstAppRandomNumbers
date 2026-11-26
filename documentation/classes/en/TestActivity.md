# Detailed Class Documentation: `TestActivity`

---

## 1. General Information

* **Class Name:** `TestActivity`
* **Type:** `Activity` (An Android Activity representing the second screen of the application).
* **Role in Application:** Serves as the quiz/testing screen. It receives the generated random number from `MainActivity` via `Intent`, displays the number to the user, presents four classification choices via `RadioButton` widgets (Positive, Negative, Zero, "I don't know"), evaluates the user's pick against the number's mathematical sign, highlights the selection with GREEN for correct or RED for incorrect, and provides a "Back" button to return to the main screen.
* **Interaction with Other Components:**
  * Uses `activity_test.xml` layout for its graphical interface.
  * Extracted data sent by `MainActivity` via `getIntent().getStringExtra(AllConstants.KEY1)`.
  * Closes itself using `finish()` to return to `MainActivity`.

> **Term Glossary for Students:**
> * **RadioButton:** A two-state button that can be checked or unchecked. Usually grouped inside a `RadioGroup` so that checking one radio button unchecks all others in the group.
> * **Intent Extra:** Additional key-value pair data attached to an `Intent` object to pass information between Activities.
> * **finish():** A method in `Activity` that terminates the current Activity and pops it off the Activity back stack.

---

## 2. Variables (Class Fields)

| Name | Type | Purpose | Where Used |
| :--- | :--- | :--- | :--- |
| `takeit` | `Intent` | Holds the incoming `Intent` object received from `MainActivity`. | Initialized in `initConmponents()`; used to read string extras. |
| `stNumber` | `String` | Stores the raw string representation of the number passed via `Intent`. | Initialized in `initConmponents()`; parsed to integer `x` and set on `tvTestNumber`. |
| `x` | `int` | Stores the parsed integer value of the received number. | Initialized in `initConmponents()`; evaluated in `bTest` click listener. |
| `context` | `Context` | Reference to `TestActivity.this`. | Initialized in `initConmponents()`; used for `Toast` notifications. |
| `tvTestNumber` | `TextView` | Displays the formatted text showing the received number. | Initialized in `initConmponents()`; text updated with `stNumber`. |
| `rbPos` | `RadioButton` | Radio button option for "Positive number". | Initialized in `initConmponents()`; checked state and background color modified in `bTest` listener. |
| `rbNeg` | `RadioButton` | Radio button option for "Negative number". | Initialized in `initConmponents()`; checked state and background color modified in `bTest` listener. |
| `rbZero` | `RadioButton` | Radio button option for "Zero". | Initialized in `initConmponents()`; checked state and background color modified in `bTest` listener. |
| `rbNothing` | `RadioButton` | Radio button option for "I don't know". | Initialized in `initConmponents()`; checked state and background color modified in `bTest` listener. |
| `bTest` | `Button` | Button clicked by user to submit and evaluate their answer. | Initialized in `initConmponents()`; click listener set in `onCreate()`. |
| `bBack` | `Button` | Button clicked by user to close `TestActivity` and return to `MainActivity`. | Initialized in `initConmponents()`; click listener set in `onCreate()`. |

---

## 3. Class Methods

### Method Name: `onCreate`
* **Method Type:** `protected`
* **Return Value:** `void` (returns nothing)
* **Parameters:**
  | Name | Type | Description |
  | :--- | :--- | :--- |
  | `savedInstanceState` | `Bundle` | Contains saved Activity state if restored. |

* **Detailed Execution Logic:**
  1. Calls `super.onCreate(savedInstanceState)`.
  2. Loads XML layout using `setContentView(R.layout.activity_test)`.
  3. Calls `initConmponents()` to parse Intent data and bind view widgets.
  4. Sets `OnClickListener` on `bTest`:
     * Checks if `rbPos` is checked AND `x > 0` -> Sets `rbPos` background color to `Color.GREEN`.
     * Checks if `rbNeg` is checked AND `x < 0` -> Sets `rbNeg` background color to `Color.GREEN`.
     * Checks if `rbZero` is checked AND `x == 0` -> Sets `rbZero` background color to `Color.GREEN`.
     * Checks if `rbNothing` is checked -> Sets `rbNothing` background color to `Color.RED`.
  5. Sets `OnClickListener` on `bBack`:
     * Calls `finish()` to destroy `TestActivity` and navigate back to `MainActivity`.

* **When Called:** Called by Android OS when `TestActivity` is launched via `startActivity()`.
* **Important to Understand:**
  * `bTest` evaluates user selection against the true sign of `x`.
  * `finish()` does not launch a new Activity; it simply closes the current screen, smoothly returning to the previous Activity waiting on the back stack (`MainActivity`).

---

### Method Name: `initConmponents`
* **Method Type:** `private`
* **Return Value:** `void` (returns nothing)
* **Parameters:** None.
* **Detailed Execution Logic:**
  1. Sets `context = TestActivity.this`.
  2. Obtains launch Intent using `takeit = getIntent()`.
  3. Extracts string extra using `stNumber = takeit.getStringExtra(AllConstants.KEY1)`.
  4. Converts string to integer: `x = Integer.parseInt(stNumber)`.
  5. Shows a short `Toast` displaying `stNumber`.
  6. Binds `tvTestNumber` with `findViewById(R.id.tvTestNumber)` and updates its text (`"Number=" + stNumber`).
  7. Binds `rbPos`, `rbNeg`, `rbZero`, `rbNothing`, `bTest`, and `bBack` using `findViewById()`.

* **When Called:** Called manually inside `onCreate()` before setting up event listeners.
* **Important to Understand:**
  * **Method Name Typo:** Notice the typo in the method name (`initConmponents` with an extra 'n'). While valid Java, it's a code quality flaw that should be cleaned up.
  * **NumberFormatException:** If `stNumber` is null or not a valid number string, `Integer.parseInt(stNumber)` will crash the app with a `NumberFormatException`.

---

## 4. Activity Lifecycle

* **`onCreate()`**:
  * **When Called:** When `TestActivity` is started.
  * **What Happens:** Extracts incoming Intent extras, inflates `R.layout.activity_test`, binds widgets, sets click listeners.
* **`onStart()`**:
  * **When Called:** When `TestActivity` becomes visible.
  * **What Happens:** Default Android behavior.
* **`onResume()`**:
  * **When Called:** When `TestActivity` starts interacting with the user.
  * **What Happens:** Default Android behavior.
* **`onPause()`**:
  * **When Called:** When leaving or partially obstructing `TestActivity`.
  * **What Happens:** Default Android behavior.
* **`onStop()`**:
  * **When Called:** When `TestActivity` is no longer visible.
  * **What Happens:** Default Android behavior.
* **`onDestroy()`**:
  * **When Called:** When `finish()` is invoked or Activity is killed.
  * **What Happens:** Resources are freed.

---

## 5. Interface Interaction (UI)

* **UI Widgets Used:**
  * `TextView` (`tvTestNumber`): Displays target number text.
  * `RadioButton` (`rbPos`, `rbNeg`, `rbZero`, `rbNothing`): Radio options for quiz selection.
  * `Button` (`bTest`): Triggers evaluation logic.
  * `Button` (`bBack`): Triggers activity exit (`finish()`).

* **Binding Mechanism:** `findViewById()` referencing XML view IDs in `res/layout/activity_test.xml`.
* **Event Handling:** `OnClickListener` attached to `bTest` and `bBack`.

---

## 6. Interaction with Other Components

* **Data Reception:**
  * Receives data sent from `MainActivity` via `getIntent().getStringExtra(AllConstants.KEY1)`.
* **Screen Exit:**
  * Calls `finish()` on `bBack` click, returning focus to `MainActivity`.

---

## 7. General Logic of the Class

1. `TestActivity` opens and retrieves string extra `"number"` from `Intent`.
2. Parses string into `x` and displays `"Number=x"` on `tvTestNumber`.
3. User selects one of the 4 `RadioButton` options.
4. User taps `bTest` ("Click for test").
5. The class compares the selected radio button against the true mathematical sign of `x`. If correct, the radio button background turns GREEN; if "I don't know" is chosen, it turns RED.
6. User taps `bBack` ("Back") to invoke `finish()` and return to `MainActivity`.

---

## 8. Simplified Explanation ("Explanation in Simple Words")

### 💡 Analogy from Real Life
Imagine `TestActivity` is a **Teacher in the Quiz Room**:
1. You walk into the quiz room carrying an envelope (`Intent`) given to you by the Game Master (`MainActivity`).
2. The Teacher opens the envelope, reads the number on the paper, and writes it on the blackboard (`tvTestNumber`).
3. On your desk are 4 color stamps/buttons (`RadioButtons`): Positive, Negative, Zero, and "I don't know".
4. You press one button and hand your answer sheet to the Teacher by pressing the "Submit" button (`bTest`).
5. The Teacher checks your answer: if you picked the right sign, they mark your choice with a **GREEN** highlighter! If you picked "I don't know", they mark it **RED**.
6. When you're done, you press the "Exit" button (`bBack`), open the door, and return to the main hall (`MainActivity`).

---

## 🔍 Code Review & Suggested Improvements

1. **Typo in Method Name:** `initConmponents()` contains an extra `n`. Should be renamed to `initComponents()`.
2. **Crash Risk (`NumberFormatException`):** `Integer.parseInt(stNumber)` assumes `stNumber` is never null or invalid. Adding a `try-catch` block prevents potential crashes.
3. **Resetting Colors:** If the user changes their selection and clicks `bTest` again, previous background colors remain green/red. A cleaner practice is to reset all radio button background colors before evaluating.
