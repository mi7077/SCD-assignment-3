package library.util;

import java.awt.Dimension;
import java.awt.Graphics2D;
import java.awt.RenderingHints;
import java.awt.image.BufferedImage;
import java.io.File;
import java.io.IOException;
import javax.imageio.ImageIO;
import javax.swing.JComponent;
import javax.swing.SwingUtilities;
import library.ui.LibraryIssueFrame;

public class GuiScreenshotGenerator {

    public static void main(String[] args) throws Exception {
        SwingUtilities.invokeAndWait(new Runnable() {
            @Override
            public void run() {
                try {
                    createScreenshot();
                } catch (IOException exception) {
                    throw new RuntimeException(exception);
                }
            }
        });
    }

    private static void createScreenshot() throws IOException {
        LibraryIssueFrame frame = new LibraryIssueFrame();
        JComponent content = (JComponent) frame.getContentPane();
        Dimension size = frame.getPreferredSize();

        content.setSize(size);
        content.doLayout();

        BufferedImage image = new BufferedImage(size.width, size.height, BufferedImage.TYPE_INT_ARGB);
        Graphics2D graphics2D = image.createGraphics();
        graphics2D.setRenderingHint(RenderingHints.KEY_ANTIALIASING, RenderingHints.VALUE_ANTIALIAS_ON);
        content.printAll(graphics2D);
        graphics2D.dispose();

        ImageIO.write(image, "png", new File("assets/library-book-issue-system.png"));
        frame.dispose();
    }
}
