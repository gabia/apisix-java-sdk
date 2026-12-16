import org.gradle.api.plugins.jvm.JvmTestSuite

plugins {
    java
}


java {
    toolchain {
        languageVersion.set(JavaLanguageVersion.of(21))
    }
}

val junitVersion = the<VersionCatalogsExtension>().named("libs").findVersion("junit").get().requiredVersion

testing {
    suites {
        getByName<JvmTestSuite>("test") {
            useJUnitJupiter(junitVersion)
        }
    }
}
