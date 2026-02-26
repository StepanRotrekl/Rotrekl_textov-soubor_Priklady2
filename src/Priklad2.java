import java.io.IOException;
import java.nio.file.*;
import java.util.List;

public class Priklad2 {
    public static void main(String[] args) throws IOException {

        Path path = Paths.get("cisla.txt");

        List<String> numbers = List.of("10", "-5", "20", "7");
        Files.write(path, numbers);

        List<String> loaded = Files.readAllLines(path);

        int sum = 0;
        StringBuilder sb = new StringBuilder();

        for (int i = 0; i < loaded.size(); i++) {
            int number = Integer.parseInt(loaded.get(i));
            sum += number;

            sb.append(number);
            if (i < loaded.size() - 1) {
                sb.append(" + ");
            }
        }

        sb.append(" = ").append(sum);
        System.out.println(sb);
    }
}