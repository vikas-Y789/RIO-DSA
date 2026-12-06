import java.util.Scanner;

public class LiquidContainers {

    public static void main(String[] args) {
        Scanner scan = new Scanner(System.in);

        int first = 0;
        int second = 0;

        while (true) {
            System.out.println("First: " + first + "/100");
            System.out.println("Second: " + second + "/100");

            String input = scan.nextLine();

            if (input.equals("quit")) {
                break;
            }

            String[] parts = input.split(" ");
            String command = parts[0];
            int amount = Integer.valueOf(parts[1]);

            // Add liquid to the first container
            if (command.equals("add")) {
                if (amount > 0) {
                    first = first + amount;

                    if (first > 100) {
                        first = 100;
                    }
                }
            }

            // Move liquid from first to second
            if (command.equals("move")) {
                if (amount > 0) {
                    int moved = Math.min(amount, first);
                    int space = 100 - second;

                    if (moved > space) {
                        moved = space;
                    }

                    first = first - moved;
                    second = second + moved;
                }
            }

            // Remove liquid from second container
            if (command.equals("remove")) {
                if (amount > 0) {
                    second = second - amount;

                    if (second < 0) {
                        second = 0;
                    }
                }
            }
        }
    }
}