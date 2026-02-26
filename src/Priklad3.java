import java.io.IOException;
import java.nio.file.*;
import java.util.List;

public class Priklad3 {
    public static void main(String[] args) throws IOException {

        Path path = Paths.get("cisla2.txt");

        List<String> content = List.of("10", "-5", "abc", "20", "7x", "15");
        Files.write(path, content);

        List<String> loaded = Files.readAllLines(path);

        String regex = "-?\\d+";
        int sum = 0;

        for (String line : loaded) {
            if (line.matches(regex)) {
                sum += Integer.parseInt(line);
            } else {
                System.out.println("Chyba: '" + line + "' není číslo!");
            }
        }

        System.out.println("Součet: " + sum);
    }
}
