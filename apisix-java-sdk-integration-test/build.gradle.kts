plugins {
    id("com.gabiacloud.apisix.formatter-conventions")

    id("com.gabiacloud.apisix.java-library-conventions")

    id("com.gabiacloud.apisix.lombok-conventions")
}

testing {
    suites {
        // 같은 테스트 소스를 직렬화 구현별로 컴파일·실행한다.
        val serializers = mapOf(
            "jackson2IntegrationTest" to ":apisix-java-sdk-jackson2",
            "jackson3IntegrationTest" to ":apisix-java-sdk-jackson3",
        )

        serializers.forEach { (suiteName, serializer) ->
            register<JvmTestSuite>(suiteName) {
                useJUnitJupiter(libs.versions.junit)

                sources {
                    java.setSrcDirs(listOf("src/integrationTest/java"))
                    resources.setSrcDirs(listOf("src/integrationTest/resources"))
                }

                dependencies {
                    compileOnly(libs.jspecify)
                    compileOnly(platform(libs.jackson.bom))
                    compileOnly("com.fasterxml.jackson.core:jackson-annotations")
                    implementation(project(":apisix-java-sdk"))
                    implementation(project(":apisix-java-sdk")) {
                        capabilities { requireFeature("integration-test-fixture") }
                    }
                    runtimeOnly(project(serializer)) {
                        capabilities { requireFeature("integration-test-fixture") }
                    }
                }
            }
        }
    }
}

// 두 테스트가 같은 APISIX 인스턴스에서 동일한 리소스 ID를 사용하므로 순차 실행한다.
tasks.named("jackson3IntegrationTest") {
    mustRunAfter("jackson2IntegrationTest")
}

tasks.register("integrationTest") {
    group = LifecycleBasePlugin.VERIFICATION_GROUP
    dependsOn("jackson2IntegrationTest", "jackson3IntegrationTest")
}
