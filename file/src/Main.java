import java.nio.file.*;
import java.io.*;

public class Main {
    public static void main(String[] args) throws IOException {
        Path filePath = Paths.get("file.txt");

        if (!Files.exists(filePath)) {
            throw new NoSuchFileException("Файл не найден");
        }

        String file = Files.readString(filePath);

        int max = 0;
        int length = 0;

        for (int i = 0; i < file.length(); i++) {
            if (file.charAt(i) == 'X') {
                length++;
                if (length > max) {
                    max = length;
                }
            } else {
                length = 0;
            }
        }

        System.out.println(max);
    }
}