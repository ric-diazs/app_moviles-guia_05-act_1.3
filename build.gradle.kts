plugins {
    kotlin("jvm") version "2.2.0"
    //application // Habilitado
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

// Agregado
/*
application {
    mainClass.set("MainKt")
}
*/

tasks.test {
    useJUnitPlatform()
}
kotlin {
    jvmToolchain(21)
}