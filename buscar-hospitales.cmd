@echo off
rem Páginas Amarillas de los Hospitales de Móstoles — lanzador Windows (.NET)
setlocal
set "DIR=%~dp0"
set "PAGINAS_HOSPITALES_CSV=%DIR%datos_contactos.csv"
if exist "%DIR%PaginasAmarillasHospitalesMostoles.exe" (
  "%DIR%PaginasAmarillasHospitalesMostoles.exe" %*
  exit /b %ERRORLEVEL%
)
if exist "%DIR%dist\PaginasAmarillasHospitalesMostoles.exe" (
  "%DIR%dist\PaginasAmarillasHospitalesMostoles.exe" %*
  exit /b %ERRORLEVEL%
)
if exist "%DIR%dotnet\PaginasAmarillasHospitalesMostoles\PaginasAmarillasHospitalesMostoles.csproj" (
  dotnet run --project "%DIR%dotnet\PaginasAmarillasHospitalesMostoles\PaginasAmarillasHospitalesMostoles.csproj" -- %*
  exit /b %ERRORLEVEL%
)
echo No se encontro el ejecutable ni el proyecto .NET. Revisa la Guia_espanol.md
exit /b 2
