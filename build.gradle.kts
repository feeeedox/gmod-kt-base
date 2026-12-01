plugins {
    kotlin("jvm") version "2.4.21"
    id("com.gradleup.shadow") version "9.6.1"
}

group = "gmod"
version = "1.0-SNAPSHOT"

repositories {
    mavenCentral()
    maven { url = uri("https://jitpack.io") }
}

dependencies {
    compileOnly("com.github.feeeedox.gmod-kt:gmod-kt-api:0.1.0")
    implementation("com.github.feeeedox.gmod-kt:gmod-kt-utils:0.1.0") // Every module has it's own classpath, so we don't have to relocate the utility module.
}

tasks.jar {
    manifest.attributes("Gmod-Module-Class" to "gmod.BaseModule")
}

tasks.shadowJar {
    archiveFileName.set("${project.name}.jar")
    dependencies {
        exclude(dependency("org.jetbrains.kotlin:kotlin-stdlib:.*"))
    }
}

tasks.register<Sync>("buildModule") {
    group = "build"
    description = "Stage the gmod-kt module for a Garry's Mod server"
    dependsOn(tasks.named("shadowJar"))
    into(layout.buildDirectory.dir("dist/garrysmod"))
    from(tasks.named("shadowJar")) { into("kotlin/modules") }
}

kotlin {
    jvmToolchain(21)
}