import com.vanniktech.maven.publish.JavaLibrary
import com.vanniktech.maven.publish.JavadocJar
import com.vanniktech.maven.publish.SourcesJar

plugins {
    id("com.gabia.cloud.apisix.lombok-conventions")

    id("com.gabia.cloud.apisix.formatter-conventions")

    id("com.gabia.cloud.apisix.java-library-conventions")

    id("com.gabia.cloud.apisix.maven-publish-conventions")

    id("com.gabia.cloud.apisix.java-integration-test-conventions")
}

dependencies {
    compileOnly(libs.jspecify)

    implementation(platform(libs.slf4j.bom))
    compileOnly("org.slf4j:slf4j-api")

    implementation(platform(libs.jackson.bom))
    implementation("com.fasterxml.jackson.core:jackson-databind")
    implementation("com.fasterxml.jackson.datatype:jackson-datatype-jsr310")

    integrationTestImplementation(platform(libs.testcontainers.bom))
    integrationTestImplementation("org.testcontainers:testcontainers")
    integrationTestImplementation("org.testcontainers:testcontainers-junit-jupiter")

    integrationTestImplementation(platform(libs.jackson.bom))
    integrationTestImplementation("com.fasterxml.jackson.core:jackson-databind")
    integrationTestImplementation("com.fasterxml.jackson.datatype:jackson-datatype-jsr310")

    integrationTestImplementation("io.github.cdimascio:dotenv-java:3.2.0")
}

mavenPublishing {
    configure(JavaLibrary(javadocJar = JavadocJar.None(), sourcesJar = SourcesJar.None()))
}
