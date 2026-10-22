plugins {
    alias(libs.plugins.gcloud.common.conventions)

    alias(libs.plugins.gcloud.maven.repository.conventions)

    alias(libs.plugins.gcloud.java.library.conventions)

    alias(libs.plugins.gcloud.lombok.conventions)

    alias(libs.plugins.gcloud.maven.publish.conventions)

    id("com.gabia.cloud.gradle.java-formatter-conventions")

    id("com.gabia.cloud.apisix.java-library-conventions")

    id("com.gabia.cloud.apisix.maven-publish-conventions")

    id("com.gabia.cloud.apisix.java-integration-test-fixture-conventions")
}

dependencies {
    compileOnly(libs.jspecify)

    compileOnly(platform(libs.slf4j.bom))
    compileOnly("org.slf4j:slf4j-api")

    compileOnly(platform(libs.jackson.bom))
    compileOnly("com.fasterxml.jackson.core:jackson-annotations")

    "integrationTestFixtureImplementation"(platform(libs.testcontainers.bom))
    "integrationTestFixtureImplementation"("org.testcontainers:testcontainers")
    "integrationTestFixtureImplementation"("io.github.cdimascio:dotenv-java:3.2.0")

}

publishing {
    publications {
        create<MavenPublication>("maven") {
            from(components["java"])
        }
    }
}
