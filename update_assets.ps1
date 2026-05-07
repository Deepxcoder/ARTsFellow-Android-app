$sourceDir = "D:\Application\Antigravity data\bushu\All_Art_Photos"
$targetDir = "d:\Application\Antigravity data\ARTsFellow Android app\app\src\main\res-fixed\drawable"
$cleanDir = "d:\Application\Antigravity data\ARTsFellow Android app\app\src\main\res-clean\drawable"

if (-not (Test-Path $sourceDir)) {
    Write-Error "Source directory $sourceDir does not exist."
    exit
}

# Mapping of source images to existing placeholder names in the app
$mapping = @{
    "real_oil_painting.png" = "gallery_art_1.png"
    "real_charcoal.png" = "gallery_art_2.png"
    "real_abstract.png" = "gallery_art_3.png"
    "studio_glass_flower.png" = "floral_art.png"
    "real_watercolor.png" = "classical_art.png"
}

Get-ChildItem -Path $sourceDir | ForEach-Object {
    if ($_.PSIsContainer) { return }
    
    $sourceFileName = $_.Name
    $targetFileName = $_.Name.ToLower().Replace("-", "_")
    
    if ($mapping.ContainsKey($sourceFileName)) {
        $targetFileName = $mapping[$sourceFileName]
    }

    $baseName = [System.IO.Path]::GetFileNameWithoutExtension($targetFileName)
    
    # Remove conflicting XML shapes from both fixed and clean directories
    foreach ($dir in @($targetDir, $cleanDir)) {
        if (Test-Path $dir) {
            $xmlPath = Join-Path $dir ($baseName + ".xml")
            if (Test-Path $xmlPath) {
                Write-Host "Removing XML placeholder from $($dir): $($baseName).xml"
                Remove-Item $xmlPath -Force
            }
        }
    }

    $targetPath = Join-Path $targetDir $targetFileName
    Write-Host "Copying $($_.Name) -> $targetFileName"
    Copy-Item $_.FullName -Destination $targetPath -Force
}

Write-Host "Done! All shape placeholders replaced with real images."
