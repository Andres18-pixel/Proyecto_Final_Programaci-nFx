package com.tuempresa.ezencuestafx.service;

import com.google.gson.Gson;
import com.google.gson.JsonArray;
import com.google.gson.JsonElement;
import com.google.gson.JsonObject;
import com.google.gson.JsonParser;
import com.tuempresa.ezencuestafx.model.Pregunta;
import com.tuempresa.ezencuestafx.model.TipoPregunta;

import java.net.URI;
import java.net.http.HttpClient;
import java.net.http.HttpRequest;
import java.net.http.HttpResponse;
import java.time.Duration;
import java.util.ArrayList;
import java.util.List;

public class GeminiPreguntaService {

    private static final String MODEL_NAME = "gemini-3.5-flash-lite";
    private static final String API_URL = "https://generativelanguage.googleapis.com/v1beta/models/" + MODEL_NAME + ":generateContent";
    private final HttpClient httpClient;
    private final Gson gson;

    public GeminiPreguntaService() {
        this.httpClient = HttpClient.newBuilder()
                .connectTimeout(Duration.ofSeconds(10))
                .build();
        this.gson = new Gson();
    }

    public List<Pregunta> generarPreguntas(String tema) throws Exception {
        String apiKey = System.getenv("GEMINI_API_KEY");
        if (apiKey == null || apiKey.trim().isEmpty()) {
            throw new IllegalStateException("La variable de entorno GEMINI_API_KEY no está configurada.");
        }

        String prompt = "Genera exactamente 5 preguntas sobre el tema: \"" + tema + "\". " +
                "Devuelve estrictamente un JSON puro (sin bloques de código markdown, sin explicaciones adicionales, solo un arreglo JSON válido). " +
                "Cada elemento del arreglo debe ser un objeto JSON con las siguientes claves exactas:\n" +
                "- \"enunciado\": (String) El texto de la pregunta.\n" +
                "- \"tipo\": (String) Exactamente uno de los siguientes valores: \"TEXTO\", \"NUMERICA\", \"SELECCION_UNICA\", \"SELECCION_MULTIPLE\".\n" +
                "- \"obligatoria\": (boolean) true o false.\n" +
                "- \"opciones\": (Array de Strings) Las opciones de respuesta (debe ser un arreglo con strings para preguntas de opción, o un arreglo vacío [] para preguntas de texto o numéricas).";

        JsonObject requestBodyJson = new JsonObject();
        JsonArray contentsArray = new JsonArray();
        JsonObject contentObj = new JsonObject();
        JsonArray partsArray = new JsonArray();
        JsonObject partObj = new JsonObject();
        partObj.addProperty("text", prompt);
        partsArray.add(partObj);
        contentObj.add("parts", partsArray);
        contentsArray.add(contentObj);
        requestBodyJson.add("contents", contentsArray);

        String requestBodyString = gson.toJson(requestBodyJson);

        HttpRequest request = HttpRequest.newBuilder()
                .uri(URI.create(API_URL))
                .header("Content-Type", "application/json")
                .header("x-goog-api-key", apiKey.trim())
                .POST(HttpRequest.BodyPublishers.ofString(requestBodyString))
                .build();

        HttpResponse<String> response = httpClient.send(request, HttpResponse.BodyHandlers.ofString());

        if (response.statusCode() != 200) {
            throw new RuntimeException("Error en la llamada a la API de Gemini. Código HTTP: " + response.statusCode() + " - " + response.body());
        }

        String responseBody = response.body();
        JsonObject jsonResponse = JsonParser.parseString(responseBody).getAsJsonObject();

        if (!jsonResponse.has("candidates") || jsonResponse.getAsJsonArray("candidates").size() == 0) {
            throw new RuntimeException("La respuesta de la API de Gemini no contiene candidatos.");
        }

        JsonObject candidate = jsonResponse.getAsJsonArray("candidates").get(0).getAsJsonObject();
        JsonObject contentResponse = candidate.getAsJsonObject("content");
        JsonArray partsResponse = contentResponse.getAsJsonArray("parts");
        String textOutput = partsResponse.get(0).getAsJsonObject().get("text").getAsString();

        // Limpiar posibles bloques de código markdown como ```json ... ```
        String cleanedJson = textOutput.trim();
        if (cleanedJson.startsWith("```")) {
            int firstNewline = cleanedJson.indexOf('\n');
            if (firstNewline != -1) {
                cleanedJson = cleanedJson.substring(firstNewline + 1);
            }
            if (cleanedJson.endsWith("```")) {
                cleanedJson = cleanedJson.substring(0, cleanedJson.length() - 3);
            }
            cleanedJson = cleanedJson.trim();
        }

        JsonArray questionsArray = JsonParser.parseString(cleanedJson).getAsJsonArray();
        List<Pregunta> preguntas = new ArrayList<>();

        for (JsonElement element : questionsArray) {
            JsonObject obj = element.getAsJsonObject();
            String enunciado = obj.has("enunciado") ? obj.get("enunciado").getAsString() : "";
            String tipoStr = obj.has("tipo") ? obj.get("tipo").getAsString() : "TEXTO";
            boolean obligatoria = obj.has("obligatoria") && obj.get("obligatoria").getAsBoolean();

            TipoPregunta tipo;
            try {
                tipo = TipoPregunta.valueOf(tipoStr.toUpperCase());
            } catch (IllegalArgumentException e) {
                tipo = TipoPregunta.TEXTO;
            }

            List<String> opciones = new ArrayList<>();
            if (obj.has("opciones") && obj.get("opciones").isJsonArray()) {
                JsonArray opcionesArr = obj.getAsJsonArray("opciones");
                for (JsonElement opt : opcionesArr) {
                    opciones.add(opt.getAsString());
                }
            }

            Pregunta pregunta = new Pregunta(enunciado, tipo, obligatoria, opciones);
            preguntas.add(pregunta);
        }

        return preguntas;
    }
}
