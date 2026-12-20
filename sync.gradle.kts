plugins {
    // Loaded once here, so the plugins are not loaded again in every subproject.
    alias(libs.plugins.androidMultiplatformLibrary) apply false
    alias(libs.plugins.kotlinJvm) apply false
    alias(libs.plugins.kotlinMultiplatform) apply false
    alias(libs.plugins.kotlinSerialization) apply false
    alias(libs.plugins.spotless)
}

// The same formatter rules as the app, so code moves between the two without changes.
val ktlintRules = mapOf(
    "ktlint_code_style" to "intellij_idea",
    "max_line_length" to "120",
    "ktlint_standard_chain-method-continuation" to "enabled",
    "ij_kotlin_allow_trailing_comma" to "true",
    "ij_kotlin_allow_trailing_comma_on_call_site" to "true",
    "ktlint_standard_no-wildcard-imports" to "disabled",
    "ktlint_standard_function-naming" to "disabled",
    "ktlint_standard_filename" to "disabled",
    "ktlint_standard_property-naming" to "disabled",
    "ktlint_standard_backing-property-naming" to "disabled",
    "ktlint_standard_discouraged-comment-location" to "disabled",
)

spotless {
    kotlin {
        target("**/src/**/*.kt")
        targetExclude("**/build/**")
        ktlint(libs.versions.ktlint.get()).editorConfigOverride(ktlintRules)
        suppressLintsFor { shortCode = "standard:max-line-length" }
    }
    kotlinGradle {
        target("*.gradle.kts", "*/*.gradle.kts")
        targetExclude("**/build/**")
        ktlint(libs.versions.ktlint.get()).editorConfigOverride(ktlintRules)
        suppressLintsFor { shortCode = "standard:max-line-length" }
    }
}
