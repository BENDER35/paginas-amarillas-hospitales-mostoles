import java.io.*;
import java.nio.charset.StandardCharsets;
import java.nio.file.*;
import java.text.Normalizer;
import java.util.*;

/**
 * Páginas Amarillas de los Hospitales de Móstoles — versión Linux/Java.
 * Sin dependencias externas:  javac PaginasAmarillasHospitalesMostoles.java && java PaginasAmarillasHospitalesMostoles --listar
 */
public class PaginasAmarillasHospitalesMostoles {
    static final String VERSION = "1.0.0";
    static final String PROGRAMA = "Páginas Amarillas de los Hospitales de Móstoles";

    record Contacto(String id,String nombre,String tipo,String categoria,String persona,
                    String cargo,String telefono,String email,String direccion,String web,
                    String horario,String notas,String fuente) {
        String todo() {
            return norm(String.join(" ", id,nombre,tipo,categoria,persona,cargo,telefono,email,direccion,web,horario,notas,fuente));
        }
        String ficha() {
            return """
                    [%s] %s
                      Tipo: %s | Categoría: %s
                      Persona de referencia: %s (%s)
                      Teléfono: %s
                      Email: %s
                      Dirección: %s
                      Web: %s
                      Horario: %s
                      Notas: %s
                      Fuente: %s""".formatted(id,nombre,tipo,categoria,persona,cargo,telefono,email,direccion,web,horario,notas,fuente);
        }
    }

