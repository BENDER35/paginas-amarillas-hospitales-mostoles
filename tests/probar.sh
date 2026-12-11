#!/bin/bash
# Prueba automática: Java (Linux) y .NET (donde haya SDK). Sale con código !=0 si algo falla.
set -u
DIR="$(cd "$(dirname "${BASH_SOURCE[0]}")/.." && pwd)"
cd "$DIR"
export PAGINAS_HOSPITALES_CSV="$DIR/datos_contactos.csv"
FALLOS=0
LOG=/tmp/paginas-hospitales-prueba.log

ok()   { echo "PASS $1"; }
fail() { echo "FAIL $1"; sed 's/^/    /' "$LOG" 2>/dev/null | head -n 20; FALLOS=$((FALLOS+1)); }

ejecuta() { local n="$1"; shift; if "$@" >"$LOG" 2>&1; then ok "$n"; else fail "$n"; fi; }
ejecuta_grep() { local n="$1" p="$2"; shift 2; if "$@" >"$LOG" 2>&1 && grep -qi "$p" "$LOG"; then ok "$n"; else fail "$n"; fi; }

echo "== Integridad de datos =="
if awk -F';' 'NF != 13 { printf "línea %d: %d columnas\n", NR, NF; malo=1 } END { exit malo }' datos_contactos.csv >"$LOG" 2>&1; then
  ok "CSV: 13 columnas en todas las filas"
else
  fail "CSV: 13 columnas en todas las filas"
fi
if awk -F';' 'NR > 1 { if (visto[$1]++) { print "id duplicado: " $1; malo=1 } } END { if (NR-1 != 22) { print "filas de datos: " NR-1; malo=1 } exit malo }' datos_contactos.csv >"$LOG" 2>&1; then
  ok "CSV: 22 ids únicos"
else
  fail "CSV: 22 ids únicos"
fi

echo "== Compilar Java =="
javac -encoding UTF-8 -d java java/PaginasAmarillasHospitalesMostoles.java >"$LOG" 2>&1 || fail "compilar Java"

ejecuta       "java --version" java -cp java PaginasAmarillasHospitalesMostoles --version
ejecuta       "java --probar (interna)" java -cp java PaginasAmarillasHospitalesMostoles --probar
ejecuta       "java --listar" java -cp java PaginasAmarillasHospitalesMostoles --listar
ejecuta_grep  "java --buscar 'Rey Juan Carlos'" "Rey Juan Carlos" java -cp java PaginasAmarillasHospitalesMostoles --buscar "Rey Juan Carlos"
ejecuta_grep  "java --buscar mostoles (sin tilde)" "Móstoles" java -cp java PaginasAmarillasHospitalesMostoles --buscar mostoles
ejecuta       "java --buscar ATENCION (mayúsculas, sin acento)" java -cp java PaginasAmarillasHospitalesMostoles --buscar ATENCION
ejecuta_grep  "java --persona Gerencia" "Gerencia" java -cp java PaginasAmarillasHospitalesMostoles --persona Gerencia
ejecuta       "java --persona 'Atención al Paciente'" java -cp java PaginasAmarillasHospitalesMostoles --persona "Atención al Paciente"
ejecuta       "java --categoria 'Hospital privado'" java -cp java PaginasAmarillasHospitalesMostoles --categoria "Hospital privado"
ejecuta       "java --categoria 'Hospital público'" java -cp java PaginasAmarillasHospitalesMostoles --categoria "Hospital público"
ejecuta       "java --telefono 91664" java -cp java PaginasAmarillasHospitalesMostoles --telefono 91664
ejecuta_grep  "java --detalle 4" "Rey Juan Carlos" java -cp java PaginasAmarillasHospitalesMostoles --detalle 4
ejecuta       "java exportar json" java -cp java PaginasAmarillasHospitalesMostoles --buscar "Rey Juan Carlos" --exportar json /tmp/paginas-hospitales.json
if [ -s /tmp/paginas-hospitales.json ] && grep -q nombre /tmp/paginas-hospitales.json; then ok "json contiene datos"; else echo "FAIL json contiene datos"; FALLOS=$((FALLOS+1)); fi
ejecuta       "java exportar vcf" java -cp java PaginasAmarillasHospitalesMostoles --exportar vcf /tmp/paginas-hospitales.vcf
if grep -q VCARD /tmp/paginas-hospitales.vcf 2>/dev/null; then ok "vcf contiene VCARD"; else echo "FAIL vcf contiene VCARD"; FALLOS=$((FALLOS+1)); fi

java -cp java PaginasAmarillasHospitalesMostoles --buscar zzzznoexiste >"$LOG" 2>&1; [ $? -eq 1 ] && ok "java sin resultados -> sale 1" || fail "java sin resultados -> sale 1"
java -cp java PaginasAmarillasHospitalesMostoles --inventado >"$LOG" 2>&1;        [ $? -eq 2 ] && ok "java opción desconocida -> sale 2" || fail "java opción desconocida -> sale 2"
printf '1\n0\n' | java -cp java PaginasAmarillasHospitalesMostoles >"$LOG" 2>&1;  [ $? -eq 0 ] && ok "java interactivo (tubería 1+0)" || fail "java interactivo (tubería 1+0)"
ejecuta       "lanzador paginas-amarillas-hospitales-mostoles.sh" ./paginas-amarillas-hospitales-mostoles.sh --buscar "Puerta del Sur"

if command -v dotnet >/dev/null 2>&1; then
  echo "== .NET =="
  ejecuta "dotnet build" dotnet build dotnet/PaginasAmarillasHospitalesMostoles/PaginasAmarillasHospitalesMostoles.csproj --nologo -v q
  ejecuta       "dotnet --probar (interna)" dotnet run --project dotnet/PaginasAmarillasHospitalesMostoles/PaginasAmarillasHospitalesMostoles.csproj --no-build -- --probar
  ejecuta_grep  "dotnet --buscar 'Rey Juan Carlos'" "Rey Juan Carlos" dotnet run --project dotnet/PaginasAmarillasHospitalesMostoles/PaginasAmarillasHospitalesMostoles.csproj --no-build -- --buscar "Rey Juan Carlos"
  ejecuta_grep  "dotnet --buscar mostoles (sin tilde)" "Móstoles" dotnet run --project dotnet/PaginasAmarillasHospitalesMostoles/PaginasAmarillasHospitalesMostoles.csproj --no-build -- --buscar mostoles
  ejecuta       "dotnet --persona Gerencia" dotnet run --project dotnet/PaginasAmarillasHospitalesMostoles/PaginasAmarillasHospitalesMostoles.csproj --no-build -- --persona Gerencia
  ejecuta       "dotnet --listar" dotnet run --project dotnet/PaginasAmarillasHospitalesMostoles/PaginasAmarillasHospitalesMostoles.csproj --no-build -- --listar
  ejecuta       "dotnet exportar json" dotnet run --project dotnet/PaginasAmarillasHospitalesMostoles/PaginasAmarillasHospitalesMostoles.csproj --no-build -- --exportar json /tmp/paginas-hospitales-dotnet.json
else
  echo "AVISO: dotnet no está instalado; se omite .NET."
fi

echo
if [ "$FALLOS" -eq 0 ]; then echo "RESULTADO: TODO CORRECTO ✔"; else echo "RESULTADO: $FALLOS FALLO(S) ✘"; exit 1; fi
