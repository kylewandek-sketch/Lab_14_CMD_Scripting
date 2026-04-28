import javax.swing.JFileChooser;
import java.io.File;
import java.io.FileNotFoundException;
import java.util.Scanner;

public class FileScan {
    public static void main(String[] args) {
        File file;

        if (args.length > 0) {
            file = new File(args[0]);
            if (!file.exists()) {
                System.out.println("File not found: " + args[0]);
                return;
            }
            System.out.println("Scanning file from cmd line arg: " + file.getName());
        } else {
            JFileChooser chooser = new JFileChooser(".");
            int result = chooser.showOpenDialog(null);
            if (result != JFileChooser.APPROVE_OPTION) {
                System.out.println("No file selected. Exiting.");
                return;
            }
            file = chooser.getSelectedFile();
            System.out.println("Scanning file from JFileChooser: " + file.getName());
        }

        scanFile(file);
    }

    public static void scanFile(File file) {
        int chars = 0;
        int words = 0;
        int lines = 0;

        try {
            Scanner scanner = new Scanner(file);
            while (scanner.hasNextLine()) {
                String line = scanner.nextLine();
                lines++;
                chars += line.length();

                String trimmed = line.trim();
                if (!trimmed.isEmpty()) {
                    String[] tokens = trimmed.split("\\s+");
                    words += tokens.length;
                }
            }
            scanner.close();
        } catch (FileNotFoundException e) {
            System.out.println("Error reading file: " + e.getMessage());
            return;
        }

        System.out.println("Characters: " + chars);
        System.out.println("Words: " + words);
        System.out.println("Lines: " + lines);
    }
}
