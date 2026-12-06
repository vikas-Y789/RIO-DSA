import java.nio.file.Path;
import java.util.Scanner;

public class IsItInTheFile {
    public static void main(String[] args) {
        Scanner scanner = new Scanner(System.in);

        System.out.println("Name of the file:");
        String file = scanner.nextLine();

        System.out.println("Search for:");
        String search = scanner.nextLine();

        boolean found = false;

        try (Scanner fileScanner = new Scanner(Path.of(file))) {
            while (fileScanner.hasNextLine()) {
                String line = fileScanner.nextLine();

                if (line.equals(search)) {
                    found = true;
                    break;
                }
            }

            if (found) {
                System.out.println("Found!");
            } else {
                System.out.println("Not found.");
            }

        } catch (Exception e) {
            System.out.println("Reading the file " + file + " failed.");
        }
    }
}