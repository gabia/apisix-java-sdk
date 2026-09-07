plugins {
    `jvm-test-suite`
}

testing {
    suites {
        register<JvmTestSuite>("integrationTest") {
            useJUnitJupiter("6.0.0")
            dependencies {
                implementation(project())
            }
        }
    }
}

configurations {
    val implementation = getByName("implementation")

    val integrationTestImplementation = getByName("integrationTestImplementation")

    integrationTestImplementation.extendsFrom(implementation)
}

val integrationTest = tasks.named<Test>("integrationTest") {
    reports {
        html.required.set(true)
        junitXml.required.set(true)
    }
}
