import org.springframework.boot.gradle.plugin.SpringBootPlugin

plugins {

    alias(libs.plugins.gcloud.java.library.conventions)

    alias(libs.plugins.gcloud.lombok.conventions)

    alias(libs.plugins.gcloud.maven.publish.conventions)

    alias(libs.plugins.gcloud.java.formatter.conventions)

    id("com.gabia.cloud.apisix.java-library-conventions")

    id("com.gabia.cloud.apisix.maven-publish-conventions")

    id("org.springframework.boot") version "4.1.0"
}

dependencies {
    api(project(":apisix-java-sdk"))

    implementation(platform(SpringBootPlugin.BOM_COORDINATES))
    implementation(platform(libs.jackson.bom))
    annotationProcessor(platform((SpringBootPlugin.BOM_COORDINATES)))

    implementation("org.springframework.boot:spring-boot-starter")
    implementation("org.springframework.boot:spring-boot-starter-validation")
    implementation("com.fasterxml.jackson.core:jackson-databind")
    runtimeOnly("com.fasterxml.jackson.datatype:jackson-datatype-jsr310")

    annotationProcessor("org.springframework.boot:spring-boot-autoconfigure-processor")
    annotationProcessor("org.springframework.boot:spring-boot-configuration-processor")

    testImplementation("org.springframework.boot:spring-boot-starter-test") {
        exclude(group = "org.junit.vintage", module = "junit-vintage-engine")
    }
}

val bootJar by tasks.getting {
    enabled = false
}

val bootRun by tasks.getting {
    enabled = false
}

val test by tasks.getting(Test::class) {
    jvmArgs(listOf("-Dspring.profiles.active=test"))
}

publishing {
    publications {
        create<MavenPublication>("maven") {
            from(components["java"])
        }
    }
}
