package ru.mts2200

fun main() {
    val environment = if (BuildConfig.IS_PRODUCTION_BUILD) "production" else "development"
    println("Hello $environment world!")
}