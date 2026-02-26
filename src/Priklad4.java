import java.io.IOException;
import java.nio.file.*;
import java.util.List;

public class Priklad4 {
    public static void main(String[] args) throws IOException {

        Path path = Paths.get("text.txt");

        String text = "Java je skvely, ahem, urcite, jazyk. Ucime se NIO2! Rok 2025 bude uspesny?";
        Files.writeString(path, text);

        String content = Files.readString(path);

        String[] sentences = content.split("[.!?]");

        for (String sentence : sentences) {
            sentence = sentence.trim();
            if (sentence.isEmpty()) continue;

            int words = sentence.split("\\s+").length;
            int letters = 0;
            int digits = 0;

            for (char c : sentence.toCharArray()) {
                if (Character.isLetter(c)) letters++;
                if (Character.isDigit(c)) digits++;
            }

            System.out.println("Věta: " + sentence);
            System.out.println("Počet slov: " + words);
            System.out.println("Počet písmen: " + letters);
            System.out.println("Počet číslic: " + digits);
            System.out.println();
        }
    }
}