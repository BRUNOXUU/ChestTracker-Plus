plugins {
    id("fabric-loom")
}

version = "1.1.0+${property("minecraft_version")}"
group = property("maven_group")!!

base {
    archivesName.set("chesttracker-scan")
}

java {
    sourceCompatibility = JavaVersion.VERSION_21
    targetCompatibility = JavaVersion.VERSION_21
}

repositories {
    mavenCentral()
}

dependencies {
    minecraft("com.mojang:minecraft:${property("minecraft_version")}")
    mappings(loom.officialMojangMappings())
    modImplementation("net.fabricmc:fabric-loader:${property("loader_version")}")
    modImplementation("net.fabricmc.fabric-api:fabric-api:${property("fabric-api_version")}")
}

tasks.withType<ProcessResources>().configureEach {
    filesMatching("fabric.mod.json") {
        expand(mapOf("version" to version, "minecraft" to (project.findProperty("ctp_minecraft_range") ?: ">=${project.property("minecraft_version")}")))
    }
}

tasks.withType<JavaCompile>().configureEach {
    options.release.set(21)
}
