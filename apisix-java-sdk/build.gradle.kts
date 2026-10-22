import com.vanniktech.maven.publish.JavaLibrary
import com.vanniktech.maven.publish.JavadocJar
import com.vanniktech.maven.publish.SourcesJar

plugins {
    id("com.gabia.cloud.apisix.lombok-conventions")

    id("com.gabia.cloud.apisix.formatter-conventions")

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

mavenPublishing {
    configure(JavaLibrary(javadocJar = JavadocJar.None(), sourcesJar = SourcesJar.None()))
}
