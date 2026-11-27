plugins {
    id("java-library")
    alias(libs.plugins.spotless)
    alias(libs.plugins.open.java.format)
}
java {
    sourceCompatibility = JavaVersion.VERSION_11
    targetCompatibility = JavaVersion.VERSION_11
}
