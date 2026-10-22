plugins {
    alias(libs.plugins.gcloud.common.conventions)

    alias(libs.plugins.gcloud.maven.publish.conventions)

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

publishing {
    publications {
        create<MavenPublication>("maven") {
            val javaPlatform by components.getting

            from(javaPlatform)
        }
    }
}
