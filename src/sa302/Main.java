package sa302;

import sa302.ui.screens.MainMenuScreen;

import javax.swing.SwingUtilities;

public class Main {
    public static void main(String[] args) {
        SwingUtilities.invokeLater(() -> new MainMenuScreen().setVisible(true));
    }
}
