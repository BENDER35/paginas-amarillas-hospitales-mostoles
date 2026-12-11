#!/bin/bash
# Crea PaginasAmarillasHospitalesMostoles-v<VERSION>.zip listo para adjuntar a una release.
# Uso: bash scripts/crear_release.sh [version]   (por defecto: 1.0.0)
set -e
VERSION="${1:-1.0.0}"
DIR="$(cd "$(dirname "${BASH_SOURCE[0]}")/.." && pwd)"
cd "$DIR"
STAGE="dist/stage-v$VERSION"
ZIP="dist/PaginasAmarillasHospitalesMostoles-v$VERSION.zip"
rm -rf "$STAGE"

bash scripts/compilar.sh
mkdir -p "$STAGE/bin" "$STAGE/java" "$STAGE/dotnet/PaginasAmarillasHospitalesMostoles" "$STAGE/scripts" "$STAGE/tests" "$STAGE/docs" "$STAGE/.github/workflows"

# Documentación y datos (raíz)
cp README*.md Guia_*.md LICENSE CHANGELOG.md datos_contactos.csv "$STAGE/"
cp paginas-amarillas-hospitales-mostoles.sh buscar-hospitales.cmd buscar-hospitales.ps1 "$STAGE/"
# Código fuente
cp java/PaginasAmarillasHospitalesMostoles.java "$STAGE/java/"
cp dotnet/PaginasAmarillasHospitalesMostoles/Program.cs dotnet/PaginasAmarillasHospitalesMostoles/PaginasAmarillasHospitalesMostoles.csproj "$STAGE/dotnet/PaginasAmarillasHospitalesMostoles/"
cp scripts/*.sh "$STAGE/scripts/"
cp tests/probar.sh "$STAGE/tests/"
cp docs/*.md "$STAGE/docs/" 2>/dev/null || true
cp .github/workflows/*.yml "$STAGE/.github/workflows/"
cp .gitlab-ci.yml "$STAGE/"
# Binarios
cp dist/PaginasAmarillasHospitalesMostoles.jar "$STAGE/bin/"
cp dist/PaginasAmarillasHospitalesMostoles.jar "$STAGE/PaginasAmarillasHospitalesMostoles.jar"
if [ -f dist/win-x64/PaginasAmarillasHospitalesMostoles.exe ]; then
  cp dist/win-x64/PaginasAmarillasHospitalesMostoles.exe "$STAGE/bin/"
  cp dist/win-x64/PaginasAmarillasHospitalesMostoles.exe "$STAGE/PaginasAmarillasHospitalesMostoles.exe"
fi
cp datos_contactos.csv "$STAGE/bin/" 2>/dev/null || true

cat > "$STAGE/LEEME_RELEASE.txt" <<EOF
Páginas Amarillas de los Hospitales de Móstoles v$VERSION
=========================================================
Linux (Java):  ./paginas-amarillas-hospitales-mostoles.sh        (o: java -jar PaginasAmarillasHospitalesMostoles.jar --listar)
Windows (.NET): buscar-hospitales.cmd                            (o: PaginasAmarillasHospitalesMostoles.exe --listar)
Datos:           datos_contactos.csv  (debe quedar junto a los ejecutables)
Guía:            Guia_espanol.md (también EN / Euskera / Bable)
Prueba rápida:   --probar   Ejemplo: --buscar "Rey Juan Carlos"
Verifica siempre los datos en https://www.comunidad.madrid/servicios/salud antes de un uso oficial.
EOF

# Sumas de comprobación de los binarios
( cd "$STAGE" && sha256sum bin/PaginasAmarillasHospitalesMostoles.jar bin/PaginasAmarillasHospitalesMostoles.exe datos_contactos.csv > CHECKSUMS_SHA256.txt 2>/dev/null || sha256sum bin/PaginasAmarillasHospitalesMostoles.jar datos_contactos.csv > CHECKSUMS_SHA256.txt )

rm -f "$ZIP"
(cd dist && zip -r -q "PaginasAmarillasHospitalesMostoles-v$VERSION.zip" "stage-v$VERSION")
sha256sum "$ZIP" > "$ZIP.sha256"
echo "Creado: $ZIP"
ls -lh "$ZIP"
