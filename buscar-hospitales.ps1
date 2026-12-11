# Páginas Amarillas de los Hospitales de Móstoles — lanzador Windows (.NET / PowerShell)
# Uso: .\buscar-hospitales.ps1 --buscar "Rey Juan Carlos"
$Dir = Split-Path -Parent $MyInvocation.MyCommand.Path
$env:PAGINAS_HOSPITALES_CSV = Join-Path $Dir "datos_contactos.csv"
$Exe = Join-Path $Dir "PaginasAmarillasHospitalesMostoles.exe"
if (-not (Test-Path $Exe)) { $Exe = Join-Path $Dir "dist\PaginasAmarillasHospitalesMostoles.exe" }
$Proj = Join-Path $Dir "dotnet\PaginasAmarillasHospitalesMostoles\PaginasAmarillasHospitalesMostoles.csproj"
if (Test-Path $Exe) { & $Exe @args; exit $LASTEXITCODE }
if (Test-Path $Proj) { dotnet run --project $Proj -- @args; exit $LASTEXITCODE }
Write-Error "No se encontro el ejecutable ni el proyecto .NET. Revisa Guia_espanol.md"
exit 2
