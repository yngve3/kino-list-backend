rootProject.name = "kino-list"

pluginManagement {
    repositories {
        mavenCentral()
        gradlePluginPortal()
    }
}

dependencyResolutionManagement {
    repositories {
        mavenCentral()
    }
    versionCatalogs {
        create("ktorLibs").from("io.ktor:ktor-version-catalog:3.4.0")
    }
}

plugins {
    id("org.gradle.toolchains.foojay-resolver-convention") version "1.0.0"
}

include(
    "api",
    "worker",
    "outbox-processor",
    "migrator",
    "list-engine",
    "shared-kernel",
    "common",
)

project(":api").projectDir = file("kinolist/api")
project(":worker").projectDir = file("kinolist/worker")
project(":outbox-processor").projectDir = file("kinolist/outbox-processor")
project(":migrator").projectDir = file("kinolist/migrator")
project(":list-engine").projectDir = file("kinolist/list-engine")
project(":shared-kernel").projectDir = file("kinolist/shared-kernel")
project(":common").projectDir = file("kinolist/common")
