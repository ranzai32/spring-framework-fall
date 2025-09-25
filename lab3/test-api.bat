@echo off
echo Testing Lab3 Spring Boot Application...
echo.

echo 1. Testing health endpoint...
powershell -Command "try { $response = Invoke-WebRequest -Uri 'http://localhost:8080/api/health' -Method GET; Write-Host 'Health Status:'; Write-Host $response.Content } catch { Write-Host 'Error:' $_.Exception.Message }"
echo.

echo 2. Testing info endpoint...
powershell -Command "try { $response = Invoke-WebRequest -Uri 'http://localhost:8080/api/info' -Method GET; Write-Host 'App Info:'; Write-Host $response.Content } catch { Write-Host 'Error:' $_.Exception.Message }"
echo.

echo 3. Creating user to test events...
powershell -Command "try { $headers = @{'Content-Type'='application/json'}; $body = @{name='Иван Петров'; email='ivan@example.com'} | ConvertTo-Json; $response = Invoke-WebRequest -Uri 'http://localhost:8080/api/users' -Method POST -Body $body -Headers $headers; Write-Host 'User Created:'; Write-Host $response.Content } catch { Write-Host 'Error:' $_.Exception.Message }"
echo.

echo 4. Getting all users...
powershell -Command "try { $response = Invoke-WebRequest -Uri 'http://localhost:8080/api/users' -Method GET; Write-Host 'All Users:'; Write-Host $response.Content } catch { Write-Host 'Error:' $_.Exception.Message }"
echo.

echo 5. Testing notification system...
powershell -Command "try { $response = Invoke-WebRequest -Uri 'http://localhost:8080/api/notifications/send?title=тест&message=тестовое сообщение&type=info' -Method POST; Write-Host 'Notification Response:'; Write-Host $response.Content } catch { Write-Host 'Error:' $_.Exception.Message }"
echo.

echo 6. Getting recent audit logs...
powershell -Command "try { $response = Invoke-WebRequest -Uri 'http://localhost:8080/api/audit/recent' -Method GET; Write-Host 'Recent Audit Logs:'; Write-Host $response.Content } catch { Write-Host 'Error:' $_.Exception.Message }"

echo.
echo Testing completed!
