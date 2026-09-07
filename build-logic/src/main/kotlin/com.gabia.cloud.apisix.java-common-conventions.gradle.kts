import org.gradle.api.plugins.jvm.JvmTestSuite

plugins {
    java
}


java {
    toolchain {
        languageVersion.set(JavaLanguageVersion.of(21))
    }
}

testing {
    suites {
        getByName<JvmTestSuite>("test") {
            useJUnitJupiter("6.0.0")
        }
    }
}
