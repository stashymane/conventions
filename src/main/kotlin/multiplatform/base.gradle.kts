package multiplatform

import getIntVersionOrThrow
import getVersionCatalog
import moduleName
import org.jetbrains.kotlin.gradle.ExperimentalKotlinGradlePluginApi
import org.jetbrains.kotlin.gradle.dsl.KotlinMultiplatformExtension
import org.jetbrains.kotlin.gradle.plugin.KotlinPublicationFormat

providers.gradleProperty("group").orNull?.let { group = it }
providers.gradleProperty("version").orNull?.let { version = it }

configure<BasePluginExtension> {
    archivesName.convention(provider(project::moduleName))
}

configure<KotlinMultiplatformExtension> {
    val jvmVersion = getVersionCatalog("libs").getIntVersionOrThrow("jvm")

    jvmToolchain(jvmVersion)

    compilerOptions {
        optIn.addAll("kotlin.time.ExperimentalTime", "kotlin.uuid.ExperimentalUuidApi")
        freeCompilerArgs.addAll(
            "-Xreturn-value-checker=check",
            "-Xcontext-sensitive-resolution",
            "-Xfull-value-classes",
        )
    }

    @OptIn(ExperimentalKotlinGradlePluginApi::class)
    publishing {
        publicationFormat.set(KotlinPublicationFormat.KOTLIN_ARCHIVE)
    }
}
