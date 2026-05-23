package ollamalab.model;

import java.util.List;

public class ModelsResponse {
    private List<Model> models;

    public ModelsResponse() {
    }

    public ModelsResponse(List<Model> models) {
        this.models = models;
    }

    public List<Model> getModels() {
        return models;
    }

    public void setModels(List<Model> models) {
        this.models = models;
    }

    @Override
    public String toString() {
        return "ModelsResponse{" +
                "models=" + models +
                '}';
    }
}