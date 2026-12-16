import org.jetbrains.kotlin.gradle.dsl.JvmTarget

plugins {
    // Keep in sync with the Kotlin version bundled by the client
    kotlin("jvm") version "2.5.0"
}

version = providers.gradleProperty("addonVersion").get()

repositories {
    mavenLocal()
    mavenCentral()
    maven("https://jitpack.io")
}

dependencies {
    // compileOnly: the client provides both at runtime
    compileOnly("com.shindoclient:AddonAPI:v0.1.0")
    compileOnly(kotlin("stdlib"))
}

kotlin {
    compilerOptions {
        // Minecraft 1.8.9 runs on Java 8
        jvmTarget.set(JvmTarget.JVM_1_8)
        freeCompilerArgs.add("-Xjdk-release=1.8")
    }
}

tasks.withType<JavaCompile>().configureEach {
    options.release.set(8)
}

tasks.processResources {
    val addonVersion = project.version.toString()
    inputs.property("version", addonVersion)
    filesMatching("shindo.addon.json") {
        expand("version" to addonVersion)
    }
}

tasks.register<Copy>("installAddon") {
    group = "shindo"
    description = "Builds the addon and copies it into <gameDir>/shindo/addons"
    val gameDir = providers.gradleProperty("gameDir")
    from(tasks.jar)
    into(gameDir.map { "$it/shindo/addons" }.orElse(layout.projectDirectory.dir("run/shindo/addons").asFile.path))
}
