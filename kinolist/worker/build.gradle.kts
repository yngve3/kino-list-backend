plugins {
    alias(libs.plugins.kotlin.jvm)
    application
}

application {
    mainClass = "com.kinolist.worker.WorkerApplicationKt"
}

kotlin {
    jvmToolchain(21)
}

dependencies {
    implementation(project(":shared-kernel"))
    implementation(project(":common"))

    implementation(libs.logback.classic)

    testImplementation(kotlin("test"))
}
