<h1>Appium Mobile Testing Automation Framework</h1>

## 📱 Project Overview

Complete BDD automation framework for Android mobile testing using **Appium 2.x**, **Java**, **Maven**, **Cucumber**, and **Serenity BDD**.

**Status**: ✅ Production Ready - Fully Refactored and Optimized

### Technology Stack
- **Framework**: Appium 8.6.0 + Selenium 4.15.0
- **Language**: Java 8+
- **Build Tool**: Maven 3.11.0+
- **BDD**: Cucumber 7.13.0 + Serenity BDD 3.4.0
- **Test Runner**: JUnit 5.9.2
- **Logging**: SLF4J + Logback
- **Mobile OS**: Android 10+ (UiAutomator2)

---

## 🚀 Quick Start

### Prerequisites

1. **Java Development Kit (JDK) 8+**
   ```bash
   java -version
   ```

2. **Maven 3.6.0+**
   ```bash
   mvn -version
   ```

3. **Appium Server 2.x**
   ```bash
   npm install -g appium@2
   appium
   ```

4. **Android SDK Tools**
   - Android Debug Bridge (adb)
   - Android Platform Tools

### Installation

1. **Clone/Download Project**
   ```bash
   cd capacitacion-mobile-appium
   ```

2. **Install Dependencies**
   ```bash
   mvn clean install -DskipTests
   ```

3. **Configure Device Connection**
   - Connect Android device via USB
   - Enable USB debugging
   - Accept RSA key prompt
   - Verify connection:
     ```bash
     adb devices
     ```

4. **Update Configuration**
   Edit `src/main/resources/android.properties`:
   ```properties
   appium.server.url=http://127.0.0.1:4723
   appium.device.udid=YOUR_DEVICE_UDID
   appium.device.platformVersion=10
   appium.app.package=com.saucelabs.mydemoapp.rn
   appium.app.activity=com.saucelabs.mydemoapp.rn.MainActivity
   ```

---

## 🧪 Running Tests

### Run All Tests
```bash
mvn clean verify
```

### Run Specific Tags
```bash
mvn clean verify -Dcucumber.filter.tags="@login_sauce_exitoso"
```

### Run Multiple Tags
```bash
mvn clean verify -Dcucumber.filter.tags="@tag1 or @tag2"
```

### Run with Dry Run (Verify Steps Only)
```bash
mvn clean verify -Dcucumber.filter.dry-run=true
```

### Parallel Execution (Future Enhancement)
```bash
mvn clean verify -Dparallel.threads=4
```

---

## 📊 Reports

### Cucumber Report
```
Path: target/site/cucumber-html-reports/overview-features.html
```

### Serenity Report
```
Path: target/site/index.html
```

### Logs
```
Path: target/logs/appium-tests.log
       target/logs/appium-tests-error.log
```

---

## 📂 Project Structure

```
capacitacion-mobile-appium/
├── src/
│   ├── main/
│   │   ├── java/com/mobile/
│   │   │   ├── MobileDriverManager.java      # Driver lifecycle management
│   │   │   ├── MobileBase.java               # Base page object class
│   │   │   ├── ConfigurationManager.java     # Config loader
│   │   │   ├── ManageScenario.java           # Scenario context
│   │   │   └── Util.java                     # Utility functions
│   │   └── resources/
│   │       ├── android.properties            # Device configuration
│   │       └── logback.xml                   # Logging config
│   │
│   └── test/
│       ├── java/com/bdd/
│       │   ├── runner/
│       │   │   └── RunnerTest.java           # Cucumber runner
│       │   ├── glue/
│       │   │   ├── LoginGlue.java            # Login step definitions
│       │   │   └── CatalogGlue.java          # Catalog step definitions
│       │   ├── step/
│       │   │   ├── LoginStep.java            # Login business logic
│       │   │   └── CatalogStep.java          # Catalog business logic
│       │   └── view/
│       │       ├── LoginView.java            # Login page object
│       │       └── CatalogView.java          # Catalog page object
│       │
│       └── resources/
│           ├── features/
│           │   └── login.feature             # BDD scenarios
│           ├── serenity.conf                 # Serenity config
│           ├── cucumber.properties           # Cucumber config
│           ├── logback.xml                   # Test logging config
│           └── app/
│               └── Android-MyDemoSaucelabs.apk
│
├── pom.xml                                   # Maven configuration
├── README.md                                 # This file
└── serenity.properties                       # Serenity BDD properties
```

