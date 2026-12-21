import com.vanniktech.maven.publish.JavaLibrary
import com.vanniktech.maven.publish.JavadocJar
import com.vanniktech.maven.publish.SourcesJar

plugins {
    id("com.gabia.cloud.apisix.java-library-conventions")

    id("com.gabia.cloud.apisix.formatter-conventions")

    id("com.gabia.cloud.apisix.lombok-conventions")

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

mavenPublishing {
    configure(JavaLibrary(javadocJar = JavadocJar.None(), sourcesJar = SourcesJar.None()))
}
