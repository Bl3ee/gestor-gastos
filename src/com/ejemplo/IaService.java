package com.ejemplo;

import java.net.URI;
import java.net.http.HttpClient;
import java.net.http.HttpRequest;
import java.net.http.HttpResponse;
import java.time.Duration;

public class IaService {

    // Pega aquí tu clave.
    private static final String API_KEY = "TU_API_KEY_AQUI";
    private static final String URL = "https://api.openai.com/v1/chat/completions";
    private static final String MODELO = "gpt-4o-mini";

    public String consejos(String resumen) {
        if (API_KEY.equals("TU_API_KEY_AQUI")) {
            return consejoLocal(resumen);
        }

        String body = """
                {
                  "model": "%s",
                  "messages": [
                    {"role": "system", "content": "Eres un asesor financiero breve. Da 3 consejos concretos y cortos en español, uno por línea, sin numerar."},
                    {"role": "user", "content": "Estos son mis gastos del mes:\\n%s"}
                  ]
                }
                """.formatted(MODELO, resumen.replace("\"", "'"));

        try {
            HttpClient client = HttpClient.newBuilder()
                    .connectTimeout(Duration.ofSeconds(10))
                    .build();

            HttpRequest req = HttpRequest.newBuilder()
                    .uri(URI.create(URL))
                    .header("Content-Type", "application/json")
                    .header("Authorization", "Bearer " + API_KEY)
                    .POST(HttpRequest.BodyPublishers.ofString(body))
                    .build();

            HttpResponse<String> resp = client.send(req, HttpResponse.BodyHandlers.ofString());
            String json = resp.body();

            int i = json.indexOf("\"content\":\"");
            if (i < 0) return "La IA no devolvió respuesta:\n" + json;
            int start = i + 11;
            int end = json.indexOf("\"", start);
            return json.substring(start, end).replace("\\n", "\n");
        } catch (Exception e) {
            return "Fallo llamando a la IA (" + e.getMessage() + "). Consejo local:\n" + consejoLocal(resumen);
        }
    }

    private String consejoLocal(String resumen) {
        return "Consejo local (sin IA):\n"
                + "- Revisa la categoría con más gasto del resumen.\n"
                + "- Fija un límite semanal por categoría.\n"
                + "- Anota cada gasto el mismo día para no olvidarlo.";
    }
}