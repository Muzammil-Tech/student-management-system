$destination = "$env:USERPROFILE\Music\copy-paste"

if (!(Test-Path $destination)) {
    New-Item -ItemType Directory -Path $destination | Out-Null
}

Get-ChildItem $destination -File -ErrorAction SilentlyContinue | Remove-Item -Force

$extensions = @(
    "*.java"
)

Get-ChildItem .\src\main\java -Recurse -File |
Where-Object {
    $_.FullName -notmatch "\\target\\" -and
    $_.FullName -notmatch "\\.git\\" -and
    $_.FullName -notmatch "\\.idea\\" -and
    $_.FullName -notmatch "\\node_modules\\"
} |
ForEach-Object {

    $include = $false

    foreach ($ext in $extensions) {
        if ($_.Name -like $ext) {
            $include = $true
            break
        }
    }

    if ($include) {

        $relative = $_.FullName.Replace($PWD.Path, "").TrimStart("\")

        $newName = $relative -replace "[\\/:]", "_"

        Copy-Item $_.FullName `
            (Join-Path $destination $newName) `
            -Force
    }
}

Write-Host ""
Write-Host "Done."
Write-Host "Files copied to:"
Write-Host $destination

function dump { & "$PWD\snapshot-copy.ps1" }