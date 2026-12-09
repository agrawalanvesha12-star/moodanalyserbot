package MACBProject;

import java.awt.*;
import javax.swing.*;

public class ChatFrame extends JFrame {
    private final ChatBot bot;
    private final MoodFace face = new MoodFace();
    private final JPanel chat = new JPanel();
    private final JScrollPane scroll;
    private final JTextField input = new JTextField();

    public ChatFrame(ChatBot bot) {
        super("MoodBot");
        this.bot = bot;

        chat.setLayout(new BoxLayout(chat, BoxLayout.Y_AXIS));
        chat.setBackground(Color.WHITE);
        JPanel holder = new JPanel(new BorderLayout());
        holder.setBackground(Color.WHITE);
        holder.add(chat, BorderLayout.NORTH);
        scroll = new JScrollPane(holder);
        scroll.setHorizontalScrollBarPolicy(ScrollPaneConstants.HORIZONTAL_SCROLLBAR_NEVER);

        JButton send = new JButton("Send");
        JButton summary = new JButton("Summary");
        send.addActionListener(e -> sendMessage());
        input.addActionListener(e -> sendMessage()); // Enter key
        summary.addActionListener(e -> showSummary());

        JPanel buttons = new JPanel(new GridLayout(1, 2, 5, 0));
        buttons.add(send);
        buttons.add(summary);
        JPanel bottom = new JPanel(new BorderLayout(8, 0));
        bottom.setBorder(BorderFactory.createEmptyBorder(8, 8, 8, 8));
        bottom.add(input, BorderLayout.CENTER);
        bottom.add(buttons, BorderLayout.EAST);

        add(face, BorderLayout.NORTH);
        add(scroll, BorderLayout.CENTER);
        add(bottom, BorderLayout.SOUTH);

        face.setMood("Neutral");
        addBubble("Welcome to MoodBot! How are you feeling?", false, new Color(235, 235, 240));

        setSize(440, 600);
        setLocationRelativeTo(null);
        setDefaultCloseOperation(EXIT_ON_CLOSE);
    }

    private void sendMessage() {
        String text = input.getText().trim();
        if (text.isEmpty()) {
            return;
        }
        input.setText("");
        if (text.equalsIgnoreCase("exit")) {
            showSummary();
            dispose();
            return;
        }
        String reply = bot.receiveMessage(text);
        String mood = bot.getLastMood();
        addBubble(text, true, MoodColors.of(mood));
        face.setMood(mood);

        // Short pause so the bot feels like it is typing
        Timer timer = new Timer(500, e -> addBubble(reply, false, new Color(235, 235, 240)));
        timer.setRepeats(false);
        timer.start();
    }

    private void addBubble(String text, boolean fromUser, Color color) {
        String safe = text.replace("&", "&amp;").replace("<", "&lt;").replace(">", "&gt;");
        String style = text.length() > 35 ? " style='width:200px'" : "";
        JLabel bubble = new JLabel("<html><body" + style + ">" + safe + "</body></html>") {
            @Override
            protected void paintComponent(Graphics g) {
                g.setColor(color);
                g.fillRoundRect(0, 0, getWidth(), getHeight(), 20, 20);
                super.paintComponent(g);
            }
        };
        bubble.setBorder(BorderFactory.createEmptyBorder(8, 12, 8, 12));

        JPanel row = new JPanel(new FlowLayout(fromUser ? FlowLayout.RIGHT : FlowLayout.LEFT));
        row.setOpaque(false);
        row.add(bubble);
        chat.add(row);
        chat.revalidate();
        chat.repaint();

        // Scroll to the newest message
        SwingUtilities.invokeLater(() -> {
            JScrollBar bar = scroll.getVerticalScrollBar();
            bar.setValue(bar.getMaximum());
        });
    }

    private void showSummary() {
        JTextArea log = new JTextArea(bot.showHistory(), 8, 35);
        log.setEditable(false);
        JPanel panel = new JPanel(new BorderLayout(0, 8));
        panel.add(new MoodChart(bot.getMoodCount()), BorderLayout.CENTER);
        panel.add(new JScrollPane(log), BorderLayout.SOUTH);
        JOptionPane.showMessageDialog(this, panel, "Chat summary", JOptionPane.PLAIN_MESSAGE);
    }
}
