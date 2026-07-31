import org.jetbrains.kotlin.gradle.dsl.JvmTarget
import org.jetbrains.kotlin.gradle.tasks.KotlinCompile

plugins {
    id("net.fabricmc.fabric-loom") version "1.17-SNAPSHOT"
    id("maven-publish")
    id("org.jetbrains.kotlin.jvm") version "2.4.10"
}

version = project.property("mod_version")!!
group = project.property("maven_group")!!

base {
    archivesName = project.property("archives_base_name").toString()
}

repositories {
    maven { url = uri("https://masa.dy.fi/maven/sakura-ryoko") }
    maven { url = uri("https://maven.fallenbreath.me/releases") }
}

dependencies {
    minecraft("com.mojang:minecraft:${project.property("minecraft_version")}")
    implementation("net.fabricmc:fabric-loader:${project.property("loader_version")}")

    implementation("net.fabricmc:fabric-language-kotlin:${project.property("fabric_kotlin_version")}")
    implementation("fi.dy.masa.malilib:malilib-fabric-${project.property("minecraft_version")}:${project.property("malilib_version")}")
    include(implementation("me.fallenbreath:conditional-mixin-fabric:${project.property("conditionalmixin_version")}")!!)

    implementation("net.fabricmc.fabric-api:fabric-api:${project.property("fabric_version")}")

    testImplementation(kotlin("test"))
    testRuntimeOnly("org.junit.platform:junit-platform-launcher")
}

tasks.test {
    useJUnitPlatform()
}

tasks.processResources {
    val expandMap = mapOf(
        "mod_id" to project.property("mod_id").toString(),
        "version" to project.version.toString()
    )

    expandMap.forEach { (k, v) -> inputs.property(k, v) }

    filesMatching("fabric.mod.json") {
        expand(expandMap)
    }
}

tasks.withType<JavaCompile>().configureEach {
    options.release = 25
}

tasks.withType<KotlinCompile>().all {
    compilerOptions {
        jvmTarget = JvmTarget.JVM_25
    }
}

tasks.jar {
    from("LICENSE") {
        rename { "${it}_${project.base.archivesName.get()}" }
    }
}

java {
    withSourcesJar()

    sourceCompatibility = JavaVersion.VERSION_25
    targetCompatibility = JavaVersion.VERSION_25
}

publishing {
    publications {
        create<MavenPublication>("mavenJava") {
            from(components["java"])
        }
    }
    repositories {}
}
