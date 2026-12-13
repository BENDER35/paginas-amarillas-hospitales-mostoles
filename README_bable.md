# Páxines Amarilles de los Hospitales de Móstoles

Buscador de consola pa llocalizar **datos de contautu y persones de referencia** de los
hospitales y centros sanitarios de Móstoles (Comunidá de Madrid): los tres hospitales
del conceyu (**Hospital Universitario de Móstoles** de la rede SERMAS, **Hospital
Universitario Rey Juan Carlos** en concesión y **Hospital Universitario HM Puerta del
Sur** priváu), el **Centro de Especialidades Periférico Coronel de Palma**, el **Centro
de Salud Mental de Móstoles**, los **diez centros de salud** d'atención primaria
(Alcalde Bartolomé González, Barcelona, Doctor Luengo Rodríguez, Dos de Mayo, El Soto,
Enfermera Carmen Vázquez, Felipe II, La Princesa, Parque Coimbra y Presentación Sabio),
el **Centro de Tratamientu d'Adicciones (CTA)**, el **Centro de Rehabilitación
Psicosocial (CRPS)**, el **Centro Base Nº 4** de valoración de la discapacitá y los
teléfonos xenerales **112** y **012** d'emerxencia/cita sanitaria. En total, **22 fiches**.
> ⚠️ **Verifica siempres los datos na fonte oficial** ([Comunidá de Madrid — Salú](https://www.comunidad.madrid/servicios/salud) /
> ficha de cada centru en comunidad.madrid/centros) enantes d'un usu oficial.
> Los rexistros inclúin la columna `fuente` (consultada'l 2026-12-11).
> Nun contién datos personales privaos: solo cargos de xerencia/atención al paciente,
> teléfonos de centralina/serviciu y webs institucionales. Si falta dalgún centru pequeñu
> o una apertura reciente, añádelu editando `datos_contactos.csv` (ver guía §6).

🌐 Idiomes: [Español](README.md) · [English](README_english.md) · [Euskera](README_euskera.md) · [Bable/asturianu](README_bable.md)
📖 Guía didáctica: [Español](Guia_espanol.md) · [English](Guia_english.md) · [Euskera](Guia_euskera.md) · [Bable](Guia_bable.md)

## Dos versiones, mesmos datos

| Plataforma | Teunoloxía | Carpeta | Executable na release |
|---|---|---|---|
| **Linux** | Java 17+ (probáu con OpenJDK 25) | `java/` | `PaginasAmarillasHospitalesMostoles.jar` |
| **Windows** | C# / .NET 10 | `dotnet/PaginasAmarillasHospitalesMostoles/` | `PaginasAmarillasHospitalesMostoles.exe` (win-x64) |

Dambes versiones lleen el **mesmu** ficheru `datos_contactos.csv` (puntu y coma, UTF-8),
asina que corrixes un dau una sola vegada y val pa dambos programes.

## Usu rápidu

**Linux (Java)**
```bash
./paginas-amarillas-hospitales-mostoles.sh                  # menú interactivu
./paginas-amarillas-hospitales-mostoles.sh --listar
./paginas-amarillas-hospitales-mostoles.sh --buscar "Rey Juan Carlos"
```

**Windows (.NET)**
```bat
buscar-hospitales.cmd                               :: menú interactivu
buscar-hospitales.cmd --buscar "Rey Juan Carlos"
PaginasAmarillasHospitalesMostoles.exe --persona "Atención al Paciente"
```

**Sin acentos tamién funciona**: `mostoles`, `atencion`, `rodriguez`, `publico`
encuentren Móstoles, Atención, Rodríguez y Hospital público igual (busca normalizada).

## Opciones (idéntiques en Java y .NET)

```
(sin opciones)          Menú interactivu
--listar | -l           Listar tolos contautos
--buscar <testu> | -b   Buscar en tolos campos
--categoria <testu>     Filtrar por categoría/tipu (Hospital público, Centro de salud, Salud mental…)
--persona <testu>       Buscar por persona de referencia o cargu (Gerencia, Atención al Paciente…)
--telefono <testu>      Buscar por telefónu (ex.: 91664)
--detalle <id>          Amuesar un rexistru pol so númberu
--exportar <fmt> <ruta> Exportar el resultáu: txt | csv | json | vcf (tarxeta de contautos)
--csv <ruta>            Usar otru ficheru de datos
--probar | --test       Prueba automática interna (PASS/FAIL)
--version | -v          Versión
--ayuda | -h            Ayuda
```

Códigos de salida: `0` ✅ atopáu · `1` 🔍 ensin resultaos · `2` ❌ error d'usu.

## Compilar dende'l códigu fonte

```bash
bash scripts/compilar.sh     # xenera dist/PaginasAmarillasHospitalesMostoles.jar y el .exe win-x64
bash tests/probar.sh         # batería completa de pruebes (Java + .NET)
bash scripts/crear_release.sh 1.0.0   # ZIP de release en dist/
```

## Estructura

```
datos_contactos.csv                        Datos (fonte única, editable a mano)
java/PaginasAmarillasHospitalesMostoles.java   Versión Linux (un solu ficheru, ensin dependencies)
dotnet/PaginasAmarillasHospitalesMostoles/     Versión Windows (.NET 10, consola C#)
paginas-amarillas-hospitales-mostoles.sh       Lanzador Linux
buscar-hospitales.cmd / .ps1                   Lanzadores Windows
scripts/compilar.sh                        Compilación de dambes versiones
scripts/mirror_push.sh / mirror_sync.sh    Espeyu GitHub ⇄ GitLab
tests/probar.sh                            Pruebes automátiques
.github/workflows/mirror-a-gitlab.yml, .gitlab-ci.yml   Espeyu automáticu en CI
```

## Espeyu GitHub ⇄ GitLab (bidireccional automáticu)

- 🌐 GitHub: https://github.com/BENDER35/paginas-amarillas-hospitales-mostoles
- 🦊 GitLab: https://gitlab.com/BENDER_5000/paginas-amarillas-hospitales-mostoles
- Cada push nun llau refléxase nel otru con `git push --mirror` (GitHub Actions
  y GitLab CI). Como un espeyu de referencies **nun crea commits nuevos**, nun hai bucles.
- En local: `scripts/mirror_sync.sh` sincroniza en dambos sentíos (fusiona si diverxen).
- Detalle, secretos necesarios y verificación: ver `Guia_bable.md` §9 y `docs/MIRROR_VERIFICACION.md`.

## Añadir o correxir un contautu

Edita `datos_contactos.csv` con un editor de testu (columnes dixebraes por `;`):
`id;nombre;tipo;categoria;persona_referencia;cargo;telefono;email;direccion;web;horario;notas;fuente`
Guarda en UTF-8 y llistu: dambes versiones veránlo al instante. Ver guía §6.

## Llicencia

MIT — ver `LICENSE`. Proyeutu ciudadanu d'ayuda; nun ye un productu oficial de la
Comunidá de Madrid nin del SERMAS. Marques y nomes institucionales pertenecen a los sos titulares.

---

## Avisu llegal

- **Carácter non oficial:** Esti proyeutu ye una iniciativa ciudadana ya informativa, ensin vinculación cola alministración, organismu o empresa de la que se recueyen los datos. Nun ye un canal oficial d'atención nin de tramitación.
- **Veracidá y actualización:** Los datos vienen de fontes públiques y oficiales cuando asina s'indica, pero pueden contener fallos o quedar desactualizaos ensin preavisu. Verifica siempre la información na fonte oficial enantes de cualquier usu oficial o relevante.
- **Datos personales:** Solo s'inclúin datos de contautu públicos (cargos, teléfonos de centralina/servicios y webs institucionales). Si yes una persona afeutada y quies solicitar la correición, actualización o eliminación de los tos datos, abre un *issue* nesti repositoriu o contauta cola persona titular del proyeutu. El tratamientu realízase conforme al Reglamentu (UE) 2016/679 (RGPD) y la Llei Orgánica 3/2018 (LOPDGDD).
- **Propiedá intelectual y reutilización:** El códigu distribúise baxo la llicencia indicada en `LICENSE`, si esiste. Los datos y conteníos de terceros pertenecen a los sos correspondientes titulares y tienen que reutilizase respetando les condiciones publicaes por cada fonte (por exemplu, términos d'*open data* o llicencia ODbL cuando proceda).
- **Responsabilidá:** La persona autora nun responde del usu que se faiga de la información nin de los daños derivaos de decisiones tomaes basándose nella, nin de los conteníos de los sitios enllazaos. L'usu d'esti proyeutu implica aceptar esti avisu.
- **Emerxencies y unviu de currículums:** Nun uses los teléfonos, correos electrónicos nin direiciones d'esti direutoriu pa casos d'emerxencia nin pa unviar el tos currículum al departamentu de recursos humanos de nengún organismu nin empresa. Nuna emerxencia llama al 112 o contauta direutamente col serviciu oficial correspondiente, y pa unviar el tos currículum usa namái los canales oficiales d'emplegu de cada organismu o empresa. Esti proyeutu ye namái un direutoriu informativu y nun ye un canal oficial d'atención, tramitación nin selección de personal.

<!-- email-linkedin-v1.1.0 -->
## Busca por corréu electrónicu y LinkedIn (v1.1.0, 2026-12-13)

Toles les bases de datos d'esta serie acepten busca por corréu electrónicu y por cuenta de LinkedIn. Ferramienta común ensin dependencies:

```bash
python3 buscar_contactos.py --email testu
python3 buscar_contactos.py --linkedin empresa
python3 buscar_contactos.py --con-email
python3 buscar_contactos.py --con-linkedin
```

La columna `email_verificacion` amuesa l'estáu de cada corréu (`ok_mx`, `sintaxis_ok_sin_mx`, `sintaxis_invalida`, `sin_correo_publicado`) y la columna `linkedin` contién la páxina corporativa verificada cuando esiste. Detalle por repositoriu: `VERIFICACION_EMAIL_LINKEDIN_2026-12-13.md`.
