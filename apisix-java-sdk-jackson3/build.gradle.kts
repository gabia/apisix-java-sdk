plugins {
    alias(libs.plugins.gcloud.common.conventions)

    alias(libs.plugins.gcloud.maven.repository.conventions)

    alias(libs.plugins.gcloud.java.library.conventions)

    alias(libs.plugins.gcloud.lombok.conventions)

    alias(libs.plugins.gcloud.maven.publish.conventions)

    id("com.gabia.cloud.apisix.java-library-conventions")

    id("com.gabia.cloud.gradle.java-formatter-conventions")

    id("com.gabia.cloud.apisix.maven-publish-conventions")

    id("com.gabia.cloud.apisix.java-integration-test-fixture-conventions")
}

dependencies {
    compileOnly(libs.jspecify)

    api(project(":apisix-java-sdk"))

    api(platform(libs.jackson3.bom))
    api("tools.jackson.core:jackson-databind")

    "integrationTestFixtureApi"(project(":apisix-java-sdk")) {
        capabilities { requireFeature("integration-test-fixture") }
    }
    "integrationTestFixtureImplementation"(platform(libs.jackson3.bom))
    "integrationTestFixtureImplementation"("tools.jackson.core:jackson-databind")
}

publishing {
    publications {
        create<MavenPublication>("maven") {
            from(components["java"])
        }
    }
}
