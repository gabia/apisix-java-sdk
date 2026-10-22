import com.vanniktech.maven.publish.JavaLibrary
import com.vanniktech.maven.publish.JavadocJar
import com.vanniktech.maven.publish.SourcesJar

plugins {
    id("com.gabia.cloud.apisix.lombok-conventions")

    id("com.gabia.cloud.apisix.formatter-conventions")

    id("com.gabia.cloud.apisix.java-library-conventions")

    id("com.gabia.cloud.apisix.maven-publish-conventions")
}

dependencies {
    compileOnly(libs.jspecify)

    implementation(project(":apisix-java-sdk"))

    compileOnly(platform(libs.jackson.bom))
    compileOnly("com.fasterxml.jackson.core:jackson-annotations")

    testImplementation(platform(libs.jackson.bom))
    testImplementation("com.fasterxml.jackson.core:jackson-databind")
}

mavenPublishing {
    configure(JavaLibrary(javadocJar = JavadocJar.None(), sourcesJar = SourcesJar.None()))
}
