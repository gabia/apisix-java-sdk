import com.vanniktech.maven.publish.JavaLibrary
import com.vanniktech.maven.publish.JavadocJar
import com.vanniktech.maven.publish.SourcesJar

plugins {
    id("com.gabiacloud.apisix.java-library-conventions")

    id("com.gabiacloud.apisix.formatter-conventions")

    id("com.gabiacloud.apisix.lombok-conventions")

    id("com.gabiacloud.apisix.maven-publish-conventions")

    id("com.gabiacloud.apisix.java-integration-test-fixture-conventions")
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

mavenPublishing {
    configure(JavaLibrary(javadocJar = JavadocJar.None(), sourcesJar = SourcesJar.None()))
}
