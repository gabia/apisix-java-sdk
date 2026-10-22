rootProject.name = "apisix-java-sdk"

pluginManagement {
    repositories {
        maven {
            url = java.net.URI("https://repo.gabia.com/repository/maven-repository")
        }

        gradlePluginPortal()
    }

    includeBuild("build-logic")
}

plugins {
    id("org.gradle.toolchains.foojay-resolver-convention") version("1.0.0")
}

include("apisix-java-sdk")
include("apisix-java-sdk-integration-test")
include("apisix-java-sdk-jackson2")
include("apisix-java-sdk-jackson3")
include("apisix-gcloud-s3gateway")
include("apisix-java-sdk-resilience4j")
include("apisix-java-sdk-bom")
include("apisix-java-sdk-spring-boot3-starter")
include("apisix-java-sdk-spring-boot4-starter")
