@file:OptIn(ExperimentalJsTestDsl::class)

package multiplatform.target.js

import org.jetbrains.kotlin.gradle.ExperimentalJsTestDsl
import org.jetbrains.kotlin.gradle.dsl.KotlinMultiplatformExtension

plugins {
    id("multiplatform.target.js.common")
}

configure<KotlinMultiplatformExtension> {
    js {
        browser {
            test {
                headless = true
                chromium()
            }
        }
    }
}
