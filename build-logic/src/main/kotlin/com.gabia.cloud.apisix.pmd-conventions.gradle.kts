import org.gradle.api.artifacts.VersionCatalogsExtension

val libs = extensions.getByType(VersionCatalogsExtension::class.java).named("libs")

dependencies {
    "pmdRule"(libs.findLibrary("gcloud-pmd-rulesets").get())
}

tasks.withType(Pmd::class).configureEach {

    // 위반 사항을 보고하되, 빌드는 실패하지 않음 (적응 기간)
    ignoreFailures = true

    reports {
        codeClimate.required.set(true)
    }
}
