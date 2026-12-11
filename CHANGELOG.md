# Changelog — Páginas Amarillas de los Hospitales de Móstoles

## v1.0.0 — 2026-12-11

- Primera versión pública.
- Base de datos `datos_contactos.csv` con 22 fichas: los tres hospitales de
  Móstoles (Hospital Universitario de Móstoles, Hospital Universitario Rey Juan
  Carlos y Hospital Universitario HM Puerta del Sur), el Centro de Especialidades
  Periférico Coronel de Palma, el Centro de Salud Mental de Móstoles, los diez
  centros de salud de atención primaria del municipio, los recursos públicos de
  adicciones, rehabilitación psicosocial y valoración de la discapacidad, y los
  teléfonos generales 112 (emergencias) y 012 (cita/información). Datos verificados
  en las webs oficiales el 2026-12-11.
- Versión Linux en Java (`PaginasAmarillasHospitalesMostoles.jar`).
- Versión Windows en C#/.NET 10 (`PaginasAmarillasHospitalesMostoles.exe`, win-x64).
- Búsqueda normalizada (sin mayúsculas, sin acentos y sin ñ: `mostoles` = `Móstoles`,
  `atencion` = `Atención`), filtros por categoría/persona-referencia/teléfono,
  detalle por id y exportación a txt/csv/json/vcf. Códigos de salida 0/1/2.
- README y guía didáctica en español, inglés, euskera y bable/asturianu.
- Espejo bidireccional automático GitHub ⇄ GitLab (GitHub Actions + GitLab CI +
  workflow programado cada 15 min + scripts locales `mirror_push.sh`/`mirror_sync.sh`).
