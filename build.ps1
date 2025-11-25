# build.ps1
# Compiles Java sources targeting Java 17 into the `bin` directory.
# Usage: Open PowerShell in project root and run: ./build.ps1

$javac = if (Test-Path "$Env:JAVA_HOME\bin\javac.exe") { "$Env:JAVA_HOME\bin\javac.exe" } else { "javac" }
Write-Host "Using javac: $javac"
& $javac --release 17 -d bin src\TDA\*.java
if ($LASTEXITCODE -eq 0) { Write-Host "Build succeeded." } else { Write-Host "Build failed with exit code $LASTEXITCODE" }
