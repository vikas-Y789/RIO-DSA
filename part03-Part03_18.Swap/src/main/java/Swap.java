import java.util.Scanner;

public class Swap {

    public static void main(String[] args) {
        Scanner scanner = new Scanner(System.in);

        int[] numbers = {1, 3, 5, 7, 9};

        for (int number : numbers) {
            System.out.println(number);
        }

        System.out.println();
        System.out.println("Give two indices to swap:");

        int first = Integer.parseInt(scanner.nextLine());
        int second = Integer.parseInt(scanner.nextLine());

        int temp = numbers[first];
        numbers[first] = numbers[second];
        numbers[second] = temp;

        System.out.println();

        for (int number : numbers) {
            System.out.println(number);
        }
    }
}