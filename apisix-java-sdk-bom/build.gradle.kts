import com.vanniktech.maven.publish.JavaPlatform

plugins {
    id("com.gabia.cloud.apisix.common-conventions")

    id("com.gabia.cloud.apisix.maven-publish-conventions")

    `java-platform`
}

dependencies {
    constraints {
        api(project(":apisix-java-sdk"))
        api(project(":apisix-java-sdk-jackson2"))
        api(project(":apisix-java-sdk-jackson3"))
        api(project(":apisix-gcloud-s3gateway"))
        api(project(":apisix-java-sdk-resilience4j"))
        api(project(":apisix-java-sdk-spring-boot3-starter"))
        api(project(":apisix-java-sdk-spring-boot4-starter"))
    }
}

mavenPublishing {
    configure(JavaPlatform())
}
