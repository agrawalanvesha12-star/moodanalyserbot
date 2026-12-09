package MACBProject;

import java.awt.*;
import java.util.Map;
import javax.swing.JPanel;

public class MoodChart extends JPanel {
    private final Map<String, Integer> counts;

    public MoodChart(Map<String, Integer> counts) {
        this.counts = counts;
        setPreferredSize(new Dimension(420, 220));
    }

    @Override
    protected void paintComponent(Graphics g) {
        super.paintComponent(g);
        int max = 1;
        for (int c : counts.values()) {
            max = Math.max(max, c);
        }
        int y = 15;
        for (Map.Entry<String, Integer> e : counts.entrySet()) {
            int width = e.getValue() * 270 / max;
            g.setColor(Color.DARK_GRAY);
            g.drawString(e.getKey(), 10, y + 17);
            g.setColor(MoodColors.of(e.getKey()));
            g.fillRoundRect(80, y, width, 24, 10, 10);
            g.setColor(Color.DARK_GRAY);
            g.drawString(String.valueOf(e.getValue()), 88 + width, y + 17);
            y += 34;
        }
    }
}
