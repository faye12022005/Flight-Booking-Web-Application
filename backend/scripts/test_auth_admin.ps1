$base='http://localhost:8080/FlightBooking/api'
try {
    $r=Invoke-RestMethod -Method Post -Uri "$base/auth/login" -Body (ConvertTo-Json @{email='admin@example.com'; password='password'}) -ContentType 'application/json' -ErrorAction Stop
    Write-Output 'Token:'
    $r | ConvertTo-Json -Depth 2
} catch {
    Write-Output 'Login failed:'
    Write-Output $_.Exception.Message
}
