pluginManagement {
    repositories {
        google {
            content {
                includeGroupByRegex("com\\.android.*")
                includeGroupByRegex("com\\.google.*")
                includeGroupByRegex("androidx.*")
            }
        }
        mavenCentral()
        gradlePluginPortal()
    }
}
plugins {
    id("org.gradle.toolchains.foojay-resolver-convention") version "1.0.0"
}
dependencyResolutionManagement {
    repositoriesMode.set(RepositoriesMode.FAIL_ON_PROJECT_REPOS)
    repositories {
        google()
        mavenCentral()
    }
}

rootProject.name = "My Application"
include(":HappyBirthday!")
include(":practice_compose_article")
include(":buisness_card")
include(":diceroller")
include(":lemonade")
include(":tiptime")
include(":affirmations")
include(":grid")
include(":lunch-tray")
project(":lunch-tray").projectDir =
    File(rootDir, "basic-android-kotlin-compose-training-lunch-tra/app/")
include(":coffe-app")
project(":coffe-app").projectDir =
    File(rootDir, "coffe-app/app/")
