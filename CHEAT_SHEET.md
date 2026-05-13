# ⚡ CHEAT SHEET - COMANDOS RÁPIDOS

## 🚀 Comandos Maven Más Usados

### Compilación
```bash
# Compilar código
mvn clean compile

# Compilar + Tests
mvn clean test-compile

# Empaquetar
mvn clean package -DskipTests

# Build Completo
mvn clean install -DskipTests
```

### Testing (Requiere Appium corriendo)
```bash
# Ejecutar todos los tests
mvn clean verify

# Ejecutar tags específicos
mvn clean verify -Dcucumber.filter.tags="@login_sauce_exitoso"

# Ejecutar múltiples tags
mvn clean verify -Dcucumber.filter.tags="@login or @catalog"

# Dry run (solo verificar steps)
mvn test -Dcucumber.filter.dry-run=true
```

### Reporting
```bash
# Generar reporte Serenity
mvn serenity:aggregate

# Generar sitio Maven
mvn site

# Ver reportes
# Cucumber: target/site/cucumber-html-reports/
# Serenity:  target/site/index.html
```

---

## 🔧 Comandos Android (adb)

### Dispositivos
```bash
# Listar dispositivos conectados
adb devices

# Listar con detalles
adb devices -l

# Obtener UDID del dispositivo
adb shell getprop ro.serialno

# Reiniciar server adb
adb kill-server
adb start-server
```

### Instalación de APK
```bash
# Instalar APK
adb install path/to/app.apk

# Instalar con reinstal
adb install -r path/to/app.apk

# Desinstalar app
adb uninstall com.app.package
```

### Logs y Debugging
```bash
# Ver logs (logcat)
adb logcat

# Logs filtrados
adb logcat | grep "com.app.package"

# Limpiar logs
adb logcat -c

# Captura de pantalla
adb shell screencap -p /sdcard/screenshot.png

# Grabación de pantalla
adb shell screenrecord /sdcard/video.mp4
```

---

## 📱 Configuración de Appium

### Instalar Appium
```bash
# Instalar Appium globalmente
npm install -g appium@2

# Verificar instalación
appium --version

# Listar drivers
appium driver list

# Instalar driver específico
appium driver install uiautomator2

# Instalar plugin
appium plugin install images
```

### Ejecutar Appium Server
```bash
# Inicio simple
appium

# Con puerto específico
appium --port 4723

# Con logs detallados
appium --log-level debug

# Con base path
appium --base-path /wd/hub
```

---

## 📋 Archivos de Configuración

### Ubicaciones Importantes
```
Fuentes Java:     src/main/java/com/mobile/
Tests:            src/test/java/com/bdd/
Features:         src/test/resources/features/
Config Android:   src/main/resources/android.properties
Logging:          src/test/resources/logback.xml
Cucumber:         src/test/resources/cucumber.properties
Serenity:         src/test/resources/serenity.conf
Reportes:         target/site/
```

### Actualizar Configuración
```bash
# Editar android.properties
nano src/main/resources/android.properties

# Cambios importantes:
# appium.device.udid=<TU_UDID>
# appium.device.deviceName=<TU_DISPOSITIVO>
# appium.timeout.explicit=30
# appium.timeout.implicit=30
```

---

## 🧪 Ejecutar Tests Específicos

### Por Tag
```bash
# Un tag
mvn verify -Dcucumber.filter.tags="@login_sauce_exitoso"

# Tag negado
mvn verify -Dcucumber.filter.tags="not @skip"

# Múltiples conditions
mvn verify -Dcucumber.filter.tags="@login and not @skip"
```

### Por Feature
```bash
# Archivo específico
mvn verify -Dcucumber.features="src/test/resources/features/login.feature"

# Escenario específico (línea)
mvn verify -Dcucumber.features="src/test/resources/features/login.feature:12"
```

---

## 🐛 Troubleshooting Rápido

### Problema: Compilación falla
```bash
# Limpiar y recompilar
mvn clean compile -U
# -U = Update snapshots

# Ver error detallado
mvn clean compile -X
# -X = Debug mode
```

### Problema: Tests no corren
```bash
# Verificar Appium en http://127.0.0.1:4723
appium

# En otra terminal
mvn clean test-compile
mvn verify

# Con logs detallados
mvn verify -X | tee build.log
```

### Problema: Dispositivo no detectado
```bash
# Reconectar dispositivo
adb kill-server
adb start-server
adb devices

# Habilitar debugging si es necesario
adb shell am start -n com.android.settings/.DevelopmentSettings
```

### Problema: Timeout en tests
```bash
# Aumentar timeouts en android.properties
appium.timeout.explicit=60
appium.timeout.implicit=45
appium.timeout.page.load=90

# Recompilar
mvn clean compile
```

---

## 📊 Ver Reportes

### Cucumber
```
Ruta: target/site/cucumber-html-reports/
Archivo: overview-features.html

Abrir en navegador:
- Reportes HTML
- Estadísticas
- Gráficos
```

