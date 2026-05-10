plugins {
    alias(libs.plugins.kotlin.jvm)
    application
}

application {
    mainClass = "com.kinolist.outboxprocessor.OutboxProcessorApplicationKt"
}

kotlin {
    jvmToolchain(21)
}

dependencies {
    implementation(project(":shared-kernel"))
    implementation(project(":common"))

    implementation(libs.damirdenisTudor.ktorServerRabbitmq)
    implementation(libs.logback.classic)

    testImplementation(kotlin("test"))
}
