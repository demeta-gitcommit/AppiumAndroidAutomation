# Appium Test Automation

An Android mobile test automation framework built with Java, Maven, Appium, and TestNG for Sauce Labs My Demo App.

## Technology stack

- Java 21
- Maven
- TestNG 7.11.0
- Appium Java Client 10.1.1
- Selenium 4.49.0
- Appium Server 2.19.0
- UiAutomator2 Driver 4.2.9
- Android Emulator

## Project structure

```
src/main/java/mobil/           Framework (reusable, not tests)
  base/BasePage.java           Shared waits and element actions
  config/                      DriverManager, ConfigReader
  pages/                       Page Object Model
    LoginPage.java
    ProductsPage.java
    ProductDetailPage.java
    CartPage.java
    CheckoutPage.java
  helpers/                     ScrollHelper, ScreenshotHelper

src/test/java/mobil/           Test layer
  base/BaseTest.java           TestNG lifecycle (start/stop driver)
  tests/                       Scenarios and assertions
  listeners/TestListener.java  Failure screenshots

src/test/resources/
  config/mobile.properties     Appium, device, and APK path
  testdata/test-data.properties
  suites/testng-mobile.xml     Default Maven suite

apps/
  mda-2.3.0-27.apk             Sauce Labs My Demo App
```

Default `mvn test` runs `src/test/resources/suites/testng-mobile.xml`.

## Page Object Model

- Framework code (`pages`, `BasePage`, `config`, `helpers`) lives in `src/main/java`.
- Test classes live in `src/test/java` and depend on the framework, not the other way around.
- `BaseTest` only starts and stops the driver. It does not hold page objects.
- Each test class constructs only the pages that scenario uses.
- Each page owns its locators and actions.
- Page classes do not contain assertions.
- Test classes own scenarios and validations.
- Pages receive the same `AndroidDriver` through constructor injection.
- Shared header actions (menu, cart) and waits live in `BasePage`.
- Locators prefer accessibility ID, then resource ID, then UiAutomator. XPath is used only where those are not enough (`CartPage.removeProductFromCart`).

## Application under test

| Field | Value |
| --- | --- |
| App | Sauce Labs My Demo App Android 2.3.0 (versionCode 27) |
| Package | `com.saucelabs.mydemoapp.android` |
| Launcher activity | `com.saucelabs.mydemoapp.android.view.activities.SplashActivity` |
| Main activity | `com.saucelabs.mydemoapp.android.view.activities.MainActivity` |
| APK | `apps/mda-2.3.0-27.apk` |

The app opens on the **Products** catalog. Login is optional for browsing and is opened from the menu. Checkout asks for login when the user is not authenticated.

Product names, prices, descriptions, and checkout form input live in `src/test/resources/testdata/test-data.properties`. Login credentials are read from the Usernames list on the login screen. Expected UI copy lives as constants in the test class.

### Test users shown on the login screen

| Username | Password | Result |
| --- | --- | --- |
| `bod@example.com` | `10203040` | Successful login |
| `alice@example.com` | `10203040` | Locked out |
| `visual@example.com` | `10203040` | Login with visual defects |

`LoginTest` covers the first user from the list, empty fields, and the locked user. The visual user is shown in the app but is not a dedicated test.

Empty username shows `Username is required`. Empty password shows `Enter Password`. The app does not reject arbitrary non-empty credentials except the locked user.

## APK

The Sauce Labs My Demo App APK is included in this repository:

`apps/mda-2.3.0-27.apk`

No additional download is required.

That path is `app.path` in `src/test/resources/config/mobile.properties`. `DriverManager` fails fast if the file is missing. If you use a different file name, update `app.path` (or set `APP_PATH`) to match.

## Prerequisites

1. Java 21 (`JAVA_HOME` pointing to a JDK 21 install).
2. Maven 3.9+.
3. Android SDK with `adb` on `PATH`.
4. A running Android emulator. Default `device.udid` is `emulator-5554`; override with `DEVICE_UDID` if yours differs.
5. Appium Server 2.19.0 with UiAutomator2 4.2.9:

```bash
appium driver list --installed
appium --port 4723
```

6. Confirm the server:

```bash
curl http://127.0.0.1:4723/status
```

## Configuration

Edit `src/test/resources/config/mobile.properties`. `ConfigReader` also accepts environment variables: property `app.path` becomes `APP_PATH`, `device.udid` becomes `DEVICE_UDID`, `appium.server.url` becomes `APPIUM_SERVER_URL`. Do not hardcode machine-specific paths in Java.

| Property | Purpose |
| --- | --- |
| `appium.server.url` | Appium 2 base URL |
| `device.udid` | `adb devices` id |
| `app.path` | Project-relative APK path (`apps/mda-2.3.0-27.apk`) |
| `app.package` | Android package |
| `app.activity` | Launcher activity |
| `screenshot.dir` | Failed-test PNG output (`screenshots/`) |

## Run tests

Use Java 21, then:

```bash
mvn test
mvn test -Pmobile
```

Both run the same mobile suite (`testng-mobile.xml`). `-Pmobile` is the named profile for that suite.

Single mobile class from IntelliJ: open a class under `mobil.tests` and run it with TestNG.

Failed mobile tests write PNG files to `screenshots/` via `TestListener`.

## Test scenarios

| Class | Coverage |
| --- | --- |
| `LoginTest` | First listed user, empty username, empty password, locked user |
| `ProductTest` | Catalog names/prices, backpack detail, quantity +/- on detail, name/price sort |
| `CartTest` | First listed product from detail, backpack add, empty cart and Go Shopping, quantity 2 from detail, cart +/- and remove |
| `CheckoutTest` | Add backpack, login if prompted, shipping, payment, order review, confirmation |
