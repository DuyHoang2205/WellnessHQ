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
    versionCatalogs {
        create("hqlibs") {
            from(files("gradle/libs.versions.toml"))
        }
    }
}
rootProject.name = "WellnessHQApplication"
include(":app")
