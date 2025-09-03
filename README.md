# Desarrollo guía 5: Simulador de autenticación de usuario.

Acá se encuentra el desarrollo de la Guía 5 de la actividad 1.3 sobre programación asincrónica en Kotlin. El código que se encuentra en este repositorio, simula el comportamiento del proceso de autenticación de usuario mediante el uso de **corrutinas** y del modelado de **clases selladas** (*sealed classes*) y **clases de datos** (*data classes*).

Este programa puede ser ejecutado en IDEs como IntelliJ IDEA u otros. En caso contrario, se puede ejecutar usando el Wrapper de Gradle. Para ello, primero se debe habilitar el plugin `application` en el archivo [`build.gradle.kts`](./build.gradle.kts) como se aprecia a continuación:

```kt
plugins {
    kotlin("jvm") version "2.2.0"
    application // Habilitado
}

group = "org.example"
version = "1.0-SNAPSHOT"

repositories {
    mavenCentral()
}

dependencies {
    testImplementation(kotlin("test"))
    implementation("org.jetbrains.kotlinx:kotlinx-coroutines-core:1.10.2")
}

// Habilitado
application {
    mainClass.set("MainKt")
}

tasks.test {
    useJUnitPlatform()
}
kotlin {
    jvmToolchain(21)
}
```

Posteriormente, estando en la carpeta raíz se ejecuta el Wrapper, según si uno está usando Windows:

```
.\gradlew.bat clean run --no-daemon --console=plain
```

O algún sistema operativo/distribución UNIX:

```sh
./gradlew clean run --no-daemon --console=plain
```

Con esas instrucciones, el programa escrito en Kotlin se ejecutará correctamente.

