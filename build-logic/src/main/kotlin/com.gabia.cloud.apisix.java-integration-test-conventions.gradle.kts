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

configurations {
    val implementation by getting

    val integrationTestImplementation by getting

    integrationTestImplementation.extendsFrom(implementation)
}

val integrationTest by tasks.getting(Test::class) {
    reports {
        html.required.set(true)
        junitXml.required.set(true)
    }
}
