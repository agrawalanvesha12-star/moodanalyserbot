package MACBProject;

import java.time.LocalDateTime;
import java.time.format.DateTimeFormatter;

public class Message {
    private final String userText;
    private final String mood;
    private final LocalDateTime timestamp = LocalDateTime.now();

    public Message(String userText, String mood) {
        this.userText = userText;
        this.mood = mood;
    }

    public String getMood() {
        return mood;
    }

    public String getFormattedMessage() {
        String time = timestamp.format(DateTimeFormatter.ofPattern("HH:mm:ss"));
        return "[" + time + "] You: " + userText + " -> Mood: " + mood;
    }
}
