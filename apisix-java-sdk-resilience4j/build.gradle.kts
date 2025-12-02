plugins {
    id("com.gabia.cloud.apisix.java-library-conventions")

    id("com.gabia.cloud.gradle.lombok-conventions")

    id("com.gabia.cloud.gradle.maven-publish-conventions")

    id("com.gabia.cloud.apisix.maven-publish-conventions")

    id("com.gabia.cloud.apisix.java-integration-test-conventions")
}

java {
    toolchain {
        languageVersion.set(JavaLanguageVersion.of(21))
    }
}

dependencies {
    compileOnly(libs.jspecify)

    implementation(project(":apisix-java-sdk"))

    implementation(platform(libs.jackson.bom))
    compileOnly("com.fasterxml.jackson.core:jackson-annotations")
    implementation("com.fasterxml.jackson.core:jackson-databind")

    api("io.github.resilience4j:resilience4j-retry:2.3.0")

    testImplementation(platform(libs.mockito.bom))
    testImplementation("org.mockito:mockito-junit-jupiter")
}

publishing {
    publications {
        create<MavenPublication>("maven") {
            from(components["java"])
        }
    }
}
