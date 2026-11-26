# 📱 תיעוד אפליקציית Android (רמה 10/10)

---

## 🧾 מידע כללי

* **שם הפרויקט:** FirstAppRandomNumbers
* **מחבר(ים):** זאב פריימן (Zeev Fraiman)
* **תאריך:** פברואר 2026
* **שפת פיתוח:** Java (JDK 11)
* **סביבת פיתוח:** Android Studio
* **גרסת Android:** `minSdk = 28` (Android 9.0) / `targetSdk = 36` (Android 15) / `compileSdk = 36`

---

## 🎯 מטרת הפרויקט

* **מה האפליקציה עושה:** האפליקציה מייצרת מספרים שלמים אקראיים בטווח סימטרי `[-N, +N]` המוגדר על ידי המשתמש, ומספקת ממשק בדיקה אינטראקטיבי שבו המשתמש מסווג את המספר כחיובי, שלילי או אפס.
* **חשיבות הפרויקט:** מיועדת כאפליקציה לימודית להבנת מושגי יסוד בפיתוח אנדרואיד: טיפול באירועי ממשק משתמש, ניהול רכיב `SeekBar`, שימוש בטיימר לספירה לאחור, העברת נתונים בין אקטיביטיס באמצעות `Intent` extras, לוקליזציה של משאבים ואימות קלט.
* **קהל יעד:** סטודנטים, מפתחי אנדרואיד מתחילים ומשתמשים המעוניינים בתרגול מתמטי בסיסי.

---

## 📌 דרישות האפליקציה

### דרישות פונקציונליות
1. **יצירת מספר אקראי:** המשתמש מזיז את רכיב ה-`SeekBar` כדי לקבוע טווח `[-progress, +progress]` ולוחץ על כפתור ליצירת מספר אקראי.
2. **משוב חזותי והודעות:** הצגת המספר ב-`TextView`, הצגת תמונה מתאימה (`positive.jpg`, `negative.jpg`, `zero.jpg`) והודעת `Toast` קצרה המציינת את סימן המספר.
3. **מניעת לחיצות כפולות:** השבתה אוטומטית של כפתור הילוד למשך 2 שניות באמצעות `CountDownTimer`.
4. **מעבר בין מסכים והעברת נתונים:** העברת המספר שנוצר מ-`MainActivity` ל-`TestActivity` דרך `Intent` extra בעזרת המפתח `AllConstants.KEY1`.
5. **מבחן אינטראקטיבי:** ב-`TestActivity` מוצגות 4 אפשרויות בחירה (`RadioButton`). בלחיצה על בדיקה, תשובה נכונה מודגשת בירוק ותשובה שגויה באדום.
6. **ניווט חזרה:** כפתור "חזור" (`bBack`) ב-`TestActivity` לסגירת המסך וחזרה ל-`MainActivity`.
7. **תמיכה ברב-לשוניות:** לוקליזציה עבור אנגלית, עברית (`iw`) והינדי (`hi`).

### דרישות לא-פונקציונליות
* **ביצועים:** בדיקה מיידית של תשובות, ממשק מהיר ללא עיכובים, ניצול זיכרון מינימלי.
* **שימושיות:** פריסה אנכית נקייה (`LinearLayout`), ניגודיות גבוהה, פקדים אינטואיטיביים.
* **אמינות:** אתחול בטוח של רכיבים, ניהול מחזור חיים תקין, אקטיביטי משנית מאובטחת.

---

## 🧠 ארכיטקטורה כללית

* **גישה נבחרת:** ארכיטקטורת רכיבים / Android MVC קלאסי (Model-View-Controller).
  * **Model (מודל):** נתונים פשוטים (`x`, גבולות הטווח `up`/`down`, קבועים ב-`AllConstants`).
  * **View (תצוגה):** קובצי פריסה ב-XML (`activity_main.xml`, `activity_test.xml`).
  * **Controller (בקר):** מחלקות האקטיביטי (`MainActivity.java`, `TestActivity.java`).
* **מדוע נבחרה גישה זו:** מתאימה בצורה מושלמת לאפליקציות לימודיות קלות. מונעת קוד מיותר ושומרת על הפרדה נקייה בין הממשק ללוגיקה.
* **רכיבים עיקריים:**
  * `MainActivity`: המסך הראשי, מקשיב ל-`SeekBar`, מחשב מספר אקראי, מנהל את הטיימר ומפעיל את מסך הבדיקה.
  * `TestActivity`: מסך המבחן, חילוץ הנתונים מה-`Intent`, בדיקת הבחירה באמצעות `RadioGroup` והצגת צבעי משוב.
  * `AllConstants`: מאגר קבועים (`KEY1 = "number"`).

