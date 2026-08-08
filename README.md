# Enterprise Appium Framework

A production-grade mobile automation framework built with **Java 21**, **Appium 9.3.0**, **Cucumber 7**, **TestNG**, **Allure**, and **ExtentReports**. Supports Android and iOS with parallel execution, Docker, and Azure Pipelines CI/CD.

---

## 📁 Project Structure

```
enterprise-appium-framework/
├── src/
│   ├── main/java/com/qa/
│   │   ├── config/             # FrameworkConfig (Owner), ConfigManager
│   │   ├── constants/          # AppConstants
│   │   ├── core/
│   │   │   ├── driver/         # DeviceConfig, DeviceConfigLoader, CapabilityManager
│   │   │   ├── factory/        # DriverFactory (ThreadLocal)
│   │   │   ├── listeners/      # TestNGListener, ExtentReportManager, RetryAnalyzer
│   │   │   └── utils/          # WaitUtils, GestureUtils, ScreenshotUtils, TestDataUtils
│   │   ├── enums/              # Platform, AppType
│   │   ├── exceptions/         # FrameworkException
│   │   └── pages/
│   │       ├── BasePage.java
│   │       ├── android/        # Android Page Objects
│   │       └── ios/            # iOS Page Objects
│   ├── main/resources/
│   │   ├── configs/
│   │   │   ├── config.properties
│   │   │   └── devices.json
│   │   ├── apps/               # .apk / .ipa files go here
│   │   └── log4j2.xml
│   └── test/
│       ├── java/com/qa/
│       │   ├── hooks/          # Cucumber Before/After hooks
│       │   ├── runners/        # AndroidTestRunner, iOSTestRunner, ParallelTestRunner
│       │   └── stepdefs/       # Android + iOS step definitions
│       └── resources/
│           ├── features/android/
│           ├── features/ios/
│           ├── testdata/
│           ├── testng-android.xml
│           ├── testng-ios.xml
│           └── testng-parallel.xml
├── docker/
│   ├── Dockerfile
│   ├── docker-compose.yml
│   └── entrypoint.sh
├── pipeline/
│   └── azure-pipelines.yml
├── reports/
│   ├── allure/
│   └── extent/
└── pom.xml
```

---

## ⚡ Quick Start

### Prerequisites

| Tool | Version |
|------|---------|
| Java (JDK) | 21 |
| Maven | 3.9+ |
| Node.js | 20+ |
| Appium | 9.3.0 |
| Android Studio / SDK | Latest |
| IntelliJ IDEA | Latest |

### 1. Install Appium

```bash
npm install -g appium@9.3.0
appium driver install uiautomator2    # Android
appium driver install xcuitest        # iOS (macOS only)
```

### 2. Clone & Build

```bash
git clone <repo-url>
cd enterprise-appium-framework
mvn clean install -DskipTests
```

### 3. Configure

Edit `src/main/resources/configs/config.properties`:
```properties
platform=android        # or ios
appium.server.url=http://127.0.0.1
appium.server.port=4723
```

Edit `src/main/resources/configs/devices.json` with your device UDID and platform version.

### 4. Start Appium Server

```bash
appium server --address 127.0.0.1 --port 4723 --base-path "/" --relaxed-security
```

### 5. Run Tests

```bash
# Android smoke tests
mvn test -Pandroid -Dcucumber.filter.tags="@smoke"

# Android regression
mvn test -Pandroid -Dcucumber.filter.tags="@regression"

# iOS tests (macOS only)
mvn test -Pios -Dcucumber.filter.tags="@smoke"

# All tests
mvn test -Pandroid
```

---

## 🏗️ Architecture

### DriverFactory (ThreadLocal)

The `DriverFactory` uses `ThreadLocal<AppiumDriver>` to provide each parallel thread with its own isolated driver instance. This is the key to safe parallel execution.

```java
// Initialization (called from Cucumber @Before hook)
DriverFactory.initDriver(Platform.ANDROID, AppType.WDIO_DEMO);

// Usage anywhere in tests
AppiumDriver driver = DriverFactory.getDriver();

// Cleanup (called from Cucumber @After hook)
DriverFactory.quitDriver();
```

### Device Configuration (devices.json)

All device capabilities live in `devices.json`. No code changes needed to switch devices — just update the JSON and run.

```json
{
  "android": [
    {
      "deviceName": "Pixel_7_API_34",
      "udid": "emulator-5554",
      "platformVersion": "14.0",
      ...
    }
  ]
}
```

### Page Object Model

All pages extend `BasePage`, which initializes `AppiumFieldDecorator` for `@AndroidFindBy` / `@iOSXCUITFindBy` annotations.

```java
public class AndroidWdioLoginPage extends BasePage {

    @AndroidFindBy(accessibility = "input-email")
    private WebElement emailInput;

    public AndroidWdioLoginPage enterEmail(String email) {
        sendKeys(emailInput, email);
        return this;
    }
}
```

### Cucumber Tags

| Tag | Scope |
|-----|-------|
| `@android` | Android tests |
| `@ios` | iOS tests |
| `@wdio` | WDIO Demo App |
| `@settings` | Settings App |
| `@smoke` | Fast critical path |
| `@regression` | Full test suite |

---

## 🐳 Docker (Android Only)

iOS requires macOS + Xcode — it cannot run in a Linux container.

```bash
# Build image
docker build -f docker/Dockerfile -t appium-framework:latest .

# Start Appium server (real device via USB)
ANDROID_SERIAL=<device-udid> docker-compose -f docker/docker-compose.yml up appium-server

# Run smoke tests
docker-compose -f docker/docker-compose.yml --profile run-tests run test-runner smoke

# View Allure reports
docker-compose -f docker/docker-compose.yml --profile reporting up allure
# Open http://localhost:5050
```

---

## 📊 Reports

### Allure Report
```bash
# Generate and open
mvn allure:report
mvn allure:serve
```

### ExtentReport
Auto-generated at `reports/extent/ExtentReport_<timestamp>.html` after each test run.

---

## 🔁 Parallel Execution

1. Update `devices.json` with multiple device entries
2. Use `testng-parallel.xml` with the desired `thread-count`
3. Run: `mvn test -Pparallel`

Each thread picks a device by index. Thread 0 → device[0], Thread 1 → device[1], etc.

---

## ☁️ Azure Pipelines

The `pipeline/azure-pipelines.yml` defines:
- **Build & Validate** — on every push/PR
- **Android Smoke** — on every push to main/develop
- **Android Regression** — nightly schedule (Mon-Fri 1AM UTC)
- **iOS** — commented out; requires macOS agent pool

---

## 🛠️ Adding New Tests

1. Create feature file in `src/test/resources/features/android/` or `/ios/`
2. Tag with `@android` / `@ios` + `@smoke` or `@regression`
3. Add step definitions in `com.qa.stepdefs.android` or `ios`
4. Add page object(s) in `com.qa.pages.android` or `ios`
5. Run: `mvn test -Pandroid -Dcucumber.filter.tags="@yournewtag"`
