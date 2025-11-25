package Message;

import java.time.LocalDateTime;

public class Message {
    private int id;
    private int userId;
    private String text;
    private LocalDateTime timestamp;

    // Konstruktor för nya meddelanden (utan id)
    public Message(int userId, String text, LocalDateTime timestamp) {
        this.userId = userId;
        this.text = text;
        this.timestamp = timestamp;
    }

    // Konstruktor för meddelanden från databasen (med id och timestamp)
    public Message(int id, int userId, String text, LocalDateTime timestamp) {
        this.id = id;
        this.userId = userId;
        this.text = text;
        this.timestamp = timestamp;
    }

    public Message() {

    }


    public int getUserId() {
        return userId;
    }

    public String getText() {
        return text;
    }

    public LocalDateTime getTimestamp() {
        return timestamp;
    }

    public void setId(int id) {
        this.id = id;
    }

    public void setUserId(int userId) {
        this.userId = userId;
    }

    public void setText(String text) {
        this.text = text;
    }

    public void setTimestamp(LocalDateTime timestamp) {
        this.timestamp = timestamp;
    }
}


