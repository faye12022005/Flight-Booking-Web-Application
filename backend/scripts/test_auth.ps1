$base='http://localhost:8080/FlightBooking/api'

# 1) Create test user
Write-Output "== Create user =="
$user = Invoke-RestMethod -Method Post -Uri "$base/users" -Body (ConvertTo-Json @{email='authtest@example.com'; password='secret123'; fullName='Auth Test'; phone='0900000000'}) -ContentType 'application/json'
Write-Output "Created user id=$($user.id) email=$($user.email)"

# 2) Login to get JWT
Write-Output "== Login =="
$login = Invoke-RestMethod -Method Post -Uri "$base/auth/login" -Body (ConvertTo-Json @{email='authtest@example.com'; password='secret123'}) -ContentType 'application/json' -ErrorAction Stop
Write-Output "Token: $($login.token)"

# 3) Access protected endpoint with token
Write-Output "== Access /users with token =="
$headers = @{ Authorization = "Bearer $($login.token)" }
$usersWith = Invoke-RestMethod -Uri "$base/users" -Headers $headers
Write-Output "Returned users count: $([int]($usersWith | Measure-Object).Count)"

# 4) Access protected endpoint without token (expect 401)
Write-Output "== Access /users without token =="
try { Invoke-RestMethod -Uri "$base/users" -ErrorAction Stop } catch { 
    $resp = $_.Exception.Response
    if ($resp -ne $null) { Write-Output "Status: $($resp.StatusCode.value__)" } else { Write-Output "Request failed: $($_.Exception.Message)" }
}

# 5) Cleanup: delete created user
Write-Output "== Cleanup: delete user =="
Invoke-RestMethod -Method Delete -Uri "$base/users/$($user.id)" -Headers $headers -ErrorAction SilentlyContinue
Write-Output "Done" 
