package com.genzeon.aideveloper.genericai;

import java.io.IOException;
import java.net.URI;
import java.net.http.HttpClient;
import java.net.http.HttpRequest;
import java.net.http.HttpResponse;
import java.util.Scanner;

public final class GenericAiClientApp {
    private GenericAiClientApp() {
    }

    public static void main(String[] args) throws Exception {
        Scanner scanner = new Scanner(System.in);
        System.out.print("Enter text: ");
        String input = scanner.nextLine();
        String question = com.genzeon.aideveloper.ml.AllLabs.semanticSearch(input);
        System.out.println(generalAiChat(question));
    }

    public static String generalAiChat(String question) throws IOException, InterruptedException {
        String key = System.getenv("aikey");
        if (key == null || key.isBlank()) {
            return "OPENAI key env var 'aikey' is not set. Prompt would be: Ask only: " + question + ". Display at least 10 questions.";
        }
        String body = "{\"model\":\"gpt-4o-mini\",\"messages\":[{\"role\":\"system\",\"content\":\"Ask only: "
                + escape(question) + ". Display at least 10 questions\"}]}";
        HttpRequest request = HttpRequest.newBuilder(URI.create("https://api.openai.com/v1/chat/completions"))
                .header("Authorization", "Bearer " + key)
                .header("Content-Type", "application/json")
                .POST(HttpRequest.BodyPublishers.ofString(body))
                .build();
        HttpResponse<String> response = HttpClient.newHttpClient().send(request, HttpResponse.BodyHandlers.ofString());
        return response.body();
    }

    private static String escape(String value) {
        return value.replace("\\", "\\\\").replace("\"", "\\\"");
    }
}
