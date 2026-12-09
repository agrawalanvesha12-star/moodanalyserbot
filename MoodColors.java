package MACBProject;

import java.awt.Color;

public class MoodColors {
    public static Color of(String mood) {
        switch (mood) {
            case "Happy":   return new Color(255, 214, 79);
            case "Sad":     return new Color(126, 170, 230);
            case "Angry":   return new Color(240, 112, 100);
            case "Excited": return new Color(255, 156, 76);
            case "Bored":   return new Color(174, 164, 196);
            default:        return new Color(142, 208, 180);
        }
    }
}
