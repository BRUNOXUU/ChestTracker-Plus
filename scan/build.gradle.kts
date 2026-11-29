plugins {
    id("net.fabricmc.fabric-loom")
}

version = "1.1.0+${property("minecraft_version")}"
group = property("maven_group")!!

base {
    archivesName.set("chesttracker-scan")
}

java {
    sourceCompatibility = JavaVersion.VERSION_25
    targetCompatibility = JavaVersion.VERSION_25
}

repositories {
    mavenCentral()
    maven("https://libraries.minecraft.net/")
}

dependencies {
    minecraft("com.mojang:minecraft:${property("minecraft_version")}")
    implementation("net.fabricmc:fabric-loader:${property("loader_version")}")
    implementation("net.fabricmc.fabric-api:fabric-api:${property("fabric-api_version")}")
}

tasks.withType<ProcessResources>().configureEach {
    filesMatching("fabric.mod.json") {
        expand(mapOf("version" to version, "minecraft" to (project.findProperty("ctp_minecraft_range") ?: ">=${project.property("minecraft_version")}")))
    }
}

tasks.withType<JavaCompile>().configureEach {
    options.release.set(25)
}
