# List of Render microservice URLs to keep alive
$urls = @(
    "https://service-registry-j2ll.onrender.com"
    "https://api-gateway-b5kt.onrender.com"
    "https://auth-service-1xnu.onrender.com"
    "https://user-service-405o.onrender.com"
    "https://notes-service-neav.onrender.com"
    "https://label-service-prbw.onrender.com"
    "https://search-service-eqp1.onrender.com"
    "https://notification-service-fk5b.onrender.com"
)

Write-Host "=============================================" -ForegroundColor Green
Write-Host "   Render Microservices Keep-Alive Script   " -ForegroundColor Green
Write-Host "=============================================" -ForegroundColor Green
Write-Host "Pinging services every 5 minutes to prevent sleep..."

while ($true) {
    $time = Get-Date -Format "HH:mm:ss"
    Write-Host "[$time] Pinging all microservices..." -ForegroundColor Cyan
    
    foreach ($url in $urls) {
        try {
            # Silent request just to trigger a wake-up / activity check
            $response = Invoke-WebRequest -Uri $url -Method Get -TimeoutSec 10 -UseBasicParsing -ErrorAction SilentlyContinue
            Write-Host "  [OK] $url" -ForegroundColor Gray
        } catch {
            Write-Host "  [PENDING/BOOTING] $url" -ForegroundColor Yellow
        }
    }
    
    Write-Host "[$time] All services pinged. Waiting 5 minutes..." -ForegroundColor DarkGray
    Start-Sleep -Seconds 300
}
