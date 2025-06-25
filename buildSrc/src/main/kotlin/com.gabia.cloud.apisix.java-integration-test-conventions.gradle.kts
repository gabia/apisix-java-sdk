plugins {
    id("com.gabia.cloud.apisix.java-common-conventions")
}

testing {
    suites {
        val integrationTest by registering(JvmTestSuite::class) {
            useJUnitJupiter("5.13.1")
            dependencies {
                implementation(project())
            }
        }
    }
}
