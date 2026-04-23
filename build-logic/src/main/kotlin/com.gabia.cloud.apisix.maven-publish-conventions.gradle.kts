import org.gradle.api.publish.maven.MavenPublication

plugins {
    `maven-publish`
}

publishing {
    publications {
        configureEach {
            if (this is MavenPublication) {
                pom {
                    scm {
                        connection = "scm:git:https://gitlab.gabia.com/cloud/system/common-lib/apisix-java-sdk.git"
                        url = "https://gitlab.gabia.com/cloud/system/common-lib/apisix-java-sdk"
                    }
                }
            }
        }
    }
}
