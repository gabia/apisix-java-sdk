plugins {
    alias(libs.plugins.gcloud.common.conventions)

    alias(libs.plugins.gcloud.maven.repository.conventions)

    alias(libs.plugins.gcloud.java.library.conventions)

    alias(libs.plugins.gcloud.lombok.conventions)

    alias(libs.plugins.gcloud.pmd.conventions)

    alias(libs.plugins.gcloud.checkstyle.conventions)

    alias(libs.plugins.gcloud.maven.publish.conventions)

    id("com.gabia.cloud.gradle.java-formatter-conventions")

    id("com.gabia.cloud.apisix.java-library-conventions")

    id("com.gabia.cloud.apisix.pmd-conventions")

    id("com.gabia.cloud.apisix.maven-publish-conventions")
}

dependencies {
    compileOnly(libs.jspecify)

    implementation(project(":apisix-java-sdk"))

    api("io.github.resilience4j:resilience4j-retry:2.4.0")

    testImplementation(platform(libs.mockito.bom))
    testImplementation("org.mockito:mockito-junit-jupiter")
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

publishing {
    publications {
        create<MavenPublication>("maven") {
            from(components["java"])
        }
    }
}
