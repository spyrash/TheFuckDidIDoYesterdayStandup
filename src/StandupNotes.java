import javax.swing.*;
import java.awt.*;
import java.awt.event.*;
import java.io.*;

public class StandupNotes {
    private static final String FILE_NAME = "standup.txt"; //change for different file

    public StandupNotes(String[] args) {
        SwingUtilities.invokeLater(() -> {
            JFrame frame = new JFrame("The fuck did I do yesterday?");
            JTextArea textArea = new JTextArea(20, 50);

            // if the file exist, load it
            try (BufferedReader reader = new BufferedReader(new FileReader(FILE_NAME))) {
                textArea.read(reader, null);
            } catch (IOException ignored) {}

            JScrollPane scrollPane = new JScrollPane(textArea);
            frame.add(scrollPane, BorderLayout.CENTER);

            frame.setDefaultCloseOperation(JFrame.DO_NOTHING_ON_CLOSE);
            frame.addWindowListener(new WindowAdapter() {
                @Override
                public void windowClosing(WindowEvent e) {
                    // Save the file
                    try (BufferedWriter writer = new BufferedWriter(new FileWriter(FILE_NAME))) {
                        textArea.write(writer);
                    } catch (IOException ex) {
                        ex.printStackTrace();
                    }
                    System.exit(0);
                }
            });
            Runtime.getRuntime().addShutdownHook(new Thread(() -> {
                save(textArea);
            }));
            frame.pack();
            frame.setLocationRelativeTo(null);
            frame.setVisible(true);
        });
    }

    private void save(JTextArea textArea) {
        try (BufferedWriter writer = new BufferedWriter(new FileWriter(FILE_NAME))) {
            textArea.write(writer);
        } catch (IOException ex) {
            ex.printStackTrace();
        }
    }
}
