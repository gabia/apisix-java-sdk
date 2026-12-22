plugins {
    `java-library`
}

val libs = extensions.getByType(VersionCatalogsExtension::class.java).named("libs")

val integrationTestFixture = sourceSets.create("integrationTestFixture")

java {
    registerFeature(integrationTestFixture.name) {
        usingSourceSet(integrationTestFixture)
    }
}

// fixture는 저장소 내부(project 참조)에서만 쓰고 배포하지 않는다.
val javaComponent = components["java"] as AdhocComponentWithVariants

listOf("integrationTestFixtureApiElements", "integrationTestFixtureRuntimeElements").forEach {
    javaComponent.withVariantsFromConfiguration(configurations[it]) { skip() }
}

dependencies {
    "integrationTestFixtureImplementation"(project())

    "integrationTestFixtureCompileOnly"(libs.findLibrary("jspecify").get())

    "integrationTestFixtureCompileOnly"("org.junit.jupiter:junit-jupiter-api:${libs.findVersion("junit").get()}")
}
