import java.nio.file.Path;
import java.util.Scanner;

public class RecordsFromAFile {
    public static void main(String[] args) {
        Scanner scanner = new Scanner(System.in);

        System.out.println("Name of the file:");
        String fileName = scanner.nextLine();

        try (Scanner fileScanner = new Scanner(Path.of(fileName))) {
            while (fileScanner.hasNextLine()) {
                String line = fileScanner.nextLine();

                String[] parts = line.split(",");

                String name = parts[0];
                int age = Integer.valueOf(parts[1]);

                String year = age == 1 ? "year" : "years";

                System.out.println(name + ", age: " + age + " " + year);
            }
        } catch (Exception e) {
            System.out.println("Error reading file.");
        }
    }
}