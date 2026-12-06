
import java.util.Scanner;

public class UserInterface {

    private GradeRegister register;
    private Scanner scanner;

    public UserInterface(GradeRegister register, Scanner scanner) {
        this.register = register;
        this.scanner = scanner;
    }

    public void start() {
        while (true) {
            System.out.print("Points: ");
            String input = scanner.nextLine();

            if (input.equals("")) {
                break;
            }

            int points = Integer.valueOf(input);
            register.addGradeBasedOnPoints(points);
        }

        System.out.println("");
        printGradeDistribution();

        System.out.println("The average of points: " + register.averageOfPoints());
        System.out.println("The average of grades: " + register.averageOfGrades());
    }

    private void printGradeDistribution() {
        int grade = 5;

        while (grade >= 0) {
            int stars = register.numberOfGrades(grade);

            System.out.print(grade + ": ");
            printStars(stars);
            System.out.println();

            grade--;
        }
    }

    private void printStars(int stars) {
        for (int i = 0; i < stars; i++) {
            System.out.print("*");
        }
    }
}
