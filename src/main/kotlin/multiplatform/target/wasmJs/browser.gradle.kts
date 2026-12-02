@file:OptIn(ExperimentalJsTestDsl::class)

package multiplatform.target.wasmJs

import org.jetbrains.kotlin.gradle.ExperimentalJsTestDsl
import org.jetbrains.kotlin.gradle.dsl.KotlinMultiplatformExtension

plugins {
    id("multiplatform.target.wasmJs.common")
}

configure<KotlinMultiplatformExtension> {
    wasmJs {
        browser {
            test {
                headless = true
                chromium()
            }
        }
    }
}
