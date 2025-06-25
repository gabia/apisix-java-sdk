import org.gradle.api.plugins.jvm.JvmTestSuite

plugins {
    id("com.gabia.cloud.gradle.java-common-conventions")

    id("com.gabia.cloud.gradle.java-formatter-conventions")

    `jvm-test-suite`
}

testing {
    suites {
        val test by getting(JvmTestSuite::class) {
            useJUnitJupiter("5.13.1")
        }
    }
}
