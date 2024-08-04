// Top-level build.gradle.kts
plugins {
    id("com.android.application") version "8.0.0" apply false
    id("com.android.library") version "8.0.0" apply false
    kotlin("android") version "2.1.10" apply false
}

buildscript {
    dependencies {
        classpath("com.android.tools.build:gradle:8.5.1")
    }
}

allprojects {
}
