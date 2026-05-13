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
        google()
        mavenCentral()
    }
}

rootProject.name = "KashtaKala"

// App modules
include(":app")

// Core modules
include(":core:ui")
include(":core:common")
include(":core:domain")
include(":core:database")
include(":core:network")

// Feature modules (shared)
include(":feature:auth")
include(":feature:dashboard")
include(":feature:profile")
include(":feature:camera")

// Feature modules (project-specific)
include(":feature:waste-tracking")
include(":feature:furniture-catalog")
