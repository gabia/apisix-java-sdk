plugins {
    alias(libs.plugins.gcloud.common.conventions)

    alias(libs.plugins.gcloud.maven.repository.conventions)

    alias(libs.plugins.gcloud.java.library.conventions)

    alias(libs.plugins.gcloud.lombok.conventions)

    alias(libs.plugins.gcloud.pmd.conventions)

    alias(libs.plugins.gcloud.checkstyle.conventions)

    id("com.gabia.cloud.gradle.java-formatter-conventions")

    id("com.gabia.cloud.apisix.java-library-conventions")

    id("com.gabia.cloud.apisix.pmd-conventions")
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

tasks.register("integrationTest") {
    group = LifecycleBasePlugin.VERIFICATION_GROUP
    dependsOn("jackson2IntegrationTest", "jackson3IntegrationTest")
}

tasks.named<Pmd>("pmdMain") {
    ruleSets = emptyList()
    ruleSetFiles = files()
    ruleSetConfig = resources.text.fromArchiveEntry(
        configurations.named("pmdRule"),
        "presets/library.xml",
    )
}

tasks.named<Pmd>("pmdTest") {
    ruleSets = emptyList()
    ruleSetFiles = files()
    ruleSetConfig = resources.text.fromArchiveEntry(
        configurations.named("pmdRule"),
        "presets/library-test.xml",
    )
}

tasks.named<Pmd>("pmdJackson2IntegrationTest") {
    ruleSets = emptyList()
    ruleSetFiles = files()
    ruleSetConfig = resources.text.fromArchiveEntry(
        configurations.named("pmdRule"),
        "presets/library-test.xml",
    )
}

tasks.named<Pmd>("pmdJackson3IntegrationTest") {
    ruleSets = emptyList()
    ruleSetFiles = files()
    ruleSetConfig = resources.text.fromArchiveEntry(
        configurations.named("pmdRule"),
        "presets/library-test.xml",
    )
}
