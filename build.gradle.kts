// Top-level build file where you can add configuration options common to all sub-projects/modules.
plugins {
    alias(libs.plugins.android.application) apply false
    // Se declara aquí (apply false) para que comparta el classpath del Kotlin integrado de AGP 9
    alias(libs.plugins.kotlin.serialization) apply false
}
