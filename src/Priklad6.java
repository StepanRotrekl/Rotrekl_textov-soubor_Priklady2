import java.io.IOException;
import java.nio.file.*;
import java.util.Scanner;
import java.util.ArrayList;
import java.util.List;

public class Priklad6 {
    public static void main(String[] args) throws IOException {

        Scanner scanner = new Scanner(System.in);
        Path path = Paths.get("dlouha_slova.txt");

        List<String> longWords = new ArrayList<>();

        while (true) {
            System.out.print("Zadej slovo: ");
            String input = scanner.nextLine();

            if (input.isEmpty()) {
                break;
            }

            if (input.length() > 5) {
                longWords.add(input);
            }
        }

        Files.write(path, longWords, StandardOpenOption.CREATE);

        System.out.println("Uloženo do souboru.");
    }
}