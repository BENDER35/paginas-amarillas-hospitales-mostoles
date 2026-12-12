# Windows — Páginas Amarillas de los Hospitales de Móstoles

Versión Windows de este repo.

- Proyecto .NET (Windows): `dotnet/PaginasAmarillasHospitalesMostoles/PaginasAmarillasHospitalesMostoles.csproj`
- Lanzador/es en raíz: `buscar-hospitales.cmd`, `buscar-hospitales.ps1`

Uso:

```powershell
 powershell -ExecutionPolicy Bypass -File windows\paginas-amarillas-hospitales-mostoles.ps1 --list
 windows\paginas-amarillas-hospitales-mostoles.cmd
```

El lanzador detecta .exe publicado, proyecto .NET, lanzador PowerShell/CMD de la raíz, Python, Java o shell vía WSL (ver PLATAFORMAS.md).
