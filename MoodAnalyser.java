package MACBProject;

import java.util.HashMap;
import java.util.Map;

public class MoodAnalyser {
    private static final Map<String, String> moodMap = new HashMap<>();

    static {
        add("Happy", "happy", "great", "love", "good", "awesome");
        add("Sad", "sad", "depressed", "unhappy", "lonely", "crying");
        add("Angry", "angry", "hate", "mad", "annoyed", "furious");
        add("Excited", "excited", "thrilled", "amazing", "wow");
        add("Bored", "bored", "boring", "dull");
    }

    private static void add(String mood, String... words) {
        for (String word : words) {
            moodMap.put(word, mood);
        }
    }

    // Matches whole words (so "made" is not "mad"); the first mood word wins.
    public static String analyze(String input) {
        for (String word : input.toLowerCase().split("\\W+")) {
            if (moodMap.containsKey(word)) {
                return moodMap.get(word);
            }
        }
        return "Neutral";
    }
}
