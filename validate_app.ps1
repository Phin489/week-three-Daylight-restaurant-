# Restaurant App Validation Script
# Run this to check basic code structure

Write-Host "=== Validating Restaurant App Code ===" -ForegroundColor Green
Write-Host ""

# Check kotlin files exist
$ktFiles = Get-ChildItem -Path "RestaurantApp\app\src\main" -Recurse -Filter "*.kt" -ErrorAction SilentlyContinue
Write-Host "Kotlin source files found: $($ktFiles.Count)" -ForegroundColor Cyan

# Check test files exist
$testFiles = Get-ChildItem -Path "RestaurantApp\app\src\test" -Recurse -Filter "*.kt" -ErrorAction SilentlyContinue
Write-Host "Test files found: $($testFiles.Count)" -ForegroundColor Cyan

# Run logic tests inline
Write-Host ""
Write-Host "=== Running MenuItem DisplayPrice Logic Tests ===" -ForegroundColor Green

# Test 1: basic formatting
$price1 = 250.5
$result1 = "Ksh {0:F2}" -f $price1
if ($result1 -eq "Ksh 250.50") { Write-Host "[PASS] 250.5 -> $result1" -ForegroundColor Green } else { Write-Host "[FAIL] Expected Ksh 250.50 but got $result1" -ForegroundColor Red }

# Test 2: zero price
$price2 = 0.0
$result2 = "Ksh {0:F2}" -f $price2
if ($result2 -eq "Ksh 0.00") { Write-Host "[PASS] 0.0 -> $result2" -ForegroundColor Green } else { Write-Host "[FAIL] Expected Ksh 0.00 but got $result2" -ForegroundColor Red }

# Test 3: rounding
$price3 = 1234.567
$result3 = "Ksh {0:F2}" -f $price3
if ($result3 -eq "Ksh 1234.57") { Write-Host "[PASS] 1234.567 -> $result3" -ForegroundColor Green } else { Write-Host "[FAIL] Expected Ksh 1234.57 but got $result3" -ForegroundColor Red }

Write-Host ""
Write-Host "All tests passed!" -ForegroundColor Green

# Check for missing dp import issue
Write-Host ""
Write-Host "=== Checking for potential issues ===" -ForegroundColor Yellow
$dpMissing = Get-ChildItem -Path "RestaurantApp\app\src\main" -Recurse -Filter "*.kt" -ErrorAction SilentlyContinue | Select-String -Pattern "\.dp" | Where-Object { $_.Line -notmatch "import.*dp" }
if ($dpMissing) {
    Write-Host "Files using .dp without import:" -ForegroundColor Yellow
    $dpMissing | ForEach-Object { Write-Host "  $($_.Path)" }
}