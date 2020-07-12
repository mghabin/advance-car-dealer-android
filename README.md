# Advance Car Dealer (Android)

Individual lab project for ENCS515 Advanced Computer Systems Engineering Lab at Birzeit University (Summer 2020). It's an Android app (Java) where a car dealer's customers can browse cars and manage their accounts.

## What works

- **Connect screen:** loads the car catalogue as JSON over HTTP (`AsyncTask` + `HttpURLConnection`) and parses it into `Car` objects. It opens the login screen straight away, without waiting for the request or checking whether it succeeded.
- **Sign up:** checks every field before saving (two of the checks only warn, see Known bugs):
  - email format
  - first and last name of at least 2 characters
  - gender (spinner)
  - a 10-digit phone number starting with `05`
  - a password with an uppercase letter, a lowercase letter, a digit and a special character, entered twice
- **Login:** checks the email and password against a local SQLite database (`SQLiteOpenHelper`). See the database bug below.
- **Navigation drawer:** Home, Car menu, Reservations, Favorites, Profile, Call us, Logout (Jetpack Navigation, fragments and ViewModels).
- **Car menu:** lists every car loaded from the server in a custom `ListView` adapter.
- **Profile:** updates name, gender, password and phone in SQLite.
- **Call us / Find us:** opens the dialer, a Google Maps location (`geo:` intent) or an email app.

## Known bugs

- **New users can't log in.** Sign-up saves the customer to a database named `BZU`, but login and the duplicate-email check read from a database named `1161318m`, so a freshly registered account isn't found at login. Using one database name in `LoginFragment`, `RegisterFragment` and `ProfileFragment` would fix it.
- The email-format and "starts with 05" checks show an error but don't stop the sign-up.
- The login query is built by joining strings, so it is open to SQL injection.

## Not finished

The assignment also asked for the following, which this version doesn't do:

- Car details on tap, the car-type filter, reservations and favorites. Those screens are placeholders.
- "Remember me". The checkbox exists but isn't saved to `SharedPreferences`.
- Hashing passwords. They are stored in SQLite as plain text.

## Build

Android Studio with Gradle 6.1.1 (wrapper included). `compileSdk` and `targetSdk` are 29, `minSdk` is 26.

```bash
./gradlew assembleDebug
```

The car catalogue URL in `MainActivity.java` points to the course's JSON file on Firebase Storage and may no longer be online.