    // Respaldo mínimo si no se encuentra datos_contactos.csv junto al programa.
    static final String EMBEBIDO = """
            id;nombre;tipo;categoria;persona_referencia;cargo;telefono;email;direccion;web;horario;notas;fuente
            1;Hospital Universitario de Móstoles;Hospital público;Hospital público SERMAS;Dr. Manuel Galindo Gallego;Dirección Gerencia;91 664 86 00;—;C/ Dr. Luis Montes s/n, 28935 Móstoles;https://www.comunidad.madrid/hospital/mostoles/;24 h urgencias;Hospital general de segundo nivel para Móstoles y Arroyomolinos;comunidad.madrid — Organigrama del Hospital Universitario de Móstoles (consultado 2026-12-11)
            2;Hospital Universitario de Móstoles;Hospital público;Hospital público SERMAS;D.ª Natalia Rodríguez Galán;Servicio de Atención al Paciente;91 664 86 00;atepac.hmtl@salud.madrid.org;C/ Dr. Luis Montes s/n, 28935 Móstoles;https://www.comunidad.madrid/hospital/mostoles/comunicacion/contacto;Atención al paciente;Reclamaciones, sugerencias y consultas sobre asistencia sanitaria;comunidad.madrid — Contacto del Hospital Universitario de Móstoles (consultado 2026-12-11)
            3;Hospital Universitario de Móstoles;Hospital público;Hospital público SERMAS;Julia Benito Rodríguez;Responsable de Comunicación / Prensa;91 664 86 00;—;C/ Dr. Luis Montes s/n, 28935 Móstoles;https://www.comunidad.madrid/hospital/mostoles/comunicacion/contacto;Solo medios de comunicación;No gestiona citas ni visitas de pacientes;comunidad.madrid — Contacto del Hospital Universitario de Móstoles (consultado 2026-12-11)
            4;Hospital Universitario Rey Juan Carlos;Hospital público concesionado;Hospital público SERMAS;Gerencia / Atención al Paciente;Dirección del hospital;91 481 62 25 / 900 606 056;info@hospitalreyjuancarlos.es;C/ Gladiolo s/n, 28933 Móstoles;https://www.hospitalreyjuancarlos.es/;24 h urgencias;Hospital concesionado de la red SERMAS gestionado por Quirónsalud;hospitalreyjuancarlos.es — Información de contacto (consultado 2026-12-11)
            5;Hospital Universitario HM Puerta del Sur;Hospital privado;Hospital privado;Atención al Paciente / Citas;Atención al paciente y citas;91 937 00 00 / 800 088 050;—;Av. Carlos V, 70, 28938 Móstoles;https://www.hmhospitales.com/hm-puerta-del-sur/;24 h urgencias;Citas 91 937 00 00, atención al paciente 800 088 050;hmhospitales.com — HM Puerta del Sur (consultado 2026-12-11)
            6;Centro de Especialidades Periférico Coronel de Palma;Centro de especialidades;Atención especializada SERMAS;Dirección / Atención al Ciudadano;Coordinación del centro;91 614 37 96;—;C/ Coronel de Palma s/n, 28934 Móstoles;https://www.comunidad.madrid/centros/centro-especialidades-periferico-coronel-palma;Consultas con cita. Atención continuada de enfermería L-V 21:00-08:00 y fines de semana/festivos 24 h;Centro dependiente del Hospital Universitario de Móstoles;comunidad.madrid — Centro de Especialidades Coronel de Palma (consultado 2026-12-11)
            7;Centro de Salud Mental Móstoles;Salud mental;Red pública de salud mental;Dirección / Atención al Paciente;Coordinación de salud mental;91 648 02 10 / 91 648 02 53;—;C/ Nueva York, 16, 2ª planta, 28938 Móstoles;https://www.comunidad.madrid/centros/centro-salud-mental-mostoles;Consulta programada;Fax 91 647 19 17, centro dependiente del Hospital Universitario de Móstoles;comunidad.madrid — Centro de Salud Mental Móstoles (consultado 2026-12-11)
            8;Centro de Salud Alcalde Bartolomé González;Centro de salud;Atención Primaria SERMAS;Dirección / Atención al Ciudadano;Dirección del centro de salud;91 614 13 14;—;C/ de la Independencia, 8, 28931 Móstoles;https://www.comunidad.madrid/centros/centro-salud-alcalde-bartolome-gonzalez;Cita previa;Centro de Atención Primaria de la Dirección Asistencial Oeste;comunidad.madrid — Centro de Salud Alcalde Bartolomé González (consultado 2026-12-11)
            9;Centro de Salud Barcelona;Centro de salud;Atención Primaria SERMAS;Dirección / Atención al Ciudadano;Dirección del centro de salud;91 645 17 00;—;C/ Barcelona, 31, 28936 Móstoles;https://www.comunidad.madrid/centros/centro-salud-barcelona;Cita previa;Centro de Atención Primaria de la Dirección Asistencial Oeste;comunidad.madrid — Centro de Salud Barcelona (consultado 2026-12-11)
            10;Centro de Salud Doctor Luengo Rodríguez;Centro de salud;Atención Primaria SERMAS;Dirección / Atención al Ciudadano;Dirección del centro de salud;91 646 31 42;—;C/ Nueva York, 16, 28938 Móstoles;https://www.comunidad.madrid/centros/centro-salud-doctor-luengo-rodriguez;Cita previa;Centro de Atención Primaria de la Dirección Asistencial Oeste;comunidad.madrid — Centro de Salud Doctor Luengo Rodríguez (consultado 2026-12-11)
            11;Centro de Salud Dos de Mayo;Centro de salud;Atención Primaria SERMAS;Dirección / Atención al Ciudadano;Dirección del centro de salud;91 613 04 85;—;C/ Coronel de Palma, 1, 28934 Móstoles;https://www.comunidad.madrid/centros/centro-salud-dos-mayo;Cita previa;Centro de Atención Primaria de la Dirección Asistencial Oeste;comunidad.madrid — Centro de Salud Dos de Mayo (consultado 2026-12-11)
            12;Centro de Salud El Soto;Centro de salud;Atención Primaria SERMAS;Dirección / Atención al Ciudadano;Dirección del centro de salud;91 614 63 62;—;Av. Olímpica, 38, 28935 Móstoles;https://www.comunidad.madrid/centros/centro-salud-soto;Cita previa;Centro de Atención Primaria de la Dirección Asistencial Oeste;comunidad.madrid — Centro de Salud El Soto (consultado 2026-12-11)
            13;Centro de Salud Enfermera Carmen Vázquez;Centro de salud;Atención Primaria SERMAS;Dirección / Atención al Ciudadano;Dirección del centro de salud;91 470 35 00;—;C/ de la Vía Láctea, 35, 28938 Móstoles;https://www.comunidad.madrid/centros/centro-salud-enfermera-carmen-vazquez;Cita previa;Centro de Atención Primaria de la Dirección Asistencial Oeste;comunidad.madrid — Centro de Salud Enfermera Carmen Vázquez (consultado 2026-12-11)
            14;Centro de Salud Felipe II;Centro de salud;Atención Primaria SERMAS;Dirección / Atención al Ciudadano;Dirección del centro de salud;91 646 43 33;—;Av. de Felipe II, 10, 28936 Móstoles;https://www.comunidad.madrid/centros/centro-salud-felipe-ii;Cita previa;Centro de Atención Primaria de la Dirección Asistencial Oeste;comunidad.madrid — Centro de Salud Felipe II (consultado 2026-12-11)
            15;Centro de Salud La Princesa;Centro de salud;Atención Primaria SERMAS;Dirección / Atención al Ciudadano;Dirección del centro de salud;91 664 10 31;—;C/ de Severo Ochoa, 4, 28932 Móstoles;https://www.comunidad.madrid/centros/centro-salud-princesa;Cita previa;Centro de Atención Primaria de la Dirección Asistencial Oeste;comunidad.madrid — Centro de Salud La Princesa (consultado 2026-12-11)
            16;Centro de Salud Parque Coimbra;Centro de salud;Atención Primaria SERMAS;Dirección / Atención al Ciudadano;Dirección del centro de salud;91 647 84 29;—;Av. de los Sauces, 57, 28935 Móstoles;https://www.comunidad.madrid/centros/centro-salud-parque-coimbra;Cita previa;Centro de Atención Primaria de la Dirección Asistencial Oeste;comunidad.madrid — Centro de Salud Parque Coimbra (consultado 2026-12-11)
            17;Centro de Salud Presentación Sabio;Centro de salud;Atención Primaria SERMAS;Dirección / Atención al Ciudadano;Dirección del centro de salud;91 648 92 04;—;C/ de Alonso Cano, 8, 28933 Móstoles;https://www.comunidad.madrid/centros/centro-salud-presentacion-sabio;Cita previa;Centro de Atención Primaria de la Dirección Asistencial Oeste;comunidad.madrid — Centro de Salud Presentación Sabio (consultado 2026-12-11)
            18;Centro de Tratamiento de Adicciones (CTA) Móstoles;Adicciones;Red pública de adicciones;Dirección / Adicciones;Coordinación del CTA;91 799 69 28;caidmostoles@salud.madrid.org;Pza. Villafontana s/n, 28937 Móstoles;https://www.comunidad.madrid/centros/centro-tratamiento-adicciones-cta-mostoles;L-V 09:00-21:00;Fax 91 645 96 92, centro de la red asistencial de adicciones;comunidad.madrid — CTA Móstoles (consultado 2026-12-11)
            19;Centro de Rehabilitación Psicosocial (CRPS) Móstoles;Salud mental;Red pública de atención social;Dirección / Rehabilitación Psicosocial;Coordinación del CRPS;91 664 38 75;—;C/ Juan de Juanes, 2, local 2, 28933 Móstoles;https://www.comunidad.madrid/centros/centro-rehabilitacion-psicosocial-crps-mostoles;L-V;Recurso para personas con enfermedad mental grave y duradera;comunidad.madrid — CRPS Móstoles (consultado 2026-12-11)
            20;Centro Base Nº 4 (Móstoles);Discapacidad;Centro Base de Valoración;Dirección / Valoración de Discapacidad;Orientación y valoración;91 150 17 00;—;Av. de Alcorcón, 3, 28936 Móstoles;https://www.comunidad.madrid/centros/centro-base-no-4-mostoles;Atención telefónica L-V 12:00-19:00;Valoración y orientación a personas con discapacidad;comunidad.madrid — Centro Base Nº 4 (consultado 2026-12-11)
            21;Emergencias 112 Comunidad de Madrid;Servicio esencial;Emergencias;Centro de Emergencias 112;Emergencias generales;112;—;Comunidad de Madrid;https://www.comunidad.madrid/112;24 h;Urgencias y emergencias sanitarias;comunidad.madrid — 112 (consultado 2026-12-11)
            22;Cita sanitaria Comunidad de Madrid;Servicio público;Salud Madrid;Atención telefónica 012;Información y cita sanitaria;012;—;Comunidad de Madrid;https://www.comunidad.madrid/salud/cita-sanitaria;Información ciudadana;Canal 012 de información y cita sanitaria;comunidad.madrid — Cita sanitaria (consultado 2026-12-11)
            """;

