@echo off
rem Lanzador Windows para Páginas Amarillas de los Hospitales de Móstoles (delega en el .ps1 de esta carpeta)
setlocal
powershell -ExecutionPolicy Bypass -File "%~dp0paginas-amarillas-hospitales-mostoles.ps1" %*
exit /b %ERRORLEVEL%
