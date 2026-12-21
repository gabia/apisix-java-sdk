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
    implementation(platform(libs.spring.boot4.dependencies))
    annotationProcessor(platform(libs.spring.boot4.dependencies))
    testImplementation(platform(libs.spring.boot4.dependencies))
    implementation("org.springframework.boot:spring-boot-starter")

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

tasks.test {
    jvmArgs("-Dspring.profiles.active=test")
}

mavenPublishing {
    configure(JavaLibrary(javadocJar = JavadocJar.None(), sourcesJar = SourcesJar.None()))
}
