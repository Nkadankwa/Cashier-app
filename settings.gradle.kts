// settings.gradle.kts
pluginManagement {
    repositories {
        google()
        mavenCentral()
        // Add other repositories if needed
    }
}

dependencyResolutionManagement {
    repositories {
        google()
        mavenCentral()
        // Add other repositories if needed
    }
}


rootProject.name = "POS"
include(":app")
