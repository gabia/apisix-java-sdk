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
                        connection = "scm:git:https://github.com/gabia/apisix-java-sdk.git"
                        url = "https://github.com/gabia/apisix-java-sdk"
                    }
                }
            }
        }
    }
}
