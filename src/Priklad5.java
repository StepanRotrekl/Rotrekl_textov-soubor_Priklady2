import java.io.IOException;
import java.nio.file.*;

public class Priklad5 {
    public static void main(String[] args) throws IOException {

        Path input = Paths.get("vstup.txt");
        Path output = Paths.get("vystup.txt");

        String text = Files.readString(input);
        int shift = 3;

        StringBuilder encrypted = new StringBuilder();

        for (char c : text.toCharArray()) {
            if (Character.isLetter(c)) {
                char base = Character.isUpperCase(c) ? 'A' : 'a';
                c = (char) ((c - base + shift) % 26 + base);
            }
            encrypted.append(c);
        }

        Files.writeString(output, encrypted.toString());

        System.out.println("Zašifrováno.");
    }
}