import java.util.ArrayList;
import java.util.Scanner;

public class AverageOfAList {

    public static void main(String[] args) {
        Scanner scanner = new Scanner(System.in);
        ArrayList<Integer> list = new ArrayList<>();

        while (true) {
            int number = Integer.parseInt(scanner.nextLine());

            if (number == -1) {
                break;
            }

            list.add(number);
        }

        int sum = 0;

        for (int number : list) {
            sum += number;
        }

        double average = (double) sum / list.size();

        System.out.println("Average: " + average);
    }
}