    static String norm(String s) {
        if (s == null) return "";
        return Normalizer.normalize(s, Normalizer.Form.NFD)
                .replaceAll("\\p{InCombiningDiacriticalMarks}+", "")
                .toLowerCase(Locale.ROOT).trim();
    }

    static List<List<String>> parseCsv(BufferedReader br) throws IOException {
        List<List<String>> rows = new ArrayList<>();
        String line;
        while ((line = br.readLine()) != null) {
            if (line.isBlank()) continue;
            List<String> cols = new ArrayList<>();
            StringBuilder cur = new StringBuilder(); boolean inQ = false;
            for (int i = 0; i < line.length(); i++) {
                char c = line.charAt(i);
                if (inQ) {
                    if (c == '"') { if (i+1 < line.length() && line.charAt(i+1) == '"') { cur.append('"'); i++; } else inQ = false; }
                    else cur.append(c);
                } else if (c == '"') inQ = true;
                else if (c == ';') { cols.add(cur.toString().trim()); cur.setLength(0); }
                else cur.append(c);
            }
            cols.add(cur.toString().trim());
            rows.add(cols);
        }
        return rows;
    }

    static Path buscarCsv(String explicito) {
        List<Path> candidatas = new ArrayList<>();
        if (explicito != null) candidatas.add(Path.of(explicito));
        String env = System.getenv("PAGINAS_HOSPITALES_CSV");
        if (env != null && !env.isBlank()) candidatas.add(Path.of(env));
        Path cwd = Path.of("").toAbsolutePath();
        for (Path p = cwd; p != null; p = p.getParent()) {
            candidatas.add(p.resolve("datos_contactos.csv"));
            candidatas.add(p.resolve("../../datos_contactos.csv").normalize());
        }
        try {
            Path code = Path.of(PaginasAmarillasHospitalesMostoles.class.getProtectionDomain().getCodeSource().getLocation().toURI());
            Path dir = Files.isDirectory(code) ? code : code.getParent();
            for (int i = 0; i < 5 && dir != null; i++, dir = dir.getParent()) candidatas.add(dir.resolve("datos_contactos.csv"));
        } catch (Exception ignored) {}
        for (Path p : candidatas) if (Files.exists(p)) return p;
        return null;
    }

