# Páginas Amarillas de los Hospitales de Móstoles

Buscador de consola para localizar **datos de contacto y personas de referencia** de
los hospitales y centros sanitarios de Móstoles (Comunidad de Madrid): los tres
hospitales del municipio (**Hospital Universitario de Móstoles** de la red SERMAS,
**Hospital Universitario Rey Juan Carlos** concesionado y **Hospital Universitario HM
Puerta del Sur** privado), el **Centro de Especialidades Periférico Coronel de Palma**,
el **Centro de Salud Mental de Móstoles**, los **diez centros de salud** de atención
primaria (Alcalde Bartolomé González, Barcelona, Doctor Luengo Rodríguez, Dos de Mayo,
El Soto, Enfermera Carmen Vázquez, Felipe II, La Princesa, Parque Coimbra y Presentación
Sabio), el **Centro de Tratamiento de Adicciones (CTA)**, el **Centro de Rehabilitación
Psicosocial (CRPS)**, el **Centro Base Nº 4** de valoración de la discapacidad y los
teléfonos generales **112** y **012** de emergencia/cita sanitaria. En total, **22 fichas**.
> ⚠️ **Verifica siempre los datos en la fuente oficial** ([Comunidad de Madrid — Salud](https://www.comunidad.madrid/servicios/salud) /
> ficha de cada centro en comunidad.madrid/centros) antes de un uso oficial.
> Los registros incluyen la columna `fuente` (consultada el 2026-12-11).
> No contiene datos personales privados: solo cargos de gerencia/atención al paciente,
> teléfonos de centralita/servicio y webs institucionales. Si falta algún centro pequeño
> o una apertura reciente, añádelo editando `datos_contactos.csv` (ver la guía §6).

🌐 Idiomas: [Español](README.md) · [English](README_english.md) · [Euskera](README_euskera.md) · [Bable/asturianu](README_bable.md)
📖 Guía didáctica: [Español](Guia_espanol.md) · [English](Guia_english.md) · [Euskera](Guia_euskera.md) · [Bable](Guia_bable.md)

## Dos versiones, mismos datos

| Plataforma | Tecnología | Carpeta | Ejecutable en la release |
|---|---|---|---|
| **Linux** | Java 17+ (probado con OpenJDK 25) | `java/` | `PaginasAmarillasHospitalesMostoles.jar` |
| **Windows** | C# / .NET 10 | `dotnet/PaginasAmarillasHospitalesMostoles/` | `PaginasAmarillasHospitalesMostoles.exe` (win-x64) |

Ambas leen el **mismo** fichero `datos_contactos.csv` (punto y coma, UTF-8), así que
corriges un dato una sola vez y vale para los dos programas.

## Uso rápido

**Linux (Java)**
```bash
./paginas-amarillas-hospitales-mostoles.sh                  # menú interactivo
./paginas-amarillas-hospitales-mostoles.sh --listar
./paginas-amarillas-hospitales-mostoles.sh --buscar "Rey Juan Carlos"
```

**Windows (.NET)**
```bat
buscar-hospitales.cmd                               :: menú interactivo
buscar-hospitales.cmd --buscar "Rey Juan Carlos"
PaginasAmarillasHospitalesMostoles.exe --persona "Atención al Paciente"
```

**Sin acentos también funciona**: `mostoles`, `atencion`, `rodriguez`, `publico`
encuentran Móstoles, Atención, Rodríguez y Hospital público igual (búsqueda normalizada).

## Opciones (idénticas en Java y .NET)

```
(sin opciones)          Menú interactivo
--listar | -l           Listar todos los contactos
--buscar <texto> | -b   Buscar en todos los campos
--categoria <texto>     Filtrar por categoría/tipo (Hospital público, Centro de salud, Salud mental…)
--persona <texto>       Buscar por persona de referencia o cargo (Gerencia, Atención al Paciente…)
--telefono <texto>      Buscar por teléfono (ej.: 91664)
--detalle <id>          Mostrar un registro por su número
--exportar <fmt> <ruta> Exportar el resultado: txt | csv | json | vcf (tarjeta de contactos)
--csv <ruta>            Usar otro fichero de datos
--probar | --test       Prueba automática interna (PASS/FAIL)
--version | -v          Versión
--ayuda | -h            Ayuda
```

Códigos de salida: `0` ✅ encontrado · `1` 🔍 sin resultados · `2` ❌ error de uso.
Ideal para scripts: `programa --buscar "Rey Juan Carlos" || echo "no está"`.

## Compilar desde el código fuente

```bash
bash scripts/compilar.sh     # genera dist/PaginasAmarillasHospitalesMostoles.jar y el .exe win-x64
bash tests/probar.sh         # batería completa de pruebas (Java + .NET)
bash scripts/crear_release.sh 1.0.0   # ZIP de release en dist/
```

## Estructura

```
datos_contactos.csv                  Datos (fuente única, editable a mano)
java/PaginasAmarillasHospitalesMostoles.java     Versión Linux (un solo fichero, sin dependencias)
dotnet/PaginasAmarillasHospitalesMostoles/       Versión Windows (.NET 10, consola C#)
paginas-amarillas-hospitales-mostoles.sh         Lanzador Linux
buscar-hospitales.cmd / .ps1                     Lanzadores Windows
scripts/compilar.sh                  Compilación de ambas versiones
scripts/mirror_push.sh / mirror_sync.sh  Espejo GitHub ⇄ GitLab
tests/probar.sh                      Pruebas automáticas
.github/workflows/mirror-a-gitlab.yml, .gitlab-ci.yml   Espejo automático en CI
```

## Espejo GitHub ⇄ GitLab (bidireccional automático)

- 🌐 GitHub: https://github.com/BENDER35/paginas-amarillas-hospitales-mostoles
- 🦊 GitLab: https://gitlab.com/BENDER_5000/paginas-amarillas-hospitales-mostoles
- Cada push en un lado se refleja en el otro con `git push --mirror` (GitHub Actions
  y GitLab CI). Como un espejo de referencias **no crea commits nuevos**, no hay bucles.
- En local: `scripts/mirror_sync.sh` sincroniza en ambos sentidos (fusiona si divergen).
- Detalle, secretos necesarios y verificación: ver `Guia_espanol.md` §9 y `docs/MIRROR_VERIFICACION.md`.

## Añadir o corregir un contacto

Edita `datos_contactos.csv` con un editor de texto (columnas separadas por `;`):
`id;nombre;tipo;categoria;persona_referencia;cargo;telefono;email;direccion;web;horario;notas;fuente`
Guarda en UTF-8 y listo: las dos versiones lo verán al instante. Ver la guía §6.

## Licencia

MIT — ver `LICENSE`. Proyecto ciudadano de ayuda; no es un producto oficial de la
Comunidad de Madrid ni del SERMAS. Marcas y nombres institucionales pertenecen a sus titulares.

<!-- PLATAFORMAS:INICIO -->
## Plataformas: Windows · Android (APK) · Termux y espejo GitHub <-> GitLab

| Plataforma | Versión en este repo | Uso |
|---|---|---|
| Linux | Programa principal del repo (`paginas-amarillas-hospitales-mostoles.sh`) | Ejecuta el programa como indica el README principal |
| Windows | `windows/paginas-amarillas-hospitales-mostoles.cmd` / `windows/paginas-amarillas-hospitales-mostoles.ps1`, o el proyecto .NET: `dotnet/PaginasAmarillasHospitalesMostoles/PaginasAmarillasHospitalesMostoles.csproj` | `powershell -ExecutionPolicy Bypass -File windows\paginas-amarillas-hospitales-mostoles.ps1 --list` · `windows\paginas-amarillas-hospitales-mostoles.cmd` |
| Android (APK) | `android/paginas-amarillas-hospitales-mostoles.apk` (WebView + puente a Termux) | Instala el APK y pulsa «Ejecutar en Termux» (requiere Termux de F-Droid) |
| Termux | `termux/paginas-amarillas-hospitales-mostoles.sh` | `bash termux/paginas-amarillas-hospitales-mostoles.sh --install` · `bash termux/paginas-amarillas-hospitales-mostoles.sh --list` · `bash termux/paginas-amarillas-hospitales-mostoles.sh --run 1` |

- **Espejo bidireccional automático:** GitHub: https://github.com/BENDER35/paginas-amarillas-hospitales-mostoles · GitLab: https://gitlab.com/BENDER_5000/paginas-amarillas-hospitales-mostoles
- GitLab → GitHub: *push mirror* nativo de GitLab (Settings → Repository → Mirroring) + respaldo `mirror-pull-gitlab.yml`.
- GitHub → GitLab: workflow `mirror-to-gitlab.yml` + `scripts/mirror.sh --to gitlab` (sin `--force`; si diverge, avisa).
- Verificar sin escribir: `bash scripts/mirror.sh --to gitlab --verify` y `bash scripts/mirror.sh --to github --verify`.
- Detalle completo y comandos de compilación: [`PLATAFORMAS.md`](PLATAFORMAS.md).
<!-- PLATAFORMAS:FIN -->
