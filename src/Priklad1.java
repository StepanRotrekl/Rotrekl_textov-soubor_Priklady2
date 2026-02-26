import java.io.IOException;
import java.nio.file.*;
import java.util.List;

public class Priklad1 {
    public static void main(String[] args) throws IOException {

        Path path = Paths.get("slova.txt");


        List<String> words = List.of("Java", "Programovani", "NIO", "Soubor", "Text");
        Files.write(path, words);


        List<String> loadedWords = Files.readAllLines(path);

        int count = 0;
        int totalLength = 0;

        System.out.println("Slova v souboru:");
        for (String word : loadedWords) {
            System.out.println(word);
            count++;
            totalLength += word.length();
        }

        double average = (double) totalLength / count;

        System.out.println("Počet slov: " + count);
        System.out.println("Průměrná délka: " + average);
    }
}