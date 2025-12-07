import com.vanniktech.maven.publish.JavaPlatform

plugins {
    id("com.gabia.cloud.apisix.common-conventions")

    id("com.gabia.cloud.apisix.maven-publish-conventions")

    id("com.gabia.cloud.apisix.maven-publish-conventions")

    `java-platform`
}

dependencies {
    constraints {
        api(project(":apisix-java-sdk"))
        api(project(":apisix-gcloud-s3gateway"))
        api(project(":apisix-java-sdk-resilience4j"))
    }
}

mavenPublishing {
    configure(JavaPlatform())
}