    static List<Contacto> cargar(String explicito) throws IOException {
        Path csv = buscarCsv(explicito);
        List<List<String>> rows;
        if (csv == null) {
            System.err.println("Aviso: no se encontró datos_contactos.csv; se usan datos incorporados mínimos. "
                    + "Coloca el CSV junto al programa o usa --csv RUTA.");
            rows = parseCsv(new BufferedReader(new StringReader(EMBEBIDO)));
        } else {
            try (BufferedReader br = Files.newBufferedReader(csv, StandardCharsets.UTF_8)) { rows = parseCsv(br); }
        }
        List<Contacto> out = new ArrayList<>();
        for (int i = 1; i < rows.size(); i++) { // fila 0 = cabecera
            List<String> r = new ArrayList<>(rows.get(i));
            while (r.size() < 13) r.add("");
            out.add(new Contacto(r.get(0),r.get(1),r.get(2),r.get(3),r.get(4),r.get(5),r.get(6),
                    r.get(7),r.get(8),r.get(9),r.get(10),r.get(11),r.get(12)));
        }
        return out;
    }

    static List<Contacto> filtrar(List<Contacto> datos, String modo, String q) {
        String n = norm(q == null ? "" : q);
        if (n.isEmpty()) return datos;
        List<Contacto> out = new ArrayList<>();
        for (Contacto c : datos) {
            boolean ok = switch (modo) {
                case "persona" -> norm(c.persona + " " + c.cargo).contains(n);
                case "categoria" -> norm(c.categoria + " " + c.tipo).contains(n);
                case "telefono" -> norm(c.telefono).replace(" ", "").contains(n.replace(" ", ""));
                case "id" -> c.id.equals(q.trim());
                default -> c.todo().contains(n);
            };
            if (ok) out.add(c);
        }
        return out;
    }

