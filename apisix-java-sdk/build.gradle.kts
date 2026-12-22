import com.vanniktech.maven.publish.JavaLibrary
import com.vanniktech.maven.publish.JavadocJar
import com.vanniktech.maven.publish.SourcesJar

plugins {
    id("com.gabiacloud.apisix.formatter-conventions")

    id("com.gabiacloud.apisix.java-library-conventions")

    id("com.gabiacloud.apisix.lombok-conventions")

    id("com.gabiacloud.apisix.maven-publish-conventions")

    id("com.gabiacloud.apisix.java-integration-test-fixture-conventions")
}

dependencies {
    compileOnly(libs.jspecify)

    compileOnly(platform(libs.slf4j.bom))
    compileOnly("org.slf4j:slf4j-api")

    api("com.fasterxml.jackson.core:jackson-annotations:2.23")

    "integrationTestFixtureImplementation"(platform(libs.testcontainers.bom))
    "integrationTestFixtureImplementation"("org.testcontainers:testcontainers")
    "integrationTestFixtureImplementation"("io.github.cdimascio:dotenv-java:3.2.0")

}

mavenPublishing {
    configure(JavaLibrary(javadocJar = JavadocJar.None(), sourcesJar = SourcesJar.None()))
}
