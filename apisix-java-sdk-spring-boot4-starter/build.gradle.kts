import org.springframework.boot.gradle.plugin.SpringBootPlugin

plugins {
    alias(libs.plugins.gcloud.common.conventions)

    alias(libs.plugins.gcloud.maven.repository.conventions)

    alias(libs.plugins.gcloud.java.library.conventions)

    alias(libs.plugins.gcloud.java.springboot4.library.conventions)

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
    api(project(":apisix-java-sdk"))
    api(project(":apisix-java-sdk-jackson3"))

    implementation(platform(libs.jackson.bom))

    implementation("org.springframework.boot:spring-boot-starter-validation")
    implementation("org.springframework.boot:spring-boot-starter-json")

    annotationProcessor("org.springframework.boot:spring-boot-autoconfigure-processor")
    annotationProcessor("org.springframework.boot:spring-boot-configuration-processor")

    testImplementation("org.springframework.boot:spring-boot-starter-test") {
        exclude(group = "org.junit.vintage", module = "junit-vintage-engine")
    }
}

val bootJar = tasks.getByName("bootJar") {
    enabled = false
}

val bootRun = tasks.getByName("bootRun") {
    enabled = false
}

val test = tasks.getByName<Test>("test") {
    jvmArgs(listOf("-Dspring.profiles.active=test"))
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
