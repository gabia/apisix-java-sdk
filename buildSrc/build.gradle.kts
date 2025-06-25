import java.net.URI

plugins {
    `kotlin-dsl`
}

repositories {
    mavenLocal()
    maven {
        url = URI.create("https://dev-nexus.gabia.com/repository/maven-public")
    }
    gradlePluginPortal()
}

dependencies {
    implementation(libs.gradle.gcloud.conventions)
}
