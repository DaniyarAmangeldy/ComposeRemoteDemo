plugins {
    kotlin("jvm") version "2.1.0"
    kotlin("plugin.serialization") version "2.1.0"
    id("org.jetbrains.kotlin.plugin.compose") version "2.1.0"
    application
}

group = "com.example"
version = "1.0.0"

dependencies {
    implementation("io.ktor:ktor-server-core-jvm:2.3.11")
    implementation("io.ktor:ktor-server-netty-jvm:2.3.11")
    implementation("io.ktor:ktor-server-content-negotiation-jvm:2.3.11")
    implementation("io.ktor:ktor-serialization-kotlinx-json-jvm:2.3.11")
    implementation("io.ktor:ktor-server-cors-jvm:2.3.11")
    implementation("ch.qos.logback:logback-classic:1.4.14")
    implementation("androidx.compose.remote:remote-creation-jvm:1.0.0-alpha11")
    implementation("androidx.compose.remote:remote-core:1.0.0-alpha11")
    implementation(files("libs/remote-creation-compose-1.0.0-alpha11.jar"))
    implementation("org.jetbrains.compose.runtime:runtime:1.10.3")
    implementation("org.jetbrains.compose.ui:ui:1.10.3")
    implementation("org.jetbrains.compose.ui:ui-geometry:1.10.3")
    implementation("org.jetbrains.compose.ui:ui-unit:1.10.3")
}

application {
    mainClass.set("com.example.ApplicationKt")
}

tasks.register<JavaExec>("runTestRemote") {
    mainClass.set("com.example.TestRemoteKt")
    classpath = sourceSets["main"].runtimeClasspath
}

tasks.withType<org.jetbrains.kotlin.gradle.tasks.KotlinCompile> {
    kotlinOptions {
        jvmTarget = "17"
    }
}

configurations.all {
    resolutionStrategy {
        force("org.jetbrains.kotlinx:kotlinx-coroutines-core:1.8.1")
        force("org.jetbrains.kotlinx:kotlinx-coroutines-core-jvm:1.8.1")
    }
}

