package MACBProject;

import java.util.ArrayList;
import java.util.HashMap;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.Map;
import java.util.Random;

public class ChatBot {
    private final List<Message> history = new ArrayList<>();
    private final Map<String, String[]> responses = new HashMap<>();
    private final Random random = new Random();

    public ChatBot() {
        responses.put("Happy", new String[]{"That's wonderful!", "I'm glad to hear that!", "Yay! Keep smiling!"});
        responses.put("Sad", new String[]{"I'm here if you need to talk.", "It's okay to feel sad sometimes.", "Sending you a virtual hug."});
        responses.put("Angry", new String[]{"Take a deep breath.", "Maybe step away for a bit?", "I'm here if you need to vent."});
        responses.put("Excited", new String[]{"That sounds thrilling!", "Wow, exciting news!", "Tell me more!"});
        responses.put("Neutral", new String[]{"Hmm, tell me more.", "Got it.", "Interesting. Go on..."});
        responses.put("Bored", new String[]{"Want to play a game?", "Try learning something new today!", "Boredom is temporary - do something creative!"});
    }

    public String receiveMessage(String userInput) {
        String mood = MoodAnalyser.analyze(userInput);
        history.add(new Message(userInput, mood));
        String[] replies = responses.getOrDefault(mood, responses.get("Neutral"));
        return replies[random.nextInt(replies.length)];
    }

    public String getLastMood() {
        return history.isEmpty() ? "Neutral" : history.get(history.size() - 1).getMood();
    }

    public Map<String, Integer> getMoodCount() {
        Map<String, Integer> count = new LinkedHashMap<>();
        for (Message msg : history) {
            count.merge(msg.getMood(), 1, Integer::sum);
        }
        return count;
    }

    public String showHistory() {
        StringBuilder text = new StringBuilder();
        for (Message msg : history) {
            text.append(msg.getFormattedMessage()).append('\n');
        }
        return text.length() == 0 ? "No messages yet." : text.toString();
    }
}
