package ollamalab.model;

public class Message {
    private String role;
    private String content;

    public Message(String role, String content) {
        this.content = content;
        this.role = role;
    }

    public Message() {
    }

    public void setContent(String content) {
        this.content = content;
    }

    public String getContent() {
        return content;
    }

    public String getRole() {
        return role;
    }

    public void setRole(String role) {
        this.role = role;
    }

    @Override
    public String toString() {
        return "Prompt{" +
                "role='" + role + '\'' +
                ", content='" + content + '\'' +
                '}';
    }

}
