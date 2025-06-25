import java.net.URI

plugins {
    `kotlin-dsl`
}

repositories {
    mavenLocal()
    gradlePluginPortal()
}

dependencies {
    implementation(libs.gradle.gcloud.conventions)
}
