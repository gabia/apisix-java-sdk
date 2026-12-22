import com.vanniktech.maven.publish.JavaLibrary
import com.vanniktech.maven.publish.JavadocJar
import com.vanniktech.maven.publish.SourcesJar

plugins {
    id("com.gabiacloud.apisix.formatter-conventions")

    id("com.gabiacloud.apisix.java-library-conventions")

    id("com.gabiacloud.apisix.lombok-conventions")

    id("com.gabiacloud.apisix.maven-publish-conventions")
}

dependencies {
    compileOnly(libs.jspecify)

    implementation(project(":apisix-java-sdk"))

    api("io.github.resilience4j:resilience4j-retry:2.4.0")

    testImplementation(platform(libs.mockito.bom))
    testImplementation("org.mockito:mockito-junit-jupiter")
}

mavenPublishing {
    configure(JavaLibrary(javadocJar = JavadocJar.None(), sourcesJar = SourcesJar.None()))
}
