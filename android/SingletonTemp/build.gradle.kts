// Top-level build file where you can add configuration options common to all sub-projects/modules.
plugins {
    id("com.android.application") version "8.1.4" apply false
    id ("com.google.dagger.hilt.android") version "2.44" apply false
}

buildscript {

    repositories {
        mavenCentral()
        google()
    }
    dependencies {
        classpath ("org.jetbrains.kotlin:kotlin-gradle-plugin:1.9.0")
        classpath ("com.android.tools.build:gradle:7.0.4") // Use the recommended version
        classpath("io.objectbox:objectbox-gradle-plugin:3.7.1")
        //classpath ("com.google.dagger:hilt-android-gradle-plugin:2.44")
    }
}