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

---

## Aviso legal

- **Carácter no oficial:** Este proyecto es una iniciativa ciudadana e informativa, sin vinculación con la administración, organismo o empresa cuyos datos se recopilan. No es un canal oficial de atención ni de tramitación.
- **Veracidad y actualización:** Los datos proceden de fuentes públicas y oficiales cuando así se indica, pero pueden contener errores o quedar desactualizados sin previo aviso. Verifica siempre la información en la fuente oficial antes de cualquier uso oficial o relevante.
- **Datos personales:** Solo se incluyen datos de contacto públicos (cargos, teléfonos de centralita/servicios y webs institucionales). Si eres una persona afectada y quieres solicitar la corrección, actualización o eliminación de tus datos, abre un *issue* en este repositorio o contacta con la persona titular del proyecto. El tratamiento se realiza conforme al Reglamento (UE) 2016/679 (RGPD) y la Ley Orgánica 3/2018 (LOPDGDD).
- **Propiedad intelectual y reutilización:** El código se distribuye bajo la licencia indicada en `LICENSE`, si existe. Los datos y contenidos de terceros pertenecen a sus respectivos titulares y deben reutilizarse respetando las condiciones publicadas por cada fuente (por ejemplo, términos de *open data* o licencia ODbL cuando proceda).
- **Responsabilidad:** La persona autora no responde del uso que se haga de la información ni de los daños derivados de decisiones tomadas basándose en ella, ni de los contenidos de los sitios enlazados. El uso de este proyecto implica aceptar este aviso.
- **Emergencias y envío de currículums:** No utilices los teléfonos, correos electrónicos ni direcciones de este directorio para casos de emergencia ni para enviar tu currículum al departamento de recursos humanos de ningún organismo o empresa. En caso de emergencia llama al 112 o contacta directamente con el servicio oficial correspondiente, y para enviar tu currículum utiliza únicamente los canales oficiales de empleo de cada organismo o empresa. Este proyecto es solo un directorio informativo y no es un canal oficial de atención, tramitación ni selección de personal.

<!-- email-linkedin-v1.1.0 -->
## Búsqueda por correo y LinkedIn (v1.1.0, 2026-12-13)

Todas las bases de datos de esta serie aceptan búsqueda por correo electrónico y por cuenta de LinkedIn. Herramienta común sin dependencias:

```bash
python3 buscar_contactos.py --email texto
python3 buscar_contactos.py --linkedin empresa
python3 buscar_contactos.py --con-email
python3 buscar_contactos.py --con-linkedin
```

La columna `email_verificacion` indica el estado de cada correo (`ok_mx`, `sintaxis_ok_sin_mx`, `sintaxis_invalida`, `sin_correo_publicado`) y la columna `linkedin` contiene la página corporativa verificada cuando existe. Detalle por repositorio: `VERIFICACION_EMAIL_LINKEDIN_2026-12-13.md`.

---

## Versión para Linux de bajos recursos / equipos antiguos (release aparte)

Se publica una release separada **`v2026.12.20-lowres`** pensada para equipos con pocos recursos o hardware antiguo.

### Qué incluye (cuando aplica)
- `*-lowres-linux-x86_64.zip` / `.tar.gz`: paquete portable para Linux (incluye scripts `.py`/`.sh`, `.jar` Java si existe, y datos). Funciona en PCs antiguos con Linux 32/64-bit y pocos recursos.
- `*_lowres_amd64.deb`: paquete Debian/Ubuntu (amd64) que instala el contenido en `/opt/<app>/` y un lanzador en `/usr/local/bin/`.
- Para repos con Java: se incluye JAR ejecutable (`java -jar ...`) compatible con JRE 8+ (apto para equipos antiguos).
- Para repos con Python: script ejecutable con Python 3 (sin dependencias pesadas).
- Para repos con .NET: se incluye código fuente y se recomienda la build framework-dependent para bajo consumo; binarios self-contained solo en arquitecturas soportadas.

### Recomendaciones para equipos antiguos / bajos recursos
- Linux: usar el `.deb` o el `.tar.gz` portable. Preferir el JAR/script (mínimo consumo de RAM).
- Windows antiguo: usar el `.jar` con JRE 8+ o el `.exe` si se incluye.
- Evitar ejecutar varias búsquedas en paralelo; usar `--help` para opciones de límite.
- No requiere GPU ni servicios en segundo plano.