### Serenity
```
Ruta: target/site/
Archivo: index.html

Contiene:
- Test results
- Scenarios executed
- Screenshots
- Performance metrics
```

### Logs
```
Ruta: target/logs/

Archivos:
- appium-tests.log         (todos los logs)
- appium-tests-error.log   (solo errors)

Tamaño máximo: 10MB
Retención: 20 días
```

---

## 🎯 Flujo Típico de Testing

```bash
# 1. Compilar proyecto
mvn clean compile

# 2. Iniciar Appium Server (en otra terminal)
appium

# 3. Conectar dispositivo
adb devices

# 4. Ejecutar tests
mvn clean verify

# 5. Ver resultados
# Abrir: target/site/cucumber-html-reports/overview-features.html

# 6. Revisar logs si hay fallos
cat target/logs/appium-tests.log
```

---

## 📝 Estructura de Proyecto

```
capacitacion-mobile-appium/
│
├── src/
│   ├── main/java/com/mobile/          ← Código base
│   │   ├── MobileDriverManager.java    (Gestor driver)
│   │   ├── MobileBase.java             (Base page object)
│   │   ├── ConfigurationManager.java   (Configuración)
│   │   ├── ManageScenario.java
│   │   └── Util.java                   (Utilidades)
│   │
│   ├── main/resources/
│   │   └── android.properties          (⚠️ Editar aquí)
│   │
│   └── test/
│       ├── java/com/bdd/
│       │   ├── view/                   (Page Objects)
│       │   ├── step/                   (Business logic)
│       │   ├── glue/                   (Step definitions)
│       │   └── runner/                 (Test runner)
│       │
│       └── resources/
│           ├── features/               (BDD scenarios)
│           ├── android.properties
│           ├── logback.xml
│           ├── cucumber.properties
│           └── serenity.conf
│
├── target/                             (Generado por Maven)
│   ├── classes/
│   ├── test-classes/
│   └── site/                           (Reportes)
│
├── pom.xml                             (Configuración Maven)
├── README.md                           (Documentación)
└── [Documentos adicionales]
```

---

## 🔐 Mejores Prácticas

### ✅ HACER
```bash
# Usar configuración externa
appium.device.udid=YOUR_UDID

# Explicit waits
WebDriverWait wait = new WebDriverWait(driver, Duration.ofSeconds(10));

# Logging apropiado
logger.info("Iniciando test");

# Manejo de excepciones
try {
    // código
} catch (TimeoutException e) {
    logger.error("Error:", e);
}

# Tests independientes
@Before - Setup único
@After - Cleanup únco
```

### ❌ NO HACER
```bash
# ❌ Credenciales en código
desiredCapabilities.setCapability("udid", "R9JN90P6C7J");

# ❌ Thread.sleep()
Thread.sleep(5000);

# ❌ Logging nativo
System.out.println("Test");

# ❌ Excepciones silenciadas
catch (Exception e) { }

# ❌ Tests dependientes
TestA → TestB → TestC (orden importa)
```

---

## 🚨 Errores Comunes y Soluciones

| Error | Causa | Solución |
|-------|-------|----------|
| `Connection refused` | Appium no corre | `appium` en terminal |
| `Device not found` | USB debugging off | Settings → Developer Options |
| `Element not found` | Localizador incorrecto | Verificar inspector |
| `Timeout` | Espera insuficiente | Aumentar en `android.properties` |
| `Permission denied` | Permisos USB | Aceptar RSA key en dispositivo |
| `BUILD FAILURE` | Deps faltantes | `mvn clean compile -U` |

---

## 💡 Tips & Tricks

### Compilación Rápida
```bash
# Saltarse tests
-DskipTests

# Saltarse javadoc
-DskipDocs

# Offline mode
-o

# Ejemplo completo
mvn clean install -DskipTests -o
```

### Debugging
```bash
# Debug Maven
-X

# Debug Appium
appium --log-level debug

# Debug Java
-Dorg.slf4j.simpleLogger.defaultLogLevel=DEBUG
```

### Performance
```bash
# Threads paralelos
-T 1C   (1 thread por core)

# Sin output buffer
-B

# Ejemplo
mvn verify -T 2C -B
```

---

## 📞 Ayuda Rápida

```bash
# Ver versión
mvn --version
java -version
adb version

# Listar goals Maven
mvn help:describe -Dplugin=org.apache.maven.plugins:maven-surefire-plugin

# Describir plugin
mvn help:describe -Dplugin=net.masterthought:maven-cucumber-reporting

# Ver dependencias
mvn dependency:tree
```

---

## 📚 Enlaces Útiles

```
Appium:     https://appium.io/
Cucumber:   https://cucumber.io/
Serenity:   https://serenity-bdd.info/
Selenium:   https://selenium.dev/
Maven:      https://maven.apache.org/
Android:    https://developer.android.com/
```

---

**Última actualización**: May 13, 2026  
**Versión**: 2.0  
**Estado**: Production Ready