---

## 🧩 דיאגרמת UML

```mermaid
classDiagram
    class MainActivity {
        -int up
        -int down
        -int x
        -TextView tvNumber
        -Button bMakeNumber
        -Button bGoTest
        -ImageView ivPic
        -SeekBar sbRange
        -Context context
        #void onCreate(Bundle savedInstanceState)
        -void initComponents()
    }

    class TestActivity {
        -Intent takeit
        -String stNumber
        -int x
        -Context context
        -TextView tvTestNumber
        -RadioButton rbPos
        -RadioButton rbNeg
        -RadioButton rbZero
        -RadioButton rbNothing
        -Button bTest
        -Button bBack
        #void onCreate(Bundle savedInstanceState)
        -void initConmponents()
    }

    class AllConstants {
        +static final String KEY1 = "number"
    }

    MainActivity ..> TestActivity : מפעיל באמצעות Intent
    MainActivity ..> AllConstants : משתמש ב-KEY1
    TestActivity ..> AllConstants : משתמש ב-KEY1
```

### מבנה חבילות והרחבה
* **חבילה נוכחית:** `zeev.fraiman.firstapprandomnumbers`
* **מטרת הפרדת המחלקות:** מפרידה בין המסכים השונים ויחידות התקשורת.
* **הרחבה עתידית:** בעת מעבר ל-MVVM או הוספת מסד נתונים (Room), ניתן לחלק בקלות לחבילות (`.ui`, `.data`, `.utils`, `.domain`).

---

## 🧩 תיאור מפורט של המחלקות

### 📌 מחלקה: `MainActivity`
* **תפקיד:** בקר המסך הראשי של האפליקציה.
* **אחריות:** ניהול ה-`SeekBar`, יצירת המספר האקראי, עדכון התמונות וה-`Toast`, מניעת לחיצות כפולות בעזרת טיימר והפעלת `TestActivity`.
* **מתודות מרכזיות:**
  * `onCreate(Bundle savedInstanceState)` — אתחול הפריסה, הגדרת מאזינים לרכיבים ולטיימר.
  * `initComponents()` — קישור רכיבי ה-UI (`findViewById`) ואתחול ה-Context.
* **אינטראקציה עם מחלקות אחרות:** מעבירה את המספר `x` ל-`TestActivity` באמצעות `Intent` extra והמפתח `AllConstants.KEY1`.

### 📌 מחלקה: `TestActivity`
* **תפקיד:** בקר מסך המבחן.
* **אחריות:** קבלת המספר מה-`Intent`, הצגתו, בדיקת בחירת המשתמש ב-`RadioButton`, שינוי צבע הרקע בהתאם לנכונות התשובה וניווט חזרה.
* **מתודות מרכזיות:**
  * `onCreate(Bundle savedInstanceState)` — הגדרת לוגיקת הבדיקה וסגירת האקטיביטי בלחיצה על "חזור".
  * `initConmponents()` — חילוץ הנתונים מה-`Intent` וקישור רכיבי ה-UI.
* **אינטראקציה עם מחלקות אחרות:** מקבלת נתונים מ-`MainActivity` דרך `AllConstants.KEY1`.

### 📌 מחלקה: `AllConstants`
* **תפקיד:** מאגר קבועים גלובלי.
* **אחריות:** מניעת כפילות של מחרוזות טקסט ומניעת שגיאות בשמות מפתחות ב-`Intent`.
* **שדות:** `public static final String KEY1 = "number";`

---

## 🔄 דיאגרמת זרימת האפליקציה

```mermaid
sequenceDiagram
    autonumber
    actor משתמש
    משתמש->>MainActivity: מזיז את ה-SeekBar [-N, +N]
    משתמש->>MainActivity: לוחץ על "Click for new number"
    MainActivity->>MainActivity: מחשב ערך x אקראי
    MainActivity->>MainActivity: מעדכן את tvNumber, ivPic ומציג Toast
    MainActivity->>MainActivity: משבית כפתור ומפעיל CountDownTimer ל-2 שניות
    משתמש->>MainActivity: לוחץ על "Go to test"
    MainActivity->>TestActivity: startActivity(Intent עם KEY1=x)
    TestActivity->>TestActivity: מחלץ את x מה-Intent extra
    משתמש->>TestActivity: בוחר RadioButton ולוחץ "Click for test"
    TestActivity->>TestActivity: משווה לבחירה וצובע רקע בירוק/אדום
    משתמש->>TestActivity: לוחץ על כפתור "Back"
    TestActivity->>MainActivity: finish() לאקטיביטי וחזרה למסך הראשי
```