    static void mostrar(List<Contacto> lista) {
        if (lista.isEmpty()) { System.out.println("Sin resultados. Prueba con «--listar» o una palabra más corta (sin acentos también funciona)."); return; }
        for (Contacto c : lista) System.out.println(c.ficha() + "\n");
        System.out.println("Total: " + lista.size() + " registro(s) — " + PROGRAMA + " v" + VERSION);
    }

    static String jsonEsc(String s) { return s.replace("\\","\\\\").replace("\"","\\\"").replace("\n"," "); }
    static void exportar(List<Contacto> lista, String formato, String ruta) throws IOException {
        StringBuilder sb = new StringBuilder();
        switch (formato.toLowerCase(Locale.ROOT)) {
            case "json" -> {
                sb.append("[\n");
                for (int i = 0; i < lista.size(); i++) { Contacto c = lista.get(i);
                    sb.append("  {\"id\":\"%s\",\"nombre\":\"%s\",\"tipo\":\"%s\",\"categoria\":\"%s\",\"persona_referencia\":\"%s\",\"cargo\":\"%s\",\"telefono\":\"%s\",\"email\":\"%s\",\"direccion\":\"%s\",\"web\":\"%s\",\"horario\":\"%s\",\"notas\":\"%s\",\"fuente\":\"%s\"}%s\n"
                        .formatted(jsonEsc(c.id),jsonEsc(c.nombre),jsonEsc(c.tipo),jsonEsc(c.categoria),jsonEsc(c.persona),jsonEsc(c.cargo),jsonEsc(c.telefono),jsonEsc(c.email),jsonEsc(c.direccion),jsonEsc(c.web),jsonEsc(c.horario),jsonEsc(c.notas),jsonEsc(c.fuente), i+1<lista.size()?",":""));
                }
                sb.append("]\n");
            }
            case "csv" -> {
                sb.append("id;nombre;tipo;categoria;persona_referencia;cargo;telefono;email;direccion;web;horario;notas;fuente\n");
                for (Contacto c : lista) sb.append(String.join(";", c.id,c.nombre,c.tipo,c.categoria,c.persona,c.cargo,c.telefono,c.email,c.direccion,c.web,c.horario,c.notas,c.fuente)).append("\n");
            }
            case "vcf" -> {
                for (Contacto c : lista) sb.append("BEGIN:VCARD\nVERSION:3.0\nFN:").append(c.nombre)
                    .append("\nORG:").append(c.categoria).append(" - Hospitales de Móstoles")
                    .append("\nTITLE:").append(c.cargo).append("\nTEL;TYPE=WORK:").append(c.telefono.replaceAll("[^0-9+ ]","").trim())
                    .append("\nEMAIL:").append(c.email.startsWith("—")?"":c.email)
                    .append("\nADR:;;").append(c.direccion).append("\nURL:").append(c.web)
                    .append("\nNOTE:").append(c.persona).append(" - ").append(c.notas).append("\nEND:VCARD\n\n");
            }
            default -> { for (Contacto c : lista) sb.append(c.ficha()).append("\n\n"); }
        }
        Files.writeString(Path.of(ruta), sb.toString(), StandardCharsets.UTF_8);
        System.out.println("Exportado: " + lista.size() + " registro(s) -> " + ruta + " (" + formato + ")");
    }

