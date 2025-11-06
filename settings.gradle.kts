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
dependencyResolutionManagement {
    repositoriesMode.set(RepositoriesMode.FAIL_ON_PROJECT_REPOS)
    repositories {
        gradlePluginPortal()
        google()
        mavenCentral()
    }
}

rootProject.name = "ThousandCourses2"
include(":app")
include(":core:di")
include(":core:model")
include(":core:network")
include(":core:database")
include(":core:utils")
include(":features:auth")
include(":features:courses")
include(":features:profile")
include(":features:favorites")
include(":core:ui")
include(":core:navigation")
