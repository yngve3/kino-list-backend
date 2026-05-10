plugins {
    alias(libs.plugins.kotlin.jvm)
    application
}

application {
    mainClass = "com.kinolist.migrator.MigratorApplicationKt"
}

kotlin {
    jvmToolchain(21)
}

dependencies {
    implementation(project(":common"))

    implementation(libs.logback.classic)

    testImplementation(kotlin("test"))
}
