# 📻 AGAPE Radio FM

**Aplicación móvil Android para transmisión de radio en vivo de AGAPE Radio FM**

---

## 📋 Tabla de Contenidos

- [Descripción General](#descripción-general)
- [Características](#características)
- [Tecnologías Utilizadas](#tecnologías-utilizadas)
- [Estructura del Proyecto](#estructura-del-proyecto)
- [Requisitos del Sistema](#requisitos-del-sistema)
- [Instalación y Configuración](#instalación-y-configuración)
- [Cómo Funciona](#cómo-funciona)
- [Configuración de Firma Digital](#configuración-de-firma-digital)
- [Construcción de Release](#construcción-de-release)
- [Contribuciones](#contribuciones)
- [Licencia](#licencia)

---

## 🎯 Descripción General

AGAPE Radio FM es una aplicación móvil nativa de Android desarrollada en **Kotlin** que permite a los usuarios escuchar transmisiones de radio en vivo de AGAPE. La aplicación está optimizada para dispositivos con Android 7.0 (API 24) o superior y utiliza las últimas tecnologías de desarrollo Android, incluyendo **Jetpack Compose** para la interfaz de usuario.

**Organización:** Asociación AGAPE de El Salvador  
**Tipo:** Aplicación Móvil  
**Plataforma:** Android  
**Lenguaje Principal:** Kotlin (100%)

---

## ✨ Características

- ✅ Transmisión de radio en vivo
- ✅ Interfaz moderna con Jetpack Compose
- ✅ Compatible con Android 7.0+ (API 24)
- ✅ Optimizada para dispositivos móviles (API 35)
- ✅ Firma digital de seguridad para distribución
- ✅ Proguard para ofuscación de código en releases
- ✅ Arquitectura modular y escalable

---

## 🛠️ Tecnologías Utilizadas

### Stack Tecnológico

| Componente | Descripción | Versión |
|-----------|-------------|---------|
| **Lenguaje** | Kotlin | Latest |
| **UI Framework** | Jetpack Compose | BOM (Bill of Materials) |
| **API Mínima** | Android API | 24 (Android 7.0) |
| **API Destino** | Android API | 35 (Android 15) |
| **Compilación** | Android SDK | 36 |
| **Build System** | Gradle** | Kotlin DSL |
| **JVM** | Java | 11+ |

### Dependencias Principales

```kotlin
// Core Android
- androidx.core:core-ktx
- androidx.lifecycle:lifecycle-runtime-ktx
- androidx.activity:activity-compose

// Jetpack Compose
- androidx.compose.bom
- androidx.compose.ui:ui
- androidx.compose.material3:material3
- androidx.compose.ui:ui-graphics
- androidx.compose.ui:ui-tooling-preview

// Testing
- junit
- androidx.test.junit
- androidx.test.espresso.core
- androidx.compose.ui.test.junit4
```

---

## 📁 Estructura del Proyecto

```
AGAPE_radiofm/
├── app/                          # Módulo principal de la aplicación
│   ├── src/
│   │   ├── main/
│   │   │   ├── java/com/agape/agaperadiofm/
│   │   │   │   ├── MainActivity.kt          # Activity principal
│   │   │   │   └── ui/                      # Componentes de UI (Compose)
│   │   │   ├── res/                         # Recursos (layouts, strings, drawables)
│   │   │   └── AndroidManifest.xml          # Configuración de la aplicación
│   │   ├── test/                            # Pruebas unitarias
│   │   └── androidTest/                     # Pruebas instrumentadas
│   ├── build.gradle.kts                     # Configuración de build del módulo
│   ├── proguard-rules.pro                   # Reglas de obfuscación
│   └── .gitignore
│
├── gradle/                       # Wrapper de Gradle
├── build.gradle.kts              # Configuración de build raíz
├── settings.gradle.kts           # Configuración de módulos
├── gradle.properties             # Propiedades globales de Gradle
├── gradlew                        # Script Gradle (Linux/Mac)
├── gradlew.bat                   # Script Gradle (Windows)
├── keystore.properties           # Configuración de firma (NO incluir en versión)
├── agape-production.jks          # Keystore para firma (NO incluir en versión)
└── README.md                     # Este archivo
```

---

## 🔧 Requisitos del Sistema

### Para Desarrollo

- **Android Studio:** Version Hedgehog (2023.1.1) o superior
- **JDK:** Java 11 o superior
- **Android SDK:**
  - Compilación: API 36
  - Destino Mínimo: API 24
  - Destino Recomendado: API 35
- **Gradle:** 8.0+ (incluido con Gradle Wrapper)

### Para Distribución

- Dispositivos Android con API 24 (Android 7.0) o superior
- Conexión a Internet para reproducción de radio en vivo

---

## 🚀 Instalación y Configuración

### 1. Clonar el Repositorio

```bash
git clone https://github.com/asociacionagapedeelsalvador-creator/AGAPE_radiofm.git
cd AGAPE_radiofm
```

### 2. Abrir en Android Studio

1. Abre Android Studio
2. Selecciona **File > Open**
3. Navega a la carpeta clonada
4. Espera a que se sincronicen las dependencias

### 3. Instalar Dependencias

Las dependencias se descargan automáticamente al sincronizar con Gradle.

```bash
./gradlew build  # Linux/Mac
gradlew.bat build  # Windows
```

### 4. Ejecutar la Aplicación

**En un emulador:**
1. Crea un dispositivo virtual (AVD)
2. En Android Studio: **Run > Run 'app'**

**En un dispositivo real:**
1. Conecta tu dispositivo Android con USB
2. Habilita "Depuración USB" en Configuración > Opciones de Desarrollador
3. En Android Studio: **Run > Run 'app'**

---

## 💡 Cómo Funciona

### Flujo de la Aplicación

```
┌─────────────────────────────────────┐
│     Inicio de la Aplicación         │
│     (Android OS carga el APK)       │
└────────────┬────────────────────────┘
             │
             ▼
┌─────────────────────────────────────┐
│    AndroidManifest.xml              │
│    • Declara permisos               │
│    • Define MainActivity como       │
│      punto de entrada (LAUNCHER)    │
└────────────┬────────────────────────┘
             │
             ▼
┌─────────────────────────────────────┐
│    MainActivity.kt                  │
│    • Configuración inicial          │
│    • Inicializa Jetpack Compose     │
│    • Renderiza la interfaz          │
└────────────┬────────────────────────┘
             │
             ▼
┌─────────────────────────────────────┐
│    UI Composables (Compose)         │
│    • Componentes visuales           │
│    • Interacción con el usuario     │
│    • Gestión de estado              │
└────────────┬────────────────────────┘
             │
             ▼
┌─────────────────────────────────────┐
│    Servicios de Reproducción        │
│    • Conecta a stream de radio      │
│    • Maneja conexión de red         │
│    • Reproduce audio en vivo        │
└─────────────────────────────────────┘
```

### Componentes Principales

#### **1. MainActivity.kt**
Es el punto de entrada principal de la aplicación. Responsable de:
- Crear la actividad
- Inicializar Jetpack Compose
- Configurar el tema de la aplicación
- Gestionar el ciclo de vida de la aplicación

#### **2. AndroidManifest.xml**
Define la configuración crucial de la aplicación:
- **Permisos:** `android.permission.INTERNET` para acceso a red
- **Activity Principal:** `MainActivity` como punto de entrada (LAUNCHER)
- **Temas:** Aplica el tema `Theme.Agaperadiofm`
- **Configuración:** Permite rotación, respaldo automático, etc.

#### **3. Jetpack Compose UI**
Sistema moderno de declaración de interfaces de usuario que:
- Define la estructura visual de forma declarativa
- Gestiona el estado de manera reactiva
- Proporciona componentes de Material Design 3

### Permisos Necesarios

```xml
<uses-permission android:name="android.permission.INTERNET" />
```

**Razón:** Permite que la aplicación se conecte a Internet para recibir el stream de radio en vivo.

---

## 🔐 Configuración de Firma Digital

### ¿Por Qué es Necesario?

Para distribuir la aplicación en Google Play Store, debe estar firmada digitalmente. Esto asegura:
- Autenticidad de la aplicación
- Integridad del código
- Identificación del desarrollador

### Estructura de Firma

El proyecto utiliza un **Keystore (JKS)** que contiene:

```gradle
// Archivo: keystore.properties
keyAlias=agape_key
keyPassword=Ag@pe1978GI
storeFile=agape-production.jks
storePassword=Ag@pe1978GI
```

### Configuración en build.gradle.kts

```kotlin
// Se carga automáticamente desde keystore.properties
signingConfigs {
    create("release") {
        keyAlias = keystoreProperties["keyAlias"] as String?
        keyPassword = keystoreProperties["keyPassword"] as String?
        storeFile = keystoreProperties["storeFile"]?.let { 
            rootProject.file(it as String) 
        }
        storePassword = keystoreProperties["storePassword"] as String?
    }
}

// Se aplica en la configuración de release
buildTypes {
    release {
        signingConfig = signingConfigs.getByName("release")
        isMinifyEnabled = true  // Ofuscación de código
    }
}
```

### Generar Firma (Tarea automática)

```bash
./gradlew createKeystore  # Crea keystore si no existe
```

---

## 📦 Construcción de Release

### Proceso de Construcción

```bash
# Opción 1: Build via Gradle (recomendado)
./gradlew assemble          # Solo debug
./gradlew assembleRelease   # Build Release firmado

# Opción 2: Build via Android Studio
# Build > Build Bundle(s) / APK(s) > Build APK(s)
```

### Configuración de Release

**ProGuard** ofuscador el código para:
- Reducir tamaño del APK
- Proteger la propiedad intelectual
- Mejorar seguridad

```gradle
buildTypes {
    release {
        isMinifyEnabled = true
        proguardFiles(
            getDefaultProguardFile("proguard-android-optimize.txt"),
            "proguard-rules.pro"
        )
    }
}
```

### Archivos Generados

Después de compilar:
- **APK Debug:** `app/build/outputs/apk/debug/app-debug.apk`
- **APK Release:** `app/build/outputs/apk/release/app-release.apk`
- **Bundle:** `app/build/outputs/bundle/release/app-release.aab`

---

## 📋 Buenas Prácticas Implementadas

### 1. **Arquitectura Modular**
- Separación clara entre módulos
- Componentes independientes y reutilizables
- Fácil mantenimiento y escalabilidad

### 2. **Jetpack Compose**
- UI declarativa y moderna
- Estado reactivo
- Mejor rendimiento

### 3. **Versionado de Dependencias**
```gradle
// Bill of Materials (BOM) para Compose
implementation(platform(libs.androidx.compose.bom))
```

### 4. **Seguridad**
- Firma digital para producción
- ProGuard para ofuscación
- Permisos mínimos necesarios

### 5. **Build System Robusto**
```gradle
// Kotlin DSL para mayor seguridad de tipos
buildTypes {
    release {
        isMinifyEnabled = true
    }
}
```

### 6. **Testing**
- JUnit para pruebas unitarias
- Espresso para pruebas de UI
- Compose Test para componentes

---

## 🔄 Ciclo de Vida de la Actividad

```
┌────────────────┐
│   onCreate()   │ ← Se crea la actividad, inicializa Compose
└────────┬───────┘
         │
         ▼
┌────────────────┐
│  onStart()     │ ← La actividad es visible
└────────┬───────┘
         │
         ▼
┌────────────────┐
│ onResume()     │ ← La actividad está en primer plano
└────────┬───────┘
         │
      [ACTIVO]
         │
┌────────┴───────┐
│ onPause()      │ ← Otra actividad obtiene el foco
└────────┬───────┘
         │
         ▼
┌────────────────┐
│  onStop()      │ ← La actividad no es visible
└────────┬───────┘
         │
         ▼
┌────────────────┐
│ onDestroy()    │ ← La actividad es destruida
└────────────────┘
```

---

## 🌐 Propiedades de Compilación

**gradle.properties:**
```properties
org.gradle.jvmargs=-Xmx2048m -Dfile.encoding=UTF-8
kotlin.code.style=official
```

**Configuración de Gradle:**
```
- Repositorios: Google, Maven Central, Gradle Plugin Portal
- Resolución: FAIL_ON_PROJECT_REPOS (previene ambigüedades)
- Java Target: 11+ (moderno y estable)
```

---

## 📲 Distribución

### Opción 1: Google Play Store
1. Generar APK/Bundle de release
2. Crear cuenta de desarrollador en Google Play Console
3. Enviar la aplicación para revisión
4. Cumplir políticas de Google Play

### Opción 2: Distribución Directa
1. Compartir APK directamente
2. Los usuarios deben permitir "Instalar desde fuentes desconocidas"

---

## 🤝 Contribuciones

Para contribuir al proyecto:

1. Fork el repositorio
2. Crea una rama con tu feature (`git checkout -b feature/AmazingFeature`)
3. Commits con mensajes claros (`git commit -m 'Add AmazingFeature'`)
4. Push a la rama (`git push origin feature/AmazingFeature`)
5. Abre un Pull Request

---

## 📄 Licencia

Este proyecto pertenece a la Asociación AGAPE de El Salvador.

---

## 📧 Contacto

**Organización:** Asociación AGAPE de El Salvador  
**GitHub:** [@asociacionagapedeelsalvador-creator](https://github.com/asociacionagapedeelsalvador-creator)  
**Ubicación:** San Salvador, El Salvador 🇸🇻

---

## 🎓 Documentación Adicional

- [Documentación de Jetpack Compose](https://developer.android.com/jetpack/compose)
- [Android Developer Guides](https://developer.android.com/guide)
- [Kotlin Documentation](https://kotlinlang.org/docs)
- [Gradle Documentation](https://docs.gradle.org)

---

**Última actualización:** 20 de Mayo de 2026  
**Versión:** 1.0
