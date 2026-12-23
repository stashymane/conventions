@file:OptIn(ExperimentalKotlinGradlePluginApi::class)

package multiplatform.plugin

import org.jetbrains.kotlin.gradle.ExperimentalKotlinGradlePluginApi
import org.jetbrains.kotlin.gradle.dsl.KotlinMultiplatformExtension

configure<KotlinMultiplatformExtension> {
    sourceSets.commonMain {
        generatedKotlin.srcDir(
            project.files(project.layout.buildDirectory.dir("generated/ksp/metadata/commonMain/kotlin"))
                .builtBy(project.tasks.matching { it.name == "kspCommonMainKotlinMetadata" })
        )
    }
}
