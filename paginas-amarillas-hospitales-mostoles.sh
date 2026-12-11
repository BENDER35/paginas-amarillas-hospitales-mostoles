#!/bin/bash
# Páginas Amarillas de los Hospitales de Móstoles — lanzador Linux (Java)
# Uso: ./paginas-amarillas-hospitales-mostoles.sh [--buscar "Rey Juan Carlos" | --listar | --probar ...]
set -e
DIR="$(cd "$(dirname "${BASH_SOURCE[0]}")" && pwd)"
export PAGINAS_HOSPITALES_CSV="${PAGINAS_HOSPITALES_CSV:-$DIR/datos_contactos.csv}"

for JAR in "$DIR/dist/PaginasAmarillasHospitalesMostoles.jar" \
           "$DIR/PaginasAmarillasHospitalesMostoles.jar" \
           "$DIR/bin/PaginasAmarillasHospitalesMostoles.jar"; do
  if [ -f "$JAR" ]; then
    exec java -jar "$JAR" "$@"
  fi
done

SRC="$DIR/java/PaginasAmarillasHospitalesMostoles.java"
CLASSDIR="$DIR/java"
if [ ! -f "$CLASSDIR/PaginasAmarillasHospitalesMostoles.class" ] || [ "$SRC" -nt "$CLASSDIR/PaginasAmarillasHospitalesMostoles.class" ]; then
  echo "Compilando versión Java…" >&2
  javac -encoding UTF-8 -d "$CLASSDIR" "$SRC"
fi
exec java -cp "$CLASSDIR" PaginasAmarillasHospitalesMostoles "$@"
