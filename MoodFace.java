package MACBProject;

import java.awt.*;
import javax.swing.JPanel;

public class MoodFace extends JPanel {
    private String mood = "Neutral";

    public MoodFace() {
        setPreferredSize(new Dimension(420, 140));
    }

    public void setMood(String mood) {
        this.mood = mood;
        setBackground(MoodColors.of(mood).brighter());
        repaint();
    }

    @Override
    protected void paintComponent(Graphics g) {
        super.paintComponent(g);
        Graphics2D g2 = (Graphics2D) g.create();
        g2.setRenderingHint(RenderingHints.KEY_ANTIALIASING, RenderingHints.VALUE_ANTIALIAS_ON);
        int x = getWidth() / 2 - 50, y = 10;

        g2.setColor(MoodColors.of(mood));
        g2.fillOval(x, y, 100, 100);
        g2.setColor(new Color(40, 35, 55));
        g2.setStroke(new BasicStroke(4, BasicStroke.CAP_ROUND, BasicStroke.JOIN_ROUND));

        // Eyes
        if (mood.equals("Bored")) {
            g2.drawLine(x + 25, y + 38, x + 40, y + 38);
            g2.drawLine(x + 60, y + 38, x + 75, y + 38);
        } else {
            g2.fillOval(x + 28, y + 32, 11, 13);
            g2.fillOval(x + 61, y + 32, 11, 13);
        }
        if (mood.equals("Angry")) {
            g2.drawLine(x + 22, y + 20, x + 42, y + 30);
            g2.drawLine(x + 78, y + 20, x + 58, y + 30);
        }

        // Mouth
        if (mood.equals("Happy")) {
            g2.drawArc(x + 25, y + 40, 50, 40, 200, 140);
        } else if (mood.equals("Sad") || mood.equals("Angry")) {
            g2.drawArc(x + 28, y + 66, 44, 30, 20, 140);
        } else if (mood.equals("Excited")) {
            g2.fillArc(x + 28, y + 42, 44, 42, 180, 180);
        } else {
            g2.drawLine(x + 33, y + 72, x + 67, y + 72);
        }

        g2.setFont(new Font("SansSerif", Font.BOLD, 15));
        int width = g2.getFontMetrics().stringWidth(mood);
        g2.drawString(mood, (getWidth() - width) / 2, 130);
        g2.dispose();
    }
}
