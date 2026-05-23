package ollamalab;

import ollamalab.model.Message;
import ollamalab.model.ModelResponse;
import ollamalab.model.Prompt;

import java.util.List;
import java.util.Scanner;
import java.net.http.HttpClient;
import java.net.http.HttpRequest;
import java.net.http.HttpResponse;
import java.net.URI;

import com.fasterxml.jackson.databind.ObjectMapper;

public class App {
    public static void main(String[] args) {
        System.out.println("Hello, Ollama!");

        Scanner scanner = new Scanner(System.in);

        System.out.print("Enter your prompt: ");
        String userMessage = scanner.nextLine();

        scanner.close();

        Message message = new Message("user", userMessage);
        Prompt prompt = new Prompt("llama2-uncensored:7b",List.of(message));

        ObjectMapper objectMapper = new ObjectMapper();


        try {
            String promptJson = objectMapper.writeValueAsString(prompt);

            HttpClient client = HttpClient.newHttpClient();

            HttpRequest request = HttpRequest.newBuilder()
                    .uri(URI.create("http://localhost:11434/v1/chat/completions"))
                    .header("Content-Type", "application/json")
                    .POST(HttpRequest.BodyPublishers.ofString(promptJson))
                    .build();

            HttpResponse<String> response = client.send(request, HttpResponse.BodyHandlers.ofString());

            ModelResponse modelResponse = objectMapper.readValue(response.body(), ModelResponse.class);

            System.out.println("Response: " + modelResponse.getChoices().getFirst().getMessage().getContent());
        } catch (Exception e) {
            System.err.println("Error sending request: " + e.getMessage());
            e.printStackTrace();
        }


    }
}
