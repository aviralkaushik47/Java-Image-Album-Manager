package part02;

import java.awt.*;
import java.util.concurrent.BlockingQueue;
import java.util.concurrent.LinkedBlockingQueue;
import javax.swing.*;
import javax.swing.text.*;

/**
 * A portable Swing text-and-image console added for the portfolio build.
 * Uses only the JDK; the original course-specific console JAR is not needed.
 */
final class PortfolioConsole {
    private JFrame frame;
    private JTextPane output;
    private JTextField input;
    private final BlockingQueue<String> lines = new LinkedBlockingQueue<>();

    PortfolioConsole(boolean ignored) {
        onEdt(() -> {
            frame = new JFrame("Image Album Manager");
            frame.setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
            frame.setLayout(new BorderLayout(8, 8));
            output = new JTextPane();
            output.setEditable(false);
            input = new JTextField();
            input.addActionListener(e -> {
                String line = input.getText();
                input.setText("");
                append(line + System.lineSeparator());
                lines.offer(line);
            });
            frame.add(new JScrollPane(output), BorderLayout.CENTER);
            frame.add(input, BorderLayout.SOUTH);
            frame.setSize(900, 650);
            frame.setLocationByPlatform(true);
        });
    }

    private static void onEdt(Runnable action) {
        if (SwingUtilities.isEventDispatchThread()) action.run();
        else {
            try { SwingUtilities.invokeAndWait(action); }
            catch (InterruptedException e) {
                Thread.currentThread().interrupt();
                throw new IllegalStateException(e);
            } catch (java.lang.reflect.InvocationTargetException e) {
                throw new IllegalStateException(e.getCause());
            }
        }
    }

    private void append(String text) {
        StyledDocument doc = output.getStyledDocument();
        try {
            doc.insertString(doc.getLength(), text, output.getInputAttributes());
            output.setCaretPosition(doc.getLength());
        } catch (BadLocationException e) { throw new IllegalStateException(e); }
    }

    void print(Object value) { onEdt(() -> append(String.valueOf(value))); }
    void print(ImageIcon value) { onEdt(() -> {
        output.setCaretPosition(output.getDocument().getLength());
        output.insertIcon(value);
    }); }
    void println(Object value) { print(String.valueOf(value) + System.lineSeparator()); }
    void println() { print(System.lineSeparator()); }
    void clear() { onEdt(() -> output.setText("")); }
    void setSize(int width, int height) { onEdt(() -> frame.setSize(width, height)); }
    void setVisible(boolean visible) { onEdt(() -> {
        frame.setVisible(visible);
        if (visible) input.requestFocusInWindow();
    }); }
    void setBgColour(Color c) { onEdt(() -> output.setBackground(c)); }
    void setColour(Color c) { onEdt(() -> output.setForeground(c)); }
    void setFont(Font f) { onEdt(() -> { output.setFont(f); input.setFont(f); }); }
    void close() { onEdt(() -> frame.dispose()); }

    String readLn() {
        try { return lines.take(); }
        catch (InterruptedException e) {
            Thread.currentThread().interrupt();
            throw new IllegalStateException(e);
        }
    }
}
