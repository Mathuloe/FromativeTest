package sportsstats;

import java.util.Scanner;

public class RunApplication {
    public static void main(String[] args) {
        try (Scanner input = new Scanner(System.in)) {
            System.out.println("=== CRICKET RUNS APPLICATION ===");
            System.out.print("Enter the batsman's name: ");
            String batsmanName = input.nextLine();
            
            System.out.print("Enter the stadium name: ");
            String stadiumName = input.nextLine();
            
            System.out.print("Enter the total runs scored: ");
            int runsScored = input.nextInt();
            
            // Instantiate CricketRunsScored
            CricketRunsScored crs = new CricketRunsScored(batsmanName, stadiumName, runsScored);
            
            // Print the report
            crs.printReport();
        }
    }
}
