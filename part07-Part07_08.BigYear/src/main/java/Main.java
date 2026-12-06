
import java.util.Scanner;

public class Main {

    public static void main(String[] args) {

        Scanner scanner = new Scanner(System.in);
        BirdDatabase database = new BirdDatabase();

        while (true) {
            System.out.print("? ");
            String command = scanner.nextLine();

            if (command.equals("Quit")) {
                break;
            }

            if (command.equals("Add")) {
                System.out.print("Name: ");
                String name = scanner.nextLine();

                System.out.print("Name in Latin: ");
                String latinName = scanner.nextLine();

                database.add(new Bird(name, latinName));
            }

            else if (command.equals("Observation")) {
                System.out.print("Bird? ");
                String name = scanner.nextLine();

                if (database.getBird(name) == null) {
                    System.out.println("Not a bird!");
                } else {
                    database.observation(name);
                }
            }

            else if (command.equals("All")) {
                database.printAll();
            }

            else if (command.equals("One")) {
                System.out.print("Bird? ");
                String name = scanner.nextLine();

                Bird bird = database.getBird(name);

                if (bird == null) {
                    System.out.println("Not a bird!");
                } else {
                    System.out.println(bird.toString());
                }
            }
        }
    }
}