---

## 🏗️ Architecture Patterns

### 1. **Page Object Model (POM)**
- Each page has dedicated `*View.java` class
- Elements defined with `@AndroidFindBy` annotation
- Actions separated from assertions

### 2. **Step Pattern**
- Business logic in `*Step.java` classes
- Decorated with `@Step` for Serenity reporting
- Communication via Page Objects

### 3. **Glue Code**
- Step definitions in `*Glue.java` classes
- Before/After hooks for setup/cleanup
- Scenario context management

### 4. **Driver Management**
- Singleton pattern for AppiumDriver
- Thread-safe initialization
- Centralized configuration

---

## ⚙️ Configuration

### Android Capabilities
```properties
platformName: Android
automationName: UiAutomator2
deviceName: SAMSUNG
udid: YOUR_USB_ID
platformVersion: 10
noReset: true
autoGrantPermissions: true
```

### Timeouts
```properties
appium.timeout.implicit=30        # Element wait
appium.timeout.explicit=30        # WebDriverWait
appium.timeout.page.load=60       # Page load wait
```

### Appium Server
```properties
appium.server.url=http://127.0.0.1:4723
```

---

## 🔍 Key Features

### ✅ Implemented
- [x] Thread-safe driver management
- [x] Explicit/Implicit waits
- [x] Screenshot on failure
- [x] Comprehensive error handling
- [x] SLF4J logging with Logback
- [x] BDD scenarios (Cucumber)
- [x] Serenity reporting
- [x] Configuration externalization
- [x] Page Object Model
- [x] Multi-platform support (Android/iOS)

### 🚧 Future Enhancements
- [ ] Parallel execution
- [ ] Cloud integration (BrowserStack/CloudSaucelabs)
- [ ] Advanced video recording
- [ ] Performance metrics
- [ ] API testing module
- [ ] Visual regression testing
- [ ] Test retry mechanism
- [ ] Allure reporting

---

## 🐛 Troubleshooting

### Issue: "Driver not initialized"
**Solution**: Ensure `MobileDriverManager.setMobileDriver()` is called before test execution

### Issue: "Element not found"
**Solution**: Verify element locators and increase wait times in `android.properties`

### Issue: "Connection refused" (Appium Server)
**Solution**: Start Appium server:
```bash
appium
```

### Issue: "Device not found"
**Solution**: List connected devices:
```bash
adb devices -l
```

### Issue: "Permission denied"
**Solution**: Accept all permissions on device and enable "Unknown sources"

---

## 📝 Writing New Tests

### 1. Create Feature File
```gherkin
# src/test/resources/features/new_feature.feature
#language: es

@feature_tag
Característica: New Feature Description
  
  Antecedentes:
    Dado que me encuentro en la aplicacion SauceLabsDemo
  
  @test_case_1
  Escenario: Test case description
    Cuando usuario realiza acción
    Entonces resultado esperado
```

### 2. Create Page Object
```java
public class MyNewView extends MobileBase {
    @AndroidFindBy(accessibility = "element_id")
    private WebElement myElement;
    
    public void clickMyElement() {
        clickElement(myElement);
    }
}
```

### 3. Create Step Definition
```java
@Step("Click my element")
public void clickMyElement() {
    new MyNewView().clickMyElement();
}
```

### 4. Create Glue Code
```java
@Y("usuario realiza acción")
public void userPerformsAction(String action) {
    myStep.clickMyElement();
}
```

---

## 🔐 Best Practices

1. **Use explicit waits** instead of Thread.sleep()
2. **Never hardcode** credentials or sensitive data
3. **Centralize configuration** in properties files
4. **Use descriptive names** for test cases
5. **Follow Page Object Model** strictly
6. **Handle exceptions** properly with try-catch
7. **Take screenshots** on failures
8. **Use logging** for debugging
9. **Keep tests independent**
10. **Maintain test data** separately

---

## 📚 Resources

- [Appium Documentation](https://appium.io/)
- [Cucumber Documentation](https://cucumber.io/)
- [Serenity BDD Guide](https://serenity-bdd.info/)
- [Selenium WebDriver API](https://www.selenium.dev/documentation/)

---

## 👥 Author

**Karla Ccallo** - QA Automation Engineer

---

## 📄 License

This project is proprietary and confidential.

---

## 🤝 Support

For issues and support, contact: automation-team@company.com

---

**Last Updated**: May 13, 2026
**Version**: 2.0 (Refactored for Appium 2.x)