    static void ayuda() {
        System.out.println("""
                %s v%s
                Uso: java PaginasAmarillasHospitalesMostoles [opciones]

                  (sin opciones)        Modo interactivo (menú)
                  --listar | -l         Listar todos los contactos
                  --buscar <texto>|-b   Buscar en todos los campos (admite acentos o no)
                  --categoria <texto>   Filtrar por categoría/tipo (ej.: Hospital público, Centro de salud)
                  --persona <texto>     Buscar por persona de referencia o cargo
                  --telefono <texto>    Buscar por teléfono (ej.: 91664)
                  --detalle <id>        Mostrar el registro con ese id
                  --exportar <formato> <ruta>   formato: txt|csv|json|vcf (tras un filtro, exporta el filtro)
                  --csv <ruta>          Usar otro fichero de datos (por defecto: datos_contactos.csv)
                  --probar | --test     Ejecutar la prueba automática interna (PASS/FAIL)
                  --version | -v        Versión
                  --ayuda | -h          Esta ayuda

                Ejemplos:
                  java PaginasAmarillasHospitalesMostoles --buscar "Rey Juan Carlos"
                  java PaginasAmarillasHospitalesMostoles --persona "Atención al Paciente"
                  java PaginasAmarillasHospitalesMostoles --categoria "Hospital público" --exportar json hospitales-publicos.json
                """.formatted(PROGRAMA, VERSION));
    }

    static int probar(List<Contacto> d) {
        int ok = 0, total = 0;
        Object[][] casos = {
            {"listar", "", d.size() > 0},
            {"buscar", "Rey Juan Carlos", !filtrar(d,"buscar","Rey Juan Carlos").isEmpty()},
            {"buscar", "Puerta del Sur", filtrar(d,"buscar","Puerta del Sur").size() >= 1},
            {"buscar", "Móstoles sin acento: mostoles", filtrar(d,"buscar","mostoles").size() >= 1},
            {"buscar", "Galindo", filtrar(d,"buscar","Galindo").size() >= 1},
            {"persona", "Atención al Paciente", filtrar(d,"persona","Atención al Paciente").size() >= 1},
            {"persona", "Gerencia", filtrar(d,"persona","Gerencia").size() >= 1},
            {"categoria", "Hospital público", filtrar(d,"categoria","Hospital público").size() >= 1},
            {"telefono", "91664", filtrar(d,"telefono","91664").size() >= 1},
            {"id", "1", d.stream().anyMatch(c -> c.id.equals("1"))},
            {"sin-resultados", "zzzznoexiste", filtrar(d,"buscar","zzzznoexiste").isEmpty()},
        };
        for (Object[] c : casos) {
            total++; boolean r = (Boolean) c[2];
            System.out.println((r ? "PASS" : "FAIL") + "  " + c[0] + "  " + c[1]);
            if (r) ok++;
        }
        // exportar temporal y comprobar que se escribió
        try {
            Path tmp = Files.createTempFile("paginas-hospitales-prueba", ".json");
            exportar(filtrar(d,"buscar","Rey Juan Carlos"), "json", tmp.toString());
            boolean r = Files.exists(tmp) && Files.size(tmp) > 10; total++; if (r) ok++;
            System.out.println((r?"PASS":"FAIL") + "  exportar-json  " + tmp);
            Files.deleteIfExists(tmp);
        } catch (Exception e) { total++; System.out.println("FAIL  exportar-json  " + e); }
        System.out.println("PRUEBA: " + ok + "/" + total + " checks OK");
        return ok == total ? 0 : 1;
    }

