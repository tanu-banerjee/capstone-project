# Demo Script for RestAPI Automation Project Presentation

# Clear the console
Clear-Host

Write-Host "===================================================" -ForegroundColor Cyan
Write-Host "      RestAPI Automation Project Demo Script      " -ForegroundColor Cyan
Write-Host "===================================================" -ForegroundColor Cyan
Write-Host ""

# Step 1: Show project structure
Write-Host "Step 1: Showing Project Structure..." -ForegroundColor Yellow
Write-Host "---------------------------------------------------"
Get-ChildItem -Path ".\src\test\java\com\wipro\restapi" -Recurse -Directory | Select-Object FullName
Write-Host ""
Pause

# Step 2: Show key test files
Write-Host "Step 2: Showing Key Test Files..." -ForegroundColor Yellow
Write-Host "---------------------------------------------------"
Get-ChildItem -Path ".\src\test\java\com\wipro\restapi\tests" -Filter "*.java" | Select-Object Name
Write-Host ""
Pause

# Step 3: Show base test setup
Write-Host "Step 3: Showing Base Test Setup..." -ForegroundColor Yellow
Write-Host "---------------------------------------------------"
Get-Content -Path ".\src\test\java\com\wipro\restapi\base\RestApiBaseTest.java"
Write-Host ""
Pause

# Step 4: Show a sample test class
Write-Host "Step 4: Showing Sample Test Class (UserApiTest.java)..." -ForegroundColor Yellow
Write-Host "---------------------------------------------------"
Get-Content -Path ".\src\test\java\com\wipro\restapi\tests\UserApiTest.java" -TotalCount 50
Write-Host "... (file continues)"
Write-Host ""
Pause

# Step 5: Show TestNG configuration
Write-Host "Step 5: Showing TestNG Configuration..." -ForegroundColor Yellow
Write-Host "---------------------------------------------------"
Get-Content -Path ".\testng.xml"
Write-Host ""
Pause

# Step 6: Run the tests
Write-Host "Step 6: Running Tests..." -ForegroundColor Yellow
Write-Host "---------------------------------------------------"
Write-Host "Executing: mvn clean test"
Write-Host "This will take a minute or two to complete..."
Write-Host ""

# Uncomment the line below to actually run the tests during the demo
# mvn clean test

Write-Host "For demo purposes, we'll assume the tests have been run successfully."
Write-Host ""
Pause

# Step 7: Show test results
Write-Host "Step 7: Showing Test Results..." -ForegroundColor Yellow
Write-Host "---------------------------------------------------"
Write-Host "Opening test report in default browser..."

# Uncomment the line below to open the report in the default browser
# Invoke-Item ".\target\surefire-reports\index.html"

Write-Host "For demo purposes, let's look at the test summary:"
Get-Content -Path ".\target\surefire-reports\TestSuite.txt"
Write-Host ""
Pause

# Step 8: Show different payload creation strategies
Write-Host "Step 8: Showing Different Payload Creation Strategies..." -ForegroundColor Yellow
Write-Host "---------------------------------------------------"
Write-Host "1. Map-based payload:"
Get-Content -Path ".\src\test\java\com\wipro\restapi\tests\CreateUserWithMapOrJsonObjectTest.java" -TotalCount 30
Write-Host "... (file continues)"
Write-Host ""
Pause

# Step 9: Show response validation
Write-Host "Step 9: Showing Response Validation..." -ForegroundColor Yellow
Write-Host "---------------------------------------------------"
Get-Content -Path ".\src\test\java\com\wipro\restapi\util\ResponseValidator.java"
Write-Host ""
Pause

# Conclusion
Write-Host "===================================================" -ForegroundColor Cyan
Write-Host "                 Demo Completed                    " -ForegroundColor Cyan
Write-Host "===================================================" -ForegroundColor Cyan
Write-Host ""
Write-Host "Key points to highlight:" -ForegroundColor Green
Write-Host "1. Multiple payload creation strategies" -ForegroundColor Green
Write-Host "2. Robust response validation" -ForegroundColor Green
Write-Host "3. Authentication handling with x-api-key header" -ForegroundColor Green
Write-Host "4. Comprehensive test reporting" -ForegroundColor Green
Write-Host "5. Positive and negative test cases" -ForegroundColor Green
Write-Host ""
Write-Host "Ready for Q&A!" -ForegroundColor Cyan