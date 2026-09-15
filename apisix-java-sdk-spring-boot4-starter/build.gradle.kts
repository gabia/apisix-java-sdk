import org.springframework.boot.gradle.plugin.SpringBootPlugin

plugins {
    alias(libs.plugins.gcloud.common.conventions)

    alias(libs.plugins.gcloud.maven.repository.conventions)

    alias(libs.plugins.gcloud.java.library.conventions)

    alias(libs.plugins.gcloud.java.springboot4.library.conventions)

    alias(libs.plugins.gcloud.lombok.conventions)

    alias(libs.plugins.gcloud.maven.publish.conventions)

    id("com.gabia.cloud.gradle.java-formatter-conventions")

    id("com.gabia.cloud.apisix.java-library-conventions")

    id("com.gabia.cloud.apisix.maven-publish-conventions")
}

dependencies {
    api(project(":apisix-java-sdk"))

    implementation(platform(libs.jackson.bom))

    implementation("org.springframework.boot:spring-boot-starter-validation")
    implementation("com.fasterxml.jackson.core:jackson-databind")
    runtimeOnly("com.fasterxml.jackson.datatype:jackson-datatype-jsr310")
}

publishing {
    publications {
        create<MavenPublication>("maven") {
            from(components["java"])
        }
    }
}