    static String pedir(BufferedReader in, String prompt) throws IOException {
        System.out.print(prompt); System.out.flush();
        String s = in.readLine(); if (s == null) throw new EOFException(); return s.trim();
    }

    static void interactivo(List<Contacto> d) throws IOException {
        BufferedReader in = new BufferedReader(new InputStreamReader(System.in, StandardCharsets.UTF_8));
        System.out.println("=== " + PROGRAMA + " v" + VERSION + " (Java/Linux) ===");
        System.out.println("Datos públicos: verificar siempre en https://www.comunidad.madrid/salud antes de un uso oficial.");
        while (true) {
            System.out.println("\n1 Listar todo   2 Buscar texto   3 Por categoría   4 Por persona   5 Por teléfono   0 Salir");
            String op = pedir(in, "Elige una opción: ");
            switch (op) {
                case "1" -> mostrar(d);
                case "2" -> mostrar(filtrar(d, "buscar", pedir(in, "Texto a buscar: ")));
                case "3" -> mostrar(filtrar(d, "categoria", pedir(in, "Categoría (ej. Centro de salud): ")));
                case "4" -> mostrar(filtrar(d, "persona", pedir(in, "Persona o cargo: ")));
                case "5" -> mostrar(filtrar(d, "telefono", pedir(in, "Teléfono: ")));
                case "0", "salir", "exit", "q" -> { System.out.println("Hasta pronto."); return; }
                default -> System.out.println("Opción no válida.");
            }
        }
    }

    public static void main(String[] args) {
        try {
            String csv = null, modo = null, consulta = null, exportFormato = null, exportRuta = null;
            for (int i = 0; i < args.length; i++) {
                String a = args[i]; String v = (i+1 < args.length) ? args[i+1] : null;
                switch (a) {
                    case "--listar","--list","-l" -> { modo = "listar"; }
                    case "--buscar","--search","-b","--categoria","--persona","--telefono","--detalle" -> {
                        if (v == null || v.startsWith("--") && v.length()>2 && !v.matches("--\\d.*")) { System.err.println("Falta el valor para " + a); ayuda(); System.exit(2); }
                        modo = a.replace("--","").replace("-b","buscar"); if (a.equals("-b")) modo = "buscar";
                        if (a.equals("--detalle")) modo = "id";
                        consulta = v; i++;
                    }
                    case "--exportar","--export" -> {
                        if (v == null || i+2 >= args.length) { System.err.println("Uso: --exportar <txt|csv|json|vcf> <ruta>"); System.exit(2); }
                        exportFormato = v; exportRuta = args[i+2]; i += 2;
                    }
                    case "--csv" -> { if (v == null) { System.err.println("Falta la ruta para --csv"); System.exit(2);} csv = v; i++; }
                    case "--version","-v" -> { System.out.println(PROGRAMA + " v" + VERSION + " (Java)"); return; }
                    case "--ayuda","--help","-h" -> { ayuda(); return; }
                    case "--probar","--test" -> { modo = "probar"; }
                    default -> { System.err.println("Opción desconocida: " + a); ayuda(); System.exit(2); }
                }
            }
            List<Contacto> datos = cargar(csv);
            if ("probar".equals(modo)) System.exit(probar(datos));
            List<Contacto> resultado;
            if (modo == null && exportFormato == null) { interactivo(datos); return; }
            else if (modo == null || modo.equals("listar")) resultado = datos;
            else resultado = filtrar(datos, modo, consulta);
            if (exportFormato != null) { exportar(resultado, exportFormato, exportRuta); return; }
            mostrar(resultado);
            if (resultado.isEmpty()) System.exit(1);
        } catch (EOFException e) {
            System.out.println("\nFin de la entrada. Hasta pronto."); // salida del modo interactivo con Ctrl-D / tubería cerrada
        } catch (Exception e) {
            System.err.println("Error: " + e.getMessage()); e.printStackTrace(); System.exit(2);
        }
    }
}
