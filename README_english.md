# Yellow Pages of the Hospitals of Móstoles

Console search tool to find **contact details and reference persons** for the hospitals
and health centres of Móstoles (Community of Madrid): the town's three hospitals
(**Hospital Universitario de Móstoles** in the SERMAS public network, the concessionary
**Hospital Universitario Rey Juan Carlos** and the private **Hospital Universitario HM
Puerta del Sur**), the **Centro de Especialidades Periférico Coronel de Palma**, the
**Centro de Salud Mental de Móstoles**, the **ten primary-care health centres** (Alcalde
Bartolomé González, Barcelona, Doctor Luengo Rodríguez, Dos de Mayo, El Soto, Enfermera
Carmen Vázquez, Felipe II, La Princesa, Parque Coimbra and Presentación Sabio), the
**Addiction Treatment Centre (CTA)**, the **Psychosocial Rehabilitation Centre (CRPS)**,
the **Centro Base Nº 4** disability assessment centre and the general **112** / **012**
emergency and health-appointment numbers. **22 records** in total.
> ⚠️ **Always verify the data on the official source** ([Community of Madrid — Health](https://www.comunidad.madrid/servicios/salud) /
> each centre's page at comunidad.madrid/centros) before any official use.
> Every record includes a `fuente` (source) column, checked on 2026-12-11.
> It contains no private personal data: only management/patient-care roles, main
> switchboard/service numbers and institutional websites. If a small centre or a recent
> opening is missing, add it by editing `datos_contactos.csv` (see guide §6).

🌐 Languages: [Español](README.md) · [English](README_english.md) · [Euskera](README_euskera.md) · [Bable/asturianu](README_bable.md)
📖 Teaching guide: [Español](Guia_espanol.md) · [English](Guia_english.md) · [Euskera](Guia_euskera.md) · [Bable](Guia_bable.md)

## Two versions, same data

| Platform | Technology | Folder | Release executable |
|---|---|---|---|
| **Linux** | Java 17+ (tested with OpenJDK 25) | `java/` | `PaginasAmarillasHospitalesMostoles.jar` |
| **Windows** | C# / .NET 10 | `dotnet/PaginasAmarillasHospitalesMostoles/` | `PaginasAmarillasHospitalesMostoles.exe` (win-x64) |

Both read the **same** `datos_contactos.csv` file (semicolon-separated, UTF-8), so you
fix a value once and both programs get it.

## Quick start

**Linux (Java)**
```bash
./paginas-amarillas-hospitales-mostoles.sh                  # interactive menu
./paginas-amarillas-hospitales-mostoles.sh --listar
./paginas-amarillas-hospitales-mostoles.sh --buscar "Rey Juan Carlos"   # --buscar = --search
```

**Windows (.NET)**
```bat
buscar-hospitales.cmd                               :: interactive menu
buscar-hospitales.cmd --buscar "Rey Juan Carlos"
PaginasAmarillasHospitalesMostoles.exe --persona "Atención al Paciente"
```

**Accent-free search works too**: `mostoles`, `atencion`, `rodriguez`, `publico` find
Móstoles, Atención, Rodríguez and Hospital público just the same (normalised search).

## Options (identical in Java and .NET)

```
(no options)            Interactive menu
--listar | -l           List all contacts
--buscar <text> | -b    Search all fields
--categoria <text>      Filter by category/type (Hospital público, Centro de salud, Salud mental…)
--persona <text>        Search by reference person or role (Gerencia, Atención al Paciente…)
--telefono <text>       Search by phone (e.g. 91664)
--detalle <id>          Show one record by its number
--exportar <fmt> <path> Export the result: txt | csv | json | vcf (contact cards)
--csv <path>            Use another data file
--probar | --test       Built-in self-test (PASS/FAIL)
--version | -v          Version
--ayuda | -h            Help
```

Exit codes: `0` ✅ found · `1` 🔍 no results · `2` ❌ usage error.
Handy in scripts: `program --buscar "Rey Juan Carlos" || echo "not there"`.

## Building from source

```bash
bash scripts/compilar.sh       # builds dist/PaginasAmarillasHospitalesMostoles.jar and the win-x64 .exe
bash tests/probar.sh           # full test suite (Java + .NET)
bash scripts/crear_release.sh 1.0.0   # release ZIP in dist/
```

## Layout

```
datos_contactos.csv                  Data (single source, editable by hand)
java/PaginasAmarillasHospitalesMostoles.java   Linux version (one file, no dependencies)
dotnet/PaginasAmarillasHospitalesMostoles/     Windows version (.NET 10, C# console)
paginas-amarillas-hospitales-mostoles.sh       Linux launcher
buscar-hospitales.cmd / .ps1         Windows launchers
scripts/compilar.sh                  Builds both versions
scripts/mirror_push.sh / mirror_sync.sh  GitHub ⇄ GitLab mirror
tests/probar.sh                      Automated tests
.github/workflows/mirror-a-gitlab.yml, .gitlab-ci.yml   Automatic CI mirror
```

## GitHub ⇄ GitLab mirror (automatic, bidirectional)

- 🌐 GitHub: https://github.com/BENDER35/paginas-amarillas-hospitales-mostoles
- 🦊 GitLab: https://gitlab.com/BENDER_5000/paginas-amarillas-hospitales-mostoles
- Every push on one side is mirrored to the other with `git push --mirror` (GitHub
  Actions and GitLab CI). Mirroring references **creates no new commits**, so there are no loops.
- Locally: `scripts/mirror_sync.sh` syncs both ways (merges if they diverged).
- Details, required secrets and verification: see `Guia_english.md` §9 and `docs/MIRROR_VERIFICACION.md`.

## Adding or fixing a contact

Edit `datos_contactos.csv` in a text editor (columns separated by `;`):
`id;nombre;tipo;categoria;persona_referencia;cargo;telefono;email;direccion;web;horario;notas;fuente`
Save as UTF-8 and that's it: both versions see it instantly. See guide §6.

## License

MIT — see `LICENSE`. Citizen help project; not an official Community of Madrid or SERMAS
product. Brands and institutional names belong to their owners.

---

## Legal notice

- **Unofficial nature:** This is a citizen, information-only initiative, with no affiliation to the administration, body or company whose data are collected here. It is not an official service or processing channel.
- **Accuracy and updates:** The data come from public, official sources where stated, but may contain errors or become outdated without prior notice. Always verify the information at the official source before any official or relevant use.
- **Personal data:** Only public contact data are included (public offices, switchboard/service phone numbers and institutional websites). If you are an affected person and wish to request correction, updating or deletion of your data, please open an issue in this repository or contact the project owner. Processing complies with Regulation (EU) 2016/679 (GDPR) and Spanish Organic Law 3/2018 (LOPDGDD).
- **Intellectual property and reuse:** The code is distributed under the licence stated in `LICENSE`, if any. Third-party data and content belong to their respective owners and must be reused in accordance with the terms published by each source (for example, open data terms or the ODbL licence where applicable).
- **Liability:** The author is not liable for how the information is used, for damage arising from decisions based on it, or for the content of linked sites. Using this project implies acceptance of this notice.
- **Emergencies and submitting CVs:** Do not use the phone numbers, email addresses or postal addresses in this directory for emergencies or to send your CV to the human resources department of any body or company listed here. In an emergency call 112 or contact the relevant official service directly, and to submit your CV use only the official employment channels of each body or company. This project is only an information directory and is not an official channel for assistance, processing or staff recruitment.

<!-- email-linkedin-v1.1.0 -->
## Search by email and LinkedIn (v1.1.0, 2026-12-13)

Every database in this series supports searching by email address and by LinkedIn account. Common dependency-free tool:

```bash
python3 buscar_contactos.py --email text
python3 buscar_contactos.py --linkedin company
python3 buscar_contactos.py --con-email
python3 buscar_contactos.py --con-linkedin
```

The `email_verificacion` column shows each email's status (`ok_mx`, `sintaxis_ok_sin_mx`, `sintaxis_invalida`, `sin_correo_publicado`) and the `linkedin` column holds the verified corporate page when one exists. Per-repository detail: `VERIFICACION_EMAIL_LINKEDIN_2026-12-13.md`.
