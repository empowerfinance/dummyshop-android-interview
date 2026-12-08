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
    }
}

rootProject.name = "interview-dummyshop"
include(":app")

// Features
include(":feature:products")
include(":feature:cart")

// Foundation
include(":core:analytics")
include(":core:arch")
include(":core:networking")
include(":design-system")

