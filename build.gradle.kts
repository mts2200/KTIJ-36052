plugins {
    kotlin("jvm") version "1.9.24"
}

group = "ru.mts2200"
version = "1.0-SNAPSHOT"

repositories {
    mavenCentral()
}

dependencies {
    // NO-OP
}

kotlin {
    jvmToolchain(8)
}
