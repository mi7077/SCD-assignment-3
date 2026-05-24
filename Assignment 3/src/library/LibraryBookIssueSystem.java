package library;

import javax.swing.SwingUtilities;
import javax.swing.UIManager;
import library.ui.LibraryIssueFrame;

public class LibraryBookIssueSystem {

    public static void main(String[] args) {
        SwingUtilities.invokeLater(new Runnable() {
            @Override
            public void run() {
                applyLookAndFeel();
                new LibraryIssueFrame().setVisible(true);
            }
        });
    }

    private static void applyLookAndFeel() {
        try {
            UIManager.setLookAndFeel(UIManager.getSystemLookAndFeelClassName());
        } catch (Exception ignored) {
        }
    }
}
