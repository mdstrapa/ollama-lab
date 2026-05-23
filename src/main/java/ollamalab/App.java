package ollamalab;

import ollamalab.model.Message;
import ollamalab.model.Model;
import ollamalab.model.ModelResponse;
import ollamalab.model.Prompt;

import java.io.IOException;
import java.sql.SQLOutput;
import java.util.List;
import java.util.Scanner;
import java.net.http.HttpClient;
import java.net.http.HttpRequest;
import java.net.http.HttpResponse;
import java.net.URI;

import com.fasterxml.jackson.databind.ObjectMapper;
import ollamalab.repository.ModelRepository;

public class App {
    public static void main(String[] args) {
        System.out.println("Welcome to my Ollama Lab!");
        System.out.println();

        Scanner scanner = new Scanner(System.in);

        System.out.println("These are the available MODELS:");
        System.out.println();

        List<Model> models = null;
        try {
            models = ModelRepository.getModels();
        } catch (IOException e) {
            throw new RuntimeException(e);
        } catch (InterruptedException e) {
            throw new RuntimeException(e);
        }
        if(models == null){
            System.out.println("Failed to retrieve models. Exiting.");
            return;
        }

        int c = 1;
        for (Model model : models) {
            System.out.println(c + " - " + model.getName());
            c++;
        }

        System.out.println();
        System.out.print("Select the model you want to use:");
        int selectedModel = Integer.parseInt(scanner.nextLine());

        System.out.print("Enter your prompt: ");
        String userMessage = scanner.nextLine();

        scanner.close();

        Message message = new Message("user", userMessage);
        Prompt prompt = new Prompt(models.get(selectedModel - 1).getName(),List.of(message));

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

            System.out.println(modelResponse.getChoices().getFirst().getMessage().getContent());
        } catch (Exception e) {
            System.err.println("Error sending request: " + e.getMessage());
            e.printStackTrace();
        }

    }
}
