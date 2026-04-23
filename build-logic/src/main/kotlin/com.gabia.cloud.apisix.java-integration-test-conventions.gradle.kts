plugins {
    `jvm-test-suite`
}

testing {
    suites {
        val integrationTest by registering(JvmTestSuite::class) {
            useJUnitJupiter("6.0.0")
            dependencies {
                implementation(project())
            }
        }
    }
}
