import java.util.Scanner;

public class IndexWasNotFound {

    public static void main(String[] args) {
        Scanner scanner = new Scanner(System.in);

        int[] numbers = {-1, 6, 9, 8, 3, 0, 12, 7};

        System.out.print("Search for? ");
        int number = Integer.parseInt(scanner.nextLine());

        int index = -1;

        for (int i = 0; i < numbers.length; i++) {
            if (numbers[i] == number) {
                index = i;
                break;
            }
        }

        if (index != -1) {
            System.out.println(number + " is at index " + index + ".");
        } else {
            System.out.println(number + " was not found.");
        }
    }
}