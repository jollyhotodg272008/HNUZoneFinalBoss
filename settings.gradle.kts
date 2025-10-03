// settings.gradle.kts
pluginManagement {
    repositories {
        google()
        mavenCentral()
        gradlePluginPortal()
    }
}
dependencyResolutionManagement {
    repositoriesMode.set(RepositoriesMode.FAIL_ON_PROJECT_REPOS)
    repositories {
        google()
        mavenCentral()
        // Adding JitPack as an alternative repository for GitHub projects
        maven { url = uri("https://jitpack.io") }
    }
}

rootProject.name = "HNUZoneFinalBoss" // This should match your project name
include(":app")
        