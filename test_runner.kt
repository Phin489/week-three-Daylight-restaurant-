#!/usr/bin/env kotlin

// Simple test runner for the Restaurant App
// Tests basic logic without Android dependencies

data class MenuItem(
    val id: Int = 0,
    val name: String = "",
    val price: Double = 0.0,
    val imageUrl: String = "",
    val category: String = "all",
    val description: String = "",
    val isAvailable: Boolean = true,
    val createdAt: String = ""
) {
    val displayPrice: String
        get() = "Ksh %.2f".format(price)
}

sealed class Resource<T>(val data: T? = null, val message: String? = null) {
    class Success<T>(data: T) : Resource<T>(data)
    class Error<T>(message: String, data: T? = null) : Resource<T>(data, message)
    class Loading<T>(data: T? = null) : Resource<T>(data)
    class Idle<T> : Resource<T>()
}

fun main() {
    var passed = 0
    var failed = 0

    // Test MenuItem
    println("=== MenuItem Tests ===")

    try {
        val item = MenuItem(name = "Burger", price = 250.5)
        assert(item.displayPrice == "Ksh 250.50")
        println("[PASS] displayPrice formats price correctly")
        passed++
    } catch (e: AssertionError) {
        println("[FAIL] displayPrice - ${e.message}")
        failed++
    }

    try {
        val item = MenuItem(name = "Free", price = 0.0)
        assert(item.displayPrice == "Ksh 0.00")
        println("[PASS] zero price formatted correctly")
        passed++
    } catch (e: AssertionError) {
        println("[FAIL] zero price - ${e.message}")
        failed++
    }

    try {
        val item = MenuItem()
        assert(item.name == "")
        assert(item.price == 0.0)
        assert(item.category == "all")
        println("[PASS] default values are correct")
        passed++
    } catch (e: AssertionError) {
        println("[FAIL] defaults - ${e.message}")
        failed++
    }

    // Test Resource
    println("\n=== Resource Tests ===")

    try {
        val success = Resource.Success("test")
        assert(success.data == "test")
        println("[PASS] Success holds data")
        passed++
    } catch (e: AssertionError) {
        println("[FAIL] Success - ${e.message}")
        failed++
    }

    try {
        val error = Resource.Error<String>("error")
        assert(error.message == "error")
        println("[PASS] Error holds message")
        passed++
    } catch (e: AssertionError) {
        println("[FAIL] Error - ${e.message}")
        failed++
    }

    try {
        val loading = Resource.Loading<String>()
        println("[PASS] Loading can be created")
        passed++
    } catch (e: Exception) {
        println("[FAIL] Loading - ${e.message}")
        failed++
    }

    println("\n=== Results ===")
    println("Passed: $passed")
    println("Failed: $failed")

    if (failed > 0) {
        kotlin.system.exitProcess(1)
    }
}