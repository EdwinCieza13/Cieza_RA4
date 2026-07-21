package data;

import java.util.*;

/**
 * JsonUtil — utilidad JSON minimalista usada por la capa de datos remota
 * (RepositorioRemoto) para hablar con los microservicios ms-cartelera y
 * ms-ventas. No se usa una librería externa (Jackson/Gson) porque este
 * entorno de desarrollo no tiene acceso a Maven Central.
 */
public class JsonUtil {

    public static String escribir(Map<String, Object> obj) {
        StringBuilder sb = new StringBuilder("{");
        boolean primero = true;
        for (Map.Entry<String, Object> e : obj.entrySet()) {
            if (!primero) sb.append(',');
            primero = false;
            sb.append('"').append(e.getKey()).append("\":");
            Object v = e.getValue();
            if (v instanceof String) sb.append('"').append(((String) v).replace("\"", "\\\"")).append('"');
            else sb.append(v);
        }
        sb.append('}');
        return sb.toString();
    }

    /** Parser simple de un array JSON de objetos planos: [ {...}, {...} ] */
    public static List<Map<String, String>> leerArregloDeObjetos(String json) {
        List<Map<String, String>> resultado = new ArrayList<>();
        if (json == null) return resultado;
        json = json.trim();
        if (json.startsWith("[")) json = json.substring(1);
        if (json.endsWith("]")) json = json.substring(0, json.length() - 1);

        int nivel = 0, inicio = -1;
        for (int i = 0; i < json.length(); i++) {
            char c = json.charAt(i);
            if (c == '{') { if (nivel == 0) inicio = i; nivel++; }
            else if (c == '}') {
                nivel--;
                if (nivel == 0 && inicio >= 0) {
                    resultado.add(leerObjetoPlano(json.substring(inicio, i + 1)));
                    inicio = -1;
                }
            }
        }
        return resultado;
    }

    public static Map<String, String> leerObjetoPlano(String json) {
        Map<String, String> resultado = new LinkedHashMap<>();
        if (json == null) return resultado;
        json = json.trim();
        if (json.startsWith("{")) json = json.substring(1);
        if (json.endsWith("}")) json = json.substring(0, json.length() - 1);

        boolean dentroComillas = false;
        int inicio = 0;
        List<String> pares = new ArrayList<>();
        for (int i = 0; i < json.length(); i++) {
            char c = json.charAt(i);
            if (c == '"' && (i == 0 || json.charAt(i - 1) != '\\')) dentroComillas = !dentroComillas;
            if (c == ',' && !dentroComillas) { pares.add(json.substring(inicio, i)); inicio = i + 1; }
        }
        if (inicio < json.length()) pares.add(json.substring(inicio));

        for (String par : pares) {
            int idx = par.indexOf(':');
            if (idx < 0) continue;
            String clave = limpiar(par.substring(0, idx));
            String valor = limpiar(par.substring(idx + 1));
            resultado.put(clave, valor);
        }
        return resultado;
    }

    private static String limpiar(String s) {
        s = s.trim();
        if (s.startsWith("\"") && s.endsWith("\"") && s.length() >= 2) s = s.substring(1, s.length() - 1);
        return s.replace("\\\"", "\"");
    }
}
