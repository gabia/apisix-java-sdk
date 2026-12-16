plugins {
    alias(libs.plugins.gcloud.common.conventions)

    alias(libs.plugins.gcloud.maven.repository.conventions)

    alias(libs.plugins.gcloud.java.library.conventions)

    alias(libs.plugins.gcloud.lombok.conventions)

    alias(libs.plugins.gcloud.pmd.conventions)

    alias(libs.plugins.gcloud.checkstyle.conventions)

    alias(libs.plugins.gcloud.maven.publish.conventions)

    id("com.gabia.cloud.apisix.java-library-conventions")

    id("com.gabia.cloud.apisix.pmd-conventions")

    id("com.gabia.cloud.gradle.java-formatter-conventions")

    id("com.gabia.cloud.apisix.maven-publish-conventions")

    id("com.gabia.cloud.apisix.java-integration-test-fixture-conventions")
}

dependencies {
    compileOnly(libs.jspecify)

    api(project(":apisix-java-sdk"))

    implementation(platform(libs.slf4j.bom))
    compileOnly("org.slf4j:slf4j-api")

    api(platform(libs.jackson.bom))
    api("com.fasterxml.jackson.core:jackson-databind")
    runtimeOnly("com.fasterxml.jackson.datatype:jackson-datatype-jsr310")

    "integrationTestFixtureApi"(project(":apisix-java-sdk")) {
        capabilities { requireFeature("integration-test-fixture") }
    }
    "integrationTestFixtureImplementation"(platform(libs.jackson.bom))
    "integrationTestFixtureImplementation"("com.fasterxml.jackson.core:jackson-databind")
}

tasks.named<Pmd>("pmdMain") {
    ruleSets = emptyList()
    ruleSetFiles = files()
    ruleSetConfig = resources.text.fromArchiveEntry(
        configurations.named("pmdRule"),
        "presets/library.xml",
    )
}

tasks.named<Pmd>("pmdTest") {
    ruleSets = emptyList()
    ruleSetFiles = files()
    ruleSetConfig = resources.text.fromArchiveEntry(
        configurations.named("pmdRule"),
        "presets/library-test.xml",
    )
}

tasks.named<Pmd>("pmdIntegrationTestFixture") {
    ruleSets = emptyList()
    ruleSetFiles = files()
    ruleSetConfig = resources.text.fromArchiveEntry(
        configurations.named("pmdRule"),
        "presets/library-test.xml",
    )
}

publishing {
    publications {
        create<MavenPublication>("maven") {
            from(components["java"])
        }
    }
}
