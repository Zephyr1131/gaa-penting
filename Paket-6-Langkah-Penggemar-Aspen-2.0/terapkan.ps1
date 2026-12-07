# Pakai dari DALAM folder repo:
#   powershell -ExecutionPolicy Bypass -File ..\Paket-6-Langkah-Penggemar-Aspen\terapkan.ps1 02
param([Parameter(Mandatory = $true)][string]$Langkah)

$ErrorActionPreference = "Stop"
$paket = Split-Path -Parent $MyInvocation.MyCommand.Path
$folder = Get-ChildItem -Directory (Join-Path $paket "langkah") | Where-Object { $_.Name -like "$Langkah-*" } | Select-Object -First 1
if (-not $folder) { Write-Error "Langkah $Langkah tidak ditemukan." }
if (-not (Test-Path "sources.txt")) { Write-Error "Jalankan dari dalam folder repo (yang berisi sources.txt)." }

Write-Host "== Menerapkan $($folder.Name)"
Copy-Item -Path (Join-Path $folder.FullName "files\*") -Destination . -Recurse -Force

$hapus = Join-Path $folder.FullName "HAPUS_DARI_GIT.txt"
if (Test-Path $hapus) {
    foreach ($p in Get-Content $hapus) {
        if ($p.Trim() -ne "") { git rm -r -q --cached --ignore-unmatch $p.Trim() }
    }
}

Write-Host "== Compile"
if (Test-Path out) { Remove-Item -Recurse -Force out }
javac --release 17 -d out "@sources.txt"
if ($LASTEXITCODE -ne 0) { Write-Error "Compile gagal." }

Write-Host "== Checks"
java -cp out maze.Checks milestones
Write-Host ""
Write-Host "Selesai. Lanjutkan: git status, git add -A, git commit -F `"$($folder.FullName)\COMMIT_MESSAGE.txt`", git push"
