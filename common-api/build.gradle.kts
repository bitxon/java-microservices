plugins {
    `java-library`
    id("io.freefair.lombok") version "9.8.3"
}

group = "bitxon.common"
version = "1.0-SNAPSHOT"

java {
    toolchain {
        languageVersion.set(JavaLanguageVersion.of(25))
    }
}

repositories {
    mavenCentral()
}

dependencies {
    implementation("jakarta.validation:jakarta.validation-api:3.1.1")
}
