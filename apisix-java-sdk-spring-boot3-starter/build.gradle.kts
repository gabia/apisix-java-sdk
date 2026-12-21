import com.vanniktech.maven.publish.JavaLibrary
import com.vanniktech.maven.publish.JavadocJar
import com.vanniktech.maven.publish.SourcesJar

plugins {
    id("com.gabia.cloud.apisix.formatter-conventions")

    id("com.gabia.cloud.apisix.java-library-conventions")

    id("com.gabia.cloud.apisix.lombok-conventions")

    id("com.gabia.cloud.apisix.maven-publish-conventions")
}

dependencies {
    implementation(platform(libs.spring.boot3.dependencies))
    annotationProcessor(platform(libs.spring.boot3.dependencies))
    annotationProcessor("org.springframework.boot:spring-boot-autoconfigure-processor")
    annotationProcessor("org.springframework.boot:spring-boot-configuration-processor")

    testImplementation(platform(libs.spring.boot3.dependencies))
    testImplementation("org.springframework.boot:spring-boot-starter-test")

    api(project(":apisix-java-sdk"))
    api(project(":apisix-java-sdk-jackson2"))

    implementation("org.springframework.boot:spring-boot-starter")
    implementation("org.springframework.boot:spring-boot-starter-json")
    implementation("org.springframework.boot:spring-boot-starter-validation")
}

tasks.test {
    jvmArgs("-Dspring.profiles.active=test")
}

mavenPublishing {
    configure(JavaLibrary(javadocJar = JavadocJar.None(), sourcesJar = SourcesJar.None()))
}
