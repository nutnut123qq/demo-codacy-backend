# PowerShell script để test Codacy API connection
# Usage: .\test-codacy-api.ps1 YOUR_TOKEN

param(
    [string]$Token = $env:CODACY_API_TOKEN
)

if ([string]::IsNullOrEmpty($Token)) {
    Write-Host "❌ Error: Codacy API token is required" -ForegroundColor Red
    Write-Host "Usage: .\test-codacy-api.ps1 YOUR_TOKEN"
    Write-Host "Or set CODACY_API_TOKEN environment variable"
    exit 1
}

Write-Host "🔍 Testing Codacy API connection..." -ForegroundColor Cyan
Write-Host ""

# Test 1: List Repositories
Write-Host "📦 Test 1: List Repositories" -ForegroundColor Yellow

$headers = @{
    "Authorization" = "Bearer $Token"
    "Content-Type" = "application/json"
}

try {
    $response = Invoke-RestMethod -Uri "https://api.codacy.com/v2/repositories" `
        -Method Get `
        -Headers $headers `
        -ErrorAction Stop
    
    Write-Host "✅ Success! HTTP 200" -ForegroundColor Green
    $response | ConvertTo-Json -Depth 10
    
    Write-Host ""
    Write-Host "✅ Token is valid and working!" -ForegroundColor Green
} catch {
    $statusCode = $_.Exception.Response.StatusCode.value__
    Write-Host "❌ Failed! HTTP $statusCode" -ForegroundColor Red
    
    if ($statusCode -eq 401) {
        Write-Host "❌ Token is invalid or expired" -ForegroundColor Red
    } elseif ($statusCode -eq 403) {
        Write-Host "⚠️  Token is valid but lacks permissions" -ForegroundColor Yellow
    } else {
        Write-Host $_.Exception.Message -ForegroundColor Red
    }
}

Write-Host ""
Write-Host "💡 Tip: If you see empty array [], make sure you have repositories in Codacy" -ForegroundColor Cyan

