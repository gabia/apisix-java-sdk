plugins {
    id("com.gabia.cloud.gradle.common-conventions")

    id("com.gabia.cloud.gradle.maven-publish-conventions")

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

publishing {
    publications {
        create<MavenPublication>("maven") {
            val javaPlatform by components.getting

            from(javaPlatform)
        }
    }
}
