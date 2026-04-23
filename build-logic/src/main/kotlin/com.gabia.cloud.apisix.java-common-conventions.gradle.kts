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
        val test by getting(JvmTestSuite::class) {
            useJUnitJupiter("6.0.0")
        }
    }
}