---

## 🎨 ניתוח UI/UX

* **שיקולי עיצוב:** שימוש ב-`LinearLayout` אנכי עם מרכז קבוע ושוליים רחבים (`30dp`) להבטחת נוחות שימוש בכל גודלי המסכים.
* **עקרונות מובילים:**
  * **פשטות:** ממשק ברור ללא תפריטים מורכבים.
  * **לוגיקה רציפה:** הגדרת טווח -> יצירת מספר -> משוב ויזואלי -> בדיקה אינטראקטיבית.
  * **נגישות:** תמיכה מרובת שפות (`strings.xml` באנגלית, עברית והינדי), צבעים בולטים (`#F2EEC8` לקבוצת האפשרויות, ירוק/אדום לתוצאות).
* **שיפורים אפשריים:** הוספת מעברים מונפשים לתמונות, שימוש ב-Material 3 Cards ותמיכה מלאה במצב כהה (Dark Mode).

---

## ⚙️ ניהול תהליכון (Threading)

* **מנגנון תהליכונים:** תהליכון ראשי (UI Thread) מנוהל בעזרת `CountDownTimer`.
* **מדוע נבחרה דרך זו:** `CountDownTimer` מציע דרך קלה לבצע ספירה לאחור על ה-UI Thread ללא צורך בניהול מורכב של תהליכוני רקע.
* **מניעת ANR ודליפות זיכרון:**
  * זמן הניטור קצר (2 שניות) והעומס החישوبي אפסי.
  * אין ביצוע פעולות קלט/פלט קשות או פניות לרשת.
  * הלחצן מושבת בזמן הריצה למניעת הקצאות זיכרון מיותרות.

---

## 💾 ניהול נתונים

* **אחסון נתונים:** שמירת נתונים זמנית בזיכרון הריצה (RAM) והעברתם בין מסכים דרך `Bundle` / `Intent` extras.
* **מדוע נבחרה דרך זו:** אין צורך במסד נתונים קבוע עבור מבחן זמני.
* **אמינות הנתונים:** שימוש במפתח מרכזי `AllConstants.KEY1` והמרת טיפוסים בטוחה.

---

## 🌐 תקשורת רשת

* **שימוש ברשת:** לא קיים (אפליקציה עובדת במצב Offline מלא).
* **יתרונות:** עבודה מהירה, ללא עיכובים, שמירה מלאה על פרטיות.

---

## 🔐 אבטחה (רמה בסיסית)

* **הגנת רכיבים:** האקטיביטי `TestActivity` מוגדרת כ-`android:exported="false"` בקובץ `AndroidManifest.xml`, דבר המונע מאפליקציות חיצוניות להפעיל אותה ישירות.
* **פרטיות:** האפליקציה אינה אוספת נתונים אישיים.

---

## 🧪 בדיקות

* **בדיקות יחידה (`ExampleUnitTest.java`):** בדיקות JUnit סטנדרטיות לווידוא תקינות הלוגיקה.
* **בדיקות UI (`ExampleInstrumentedTest.java`):** בדיקות Espresso / AndroidJUnit לווידוא תקינות ה-Context והפעלת המכשיר.

---

## 🐞 טיפול בשגיאות

* **תרחישי קצה שרכשו מענה:**
  * אתחול בטוח של גבולות ה-SeekBar.
  * בדיקת מצב ה-RadioButton לפני שינוי צבע הרקע.
  * הפעלה מחדש של הלחצן רק בסיום ה-CountDownTimer (`onFinish`).

---

## ⚡ ביצועים

* **אופטימיזציות:**
  * פריסת XML שטוחה וקלה.
  * פעולות מהירות ללא העמסה על ה-Garbage Collector.
  * מניעת לחיצות כפולות.
* **צווארי בקבוק פוטנציאליים:** טעינת תמונות; נפתר על ידי הקטנת גודל קובצי הגרפיקה.

---

## 🚀 אפשרויות הרחבה בעתיד

1. **מעבר ל-MVVM ו-Jetpack Compose:** שדרוג ה-UI ל-Jetpack Compose ושימוש ב-`ViewModel` ו-`StateFlow`.
2. **מעקב אחר ציונים:** שמירת היסטוריית תוצאות באמצעות `SharedPreferences` או מסד נתונים Room.
3. **אפקטים קוליים ורטט:** הוספת צלילים ורטט בעת מענה נכון/שגוי.
4. **מצבים מתמטיים נוספים:** הוספת מבחני זוגי/אי-זוגי, מספרים ראשוניים או משוואות.
