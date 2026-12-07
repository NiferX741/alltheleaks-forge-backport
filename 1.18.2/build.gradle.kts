plugins {
    id("net.neoforged.moddev.legacyforge") version "2.0.88"
}

val minecraftVersion: String by extra
val minecraftVersionRange: String by extra
val forgeVersion: String by extra
val forgeVersionRange: String by extra
val loaderVersionRange: String by extra
val modId: String by extra
val modName: String by extra
val modLicense: String by extra
val modVersion: String by extra
val modAuthors: String by extra
val modDescription: String by extra

base {
    archivesName.set(modId)
    version = modVersion
    group = "dev.uncandango.alltheleaks"
}

java.toolchain.languageVersion.set(JavaLanguageVersion.of(17))

legacyForge {
    version = "1.18.2-40.3.12"
    runs {
        register("client") {
            client()
        }
    }
    mods {
        register(modId) {
            sourceSet(sourceSets.main.get())
        }
    }
}

mixin {
    add(sourceSets.main.get(), "alltheleaks.refmap.json")
    config("alltheleaks.mixins.json")
}

dependencies {
    annotationProcessor("org.spongepowered:mixin:0.8.5:processor")
}

tasks.withType<Jar>().configureEach {
    manifest.attributes(
        mapOf(
            "MixinConfigs" to "alltheleaks.mixins.json",
            "Specification-Title" to "AllTheLeaks-1.18.2",
            "Specification-Vendor" to modAuthors,
            "Specification-Version" to modVersion,
            "Implementation-Title" to "AllTheLeaks-1.18.2",
            "Implementation-Version" to version,
            "Implementation-Vendor" to modAuthors
        )
    )
}

tasks.processResources {
    val replaceProperties = mapOf(
        "minecraft_version_range" to minecraftVersionRange,
        "forge_version_range" to forgeVersionRange,
        "loader_version_range" to loaderVersionRange,
        "mod_id" to modId,
        "mod_name" to modName,
        "mod_license" to modLicense,
        "mod_version" to modVersion,
        "mod_authors" to modAuthors,
        "mod_description" to modDescription
    )
    inputs.properties(replaceProperties)
    filesMatching("META-INF/mods.toml") {
        expand(replaceProperties)
    }
}

tasks.register("printClasspath") {
    val files = sourceSets.main.get().compileClasspath
    doLast {
        files.files.forEach { println(it.absolutePath) }
    }
}
