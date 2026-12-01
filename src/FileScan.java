import javax.swing.JFileChooser;
import java.io.BufferedReader;
import java.io.File;
import java.io.IOException;
import java.nio.charset.StandardCharsets;
import java.nio.file.Files;
import java.nio.file.Path;
import java.nio.file.Paths;

public class FileScan {

    public static void main(String[] args) {
        Path targetPath = null;

        if (args.length > 0) {
            // Command-line argument provided: scan file in current/specified path
            targetPath = Paths.get(args[0]);
            if (!Files.exists(targetPath) || Files.isDirectory(targetPath)) {
                System.err.println("Error: File not found or is a directory -> " + targetPath.toAbsolutePath());
                System.exit(1);
            }
        } else {
            // No command-line argument: open JFileChooser interactively
            JFileChooser chooser = new JFileChooser(new File("."));
            chooser.setDialogTitle("Select a Text File to Scan");
            int result = chooser.showOpenDialog(null);

            if (result == JFileChooser.APPROVE_OPTION && chooser.getSelectedFile() != null) {
                targetPath = chooser.getSelectedFile().toPath();
            } else {
                System.out.println("No file selected. Exiting.");
                return;
            }
        }

        scanFile(targetPath);
    }

    private static void scanFile(Path filePath) {
        long lineCount = 0;
        long wordCount = 0;
        long charCount = 0;

        try (BufferedReader reader = Files.newBufferedReader(filePath, StandardCharsets.UTF_8)) {
            String line;
            while ((line = reader.readLine()) != null) {
                lineCount++;
                charCount += line.length();

                String trimmed = line.trim();
                if (!trimmed.isEmpty()) {
                    String[] words = trimmed.split("\\s+");
                    wordCount += words.length;
                }
            }

            System.out.println("File Scanned : " + filePath.getFileName());
            System.out.println("Lines        : " + lineCount);
            System.out.println("Words        : " + wordCount);
            System.out.println("Characters   : " + charCount);
        } catch (IOException e) {
            System.err.println("Error reading file: " + e.getMessage());
        }
    }
}
