package MACBProject;

import javax.swing.SwingUtilities;

public class Main {
    public static void main(String[] args) {
        SwingUtilities.invokeLater(() -> new ChatFrame(new ChatBot()).setVisible(true));
    }
}
