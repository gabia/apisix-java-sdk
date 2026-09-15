plugins {
    alias(libs.plugins.gcloud.common.conventions)

    alias(libs.plugins.gcloud.maven.repository.conventions)

    alias(libs.plugins.gcloud.java.library.conventions)

    alias(libs.plugins.gcloud.lombok.conventions)

    alias(libs.plugins.gcloud.maven.publish.conventions)

    id("com.gabia.cloud.gradle.java-formatter-conventions")

    id("com.gabia.cloud.apisix.java-library-conventions")

    id("com.gabia.cloud.apisix.maven-publish-conventions")

    id("com.gabia.cloud.apisix.java-integration-test-conventions")
}

dependencies {
    compileOnly(libs.jspecify)

    implementation(project(":apisix-java-sdk"))

    implementation(platform(libs.jackson.bom))
    compileOnly("com.fasterxml.jackson.core:jackson-annotations")
    implementation("com.fasterxml.jackson.core:jackson-databind")
}

publishing {
    publications {
        create<MavenPublication>("maven") {
            from(components["java"])
        }
    }
}
