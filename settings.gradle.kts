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

rootProject.name = "Omada"
include(":app")
include(":core:util")
include(":core:domain")

project(":core:domain").projectDir = file("core/domain")
project(":core:util").projectDir = file("core/util")
include(":core:network")
include(":core:data")
include(":feature:gallery")
project(":feature:gallery").projectDir = file("feature/gallery")
include(":core:testing")
project(":core:testing").projectDir = file("core/testing")
include(":feature:details")
project(":feature:details").projectDir = file("feature/details")
