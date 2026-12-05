plugins {
    `java-library`
    alias(libs.plugins.kotlin.jvm)
    alias(libs.plugins.vanniktech.maven.publish)
    alias(libs.plugins.ben.manes.versions)
}

group = findProperty("GROUP") as String
version = findProperty("VERSION_NAME") as String

java {
    toolchain {
        languageVersion = JavaLanguageVersion.of(11)
    }
}

kotlin {
    jvmToolchain(11)
}

dependencies {
    api(libs.okhttp)
    api(libs.rxjava3)

    testImplementation(libs.junit)
    testImplementation(libs.mockwebserver)
}

mavenPublishing {
    publishToMavenCentral()
    if (System.getenv("RELEASE_SIGNING_ENABLED") == "true") {
        signAllPublications()
    }
}
