package ollamalab.model;

import java.util.List;

public class Prompt {
    private String model;
    private List<Message> messages;

    public Prompt(String model, List<Message> messages) {
        this.model = model;
        this.messages = messages;
    }

    public String getModel() {
        return model;
    }

    public void setModel(String model) {
        this.model = model;
    }

    public List<Message> getMessages() {
        return messages;
    }

    public void setMessages(List<Message> messages) {
        this.messages = messages;
    }

    @Override
    public String toString() {
        return "Prompt [model=" + model + ", messages=" + messages + "]";
    }
}
