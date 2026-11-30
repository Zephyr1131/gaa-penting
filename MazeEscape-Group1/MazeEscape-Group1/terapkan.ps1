# Pakai dari DALAM folder repo hasil clone:
#   powershell -ExecutionPolicy Bypass -File ..\MazeEscape-Group1\terapkan.ps1 02
# Script hanya menyalin file + compile + test. Commit dan push tetap kamu lakukan sendiri.
param([Parameter(Mandatory = $true)][string]$Nomor)

$root = Split-Path -Parent $MyInvocation.MyCommand.Path
$step = Get-ChildItem -Path (Join-Path $root "langkah") -Directory | Where-Object { $_.Name -like "$Nomor-*" } | Select-Object -First 1
if (-not $step) { Write-Host "Langkah $Nomor tidak ditemukan." -ForegroundColor Red; exit 1 }
if (-not (Test-Path ".git")) { Write-Host "Jalankan dari dalam folder repo (yang ada folder .git)." -ForegroundColor Red; exit 1 }

Write-Host "Menerapkan $($step.Name)" -ForegroundColor Cyan
Copy-Item -Path (Join-Path $step.FullName "files\*") -Destination . -Recurse -Force

if (Test-Path "out") { Remove-Item -Recurse -Force "out" }
javac --release 17 -d out "@sources.txt"
if ($LASTEXITCODE -ne 0) { Write-Host "Compile gagal." -ForegroundColor Red; exit 1 }
java -cp out maze.Checks
java -cp out maze.Checks milestones

$msg = Join-Path $step.FullName "COMMIT_MESSAGE.txt"
Write-Host ""
Write-Host "Cek dulu: git status   lalu jalankan game: java -cp out maze.MazeApp" -ForegroundColor Yellow
Write-Host "Kalau sudah oke:" -ForegroundColor Yellow
Write-Host "  git add -A"
Write-Host "  git commit -F `"$msg`""
Write-Host "  git push"
