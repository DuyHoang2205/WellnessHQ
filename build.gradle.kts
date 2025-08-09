// Top-level build file where you can add configuration options common to all sub-projects/modules.
plugins {
    alias(hqlibs.plugins.androidApplication) apply false
    alias(hqlibs.plugins.kotlinAndroid)      apply false
    alias(hqlibs.plugins.kotlinSerialization) apply false
    alias(hqlibs.plugins.kapt)               apply false
    alias(hqlibs.plugins.hilt)               apply false
}
