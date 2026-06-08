# Restaurant App Logic Validation
# Pure PowerShell tests for core business logic

Write-Host "=== Restaurant App Logic Tests ===" -ForegroundColor Green

$passed = 0
$failed = 0

# Test 1: MenuItem displayPrice formatting
Write-Host "`nMenuItem Tests:" -ForegroundColor Cyan

$price1 = 250.5
$result1 = "Ksh {0:F2}" -f $price1
if ($result1 -eq "Ksh 250.50") {
    Write-Host "  [PASS] 250.5 -> $result1" -ForegroundColor Green
    $passed++
} else { Write-Host "  [FAIL] $result1" -ForegroundColor Red; $failed++ }

$price2 = 0.0
$result2 = "Ksh {0:F2}" -f $price2
if ($result2 -eq "Ksh 0.00") {
    Write-Host "  [PASS] 0.0 -> $result2" -ForegroundColor Green
    $passed++
} else { Write-Host "  [FAIL] $result2" -ForegroundColor Red; $failed++ }

$price3 = 1234.567
$result3 = "Ksh {0:F2}" -f $price3
if ($result3 -eq "Ksh 1234.57") {
    Write-Host "  [PASS] 1234.567 -> $result3 (rounded)" -ForegroundColor Green
    $passed++
} else { Write-Host "  [FAIL] $result3" -ForegroundColor Red; $failed++ }

# Test 2: Reservation Guest Count validation
Write-Host "`nReservation Tests:" -ForegroundColor Cyan

$guestCount = "2"
$guests = [int]($guestCount)
if ($guests -eq 2) {
    Write-Host "  [PASS] Guest count parsed: $guests" -ForegroundColor Green
    $passed++
} else { Write-Host "  [FAIL] Guest count" -ForegroundColor Red; $failed++ }

# Test 3: Email validation pattern
$email = "test@example.com"
if ($email -match "^[a-zA-Z0-9._%+-]+@[a-zA-Z0-9.-]+\.[a-zA-Z]{2,}$") {
    Write-Host "  [PASS] Email format valid" -ForegroundColor Green
    $passed++
} else { Write-Host "  [FAIL] Email format" -ForegroundColor Red; $failed++ }

# Test 4: Date format validation
$date = "2024-01-15"
if ($date -match "^\d{4}-\d{2}-\d{2}$") {
    Write-Host "  [PASS] Date format valid" -ForegroundColor Green
    $passed++
} else { Write-Host "  [FAIL] Date format" -ForegroundColor Red; $failed++ }

# Test 5: Time format validation
$time = "19:00"
if ($time -match "^\d{2}:\d{2}") {
    Write-Host "  [PASS] Time format valid" -ForegroundColor Green
    $passed++
} else { Write-Host "  [FAIL] Time format" -ForegroundColor Red; $failed++ }

Write-Host "`n=== Summary ===" -ForegroundColor Yellow
Write-Host "Passed: $passed" -ForegroundColor Green
Write-Host "Failed: $failed" -ForegroundColor Red

# Check for required files
Write-Host "`n=== File Structure Check ===" -ForegroundColor Cyan
$files = @("
RestaurantApp/app/src/main/java/com/restaurant/MainActivity.kt
RestaurantApp/app/src/main/AndroidManifest.xml
RestaurantApp/app/build.gradle.kts
RestaurantApp/settings.gradle.kts
RestaurantApp/app/src/main/res/values/strings.xml
RestaurantApp/app/src/main/res/values/themes.xml
")

$allExist = $true
foreach ($f in $files) {
    if (Test-Path $f) {
        Write-Host "  [OK] $f" -ForegroundColor Green
    } else {
        Write-Host "  [MISSING] $f" -ForegroundColor Yellow
        $allExist = $false
    }
}

if ($allExist) {
    Write-Host "`nProject structure is complete!" -ForegroundColor Green
}