import java.nio.file.Path;
import java.util.ArrayList;
import java.util.Scanner;

public class SportStatistics {

    public static void main(String[] args) {
        Scanner scanner = new Scanner(System.in);
        ArrayList<String> games = new ArrayList<>();

        System.out.println("File:");
        String file = scanner.nextLine();

        try (Scanner fileScanner = new Scanner(Path.of(file))) {
            while (fileScanner.hasNextLine()) {
                games.add(fileScanner.nextLine());
            }
        } catch (Exception e) {
            System.out.println("Error reading file.");
            return;
        }

        System.out.println("Team:");
        String team = scanner.nextLine();

        int gamesPlayed = 0;
        int wins = 0;
        int losses = 0;

        for (String game : games) {
            String[] parts = game.split(",");

            String homeTeam = parts[0];
            String visitingTeam = parts[1];

            int homePoints = Integer.parseInt(parts[2]);
            int visitingPoints = Integer.parseInt(parts[3]);

            if (homeTeam.equals(team) || visitingTeam.equals(team)) {
                gamesPlayed++;

                if (homeTeam.equals(team)) {
                    if (homePoints > visitingPoints) {
                        wins++;
                    } else {
                        losses++;
                    }
                } else {
                    if (visitingPoints > homePoints) {
                        wins++;
                    } else {
                        losses++;
                    }
                }
            }
        }

        System.out.println("Games: " + gamesPlayed);
        System.out.println("Wins: " + wins);
        System.out.println("Losses: " + losses);
    }
}