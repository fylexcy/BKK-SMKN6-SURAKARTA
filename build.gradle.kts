// Top-level build file where you can add configuration options common to all sub-projects/modules.
import java.util.Properties

plugins {
    alias(libs.plugins.android.application) apply false
}

val props = Properties().apply{
    val f = rootProject.file("local.properties")
    if (f.exists()) f.inputStream().use { load(it)}
}