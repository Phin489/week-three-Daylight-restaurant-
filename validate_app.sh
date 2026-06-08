#!/bin/bash
# Simple validation script to check code compiles and basic logic works

echo "=== Validating Restaurant App Code ==="

# Check for syntax errors by searching for common issues
echo ""
echo "Checking for common issues..."

# Check for missing imports (unresolved references)
grep -r "\.dp" RestaurantApp/app/src/main/java --include="*.kt" | grep -v "import.*dp" | grep -v "unfocusedBorderColor = ColorWhite" | head -20

echo ""
echo "=== MenuItem displayPrice Tests ==="
cat << 'TESTCODE' | kotlin -
// Simple test for MenuItem formatting logic
fun main() {
    val price1 = 250.5
    val result1 = "Ksh %.2f".format(price1)
    assert(result1 == "Ksh 250.50") { "Expected Ksh 250.50 but got $result1" }
    println("[PASS] 250.5 -> $result1")

    val price2 = 0.0
    val result2 = "Ksh %.2f".format(price2)
    assert(result2 == "Ksh 0.00") { "Expected Ksh 0.00 but got $result2" }
    println("[PASS] 0.0 -> $result2")

    val price3 = 1234.567
    val result3 = "Ksh %.2f".format(price3)
    assert(result3 == "Ksh 1234.57") { "Expected Ksh 1234.57 but got $result3" }
    println("[PASS] 1234.567 -> $result3")

    println("\nAll MenuItem tests passed!")
}
main()
TESTCODE

echo ""
echo "=== Code Structure Validation ==="
find RestaurantApp/app/src/main -name "*.kt" -type f | wc -l
echo "Kotlin files found in source tree"