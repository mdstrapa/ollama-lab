package ollamalab.repository;

import com.fasterxml.jackson.databind.ObjectMapper;
import ollamalab.model.Model;
import ollamalab.model.ModelsResponse;

import java.io.IOException;
import java.net.URI;
import java.net.http.HttpClient;
import java.net.http.HttpRequest;
import java.net.http.HttpResponse;
import java.util.List;

public class ModelRepository {
    public static List<Model> getModels() throws IOException, InterruptedException {

        HttpClient client = HttpClient.newHttpClient();

        HttpRequest request = HttpRequest.newBuilder()
                .uri(URI.create("http://localhost:11434/api/tags"))
                .GET()
                .build();

        HttpResponse<String> response = client.send(
                request,
                HttpResponse.BodyHandlers.ofString()
        );

        ObjectMapper objectMapper = new ObjectMapper();

        ModelsResponse modelsResponse = objectMapper.readValue(
                response.body(),
                ModelsResponse.class
        );

        return modelsResponse.getModels();
    }
}
