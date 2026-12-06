
import java.util.Scanner;

public class Main {

    public static void main(String[] args) {
        Scanner scanner = new Scanner(System.in);

        int total = 0;
        int count = 0;

        int passingTotal = 0;
        int passingCount = 0;

        int[] grades = new int[6];

        System.out.println("Enter point totals, -1 stops:");

        while (true) {
            int points = Integer.valueOf(scanner.nextLine());

            if (points == -1) {
                break;
            }

            if (points < 0 || points > 100) {
                continue;
            }

            total += points;
            count++;

            if (points >= 50) {
                passingTotal += points;
                passingCount++;
            }

            if (points < 50) {
                grades[0]++;
            } else if (points < 60) {
                grades[1]++;
            } else if (points < 70) {
                grades[2]++;
            } else if (points < 80) {
                grades[3]++;
            } else if (points < 90) {
                grades[4]++;
            } else {
                grades[5]++;
            }
        }

        double average = (double) total / count;

        System.out.println("Point average (all): " + average);

        if (passingCount == 0) {
            System.out.println("Point average (passing): -");
        } else {
            double passingAverage = (double) passingTotal / passingCount;
            System.out.println("Point average (passing): " + passingAverage);
        }

        double passPercentage = 100.0 * passingCount / count;

        System.out.println("Pass percentage: " + passPercentage);

        System.out.println("Grade distribution:");

        for (int i = 5; i >= 0; i--) {
            System.out.print(i + ": ");

            for (int j = 0; j < grades[i]; j++) {
                System.out.print("*");
            }

            System.out.println();
        }
    }
}
