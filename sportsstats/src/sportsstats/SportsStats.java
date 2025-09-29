package sportsstats;

/**
 *
 * @author Thabang Mathuloe
 */
public class SportsStats {

    public static void main(String[] args) {

        System.out.println("SA CRICKETER APPLICATION");
        System.out.println("------------------------");

        // Batsmen names
        String[] batsmen = {"Jacques Kallis", "Hashim Amla", "AB de Villiers"};

        // Stadium names
        String[] stadiums = {"Kingsmead", "St Georges", "Wanderers"};

        // Runs scored 
        int[][] runs = {
            {5000, 3800, 4200},  // Kingsmead
            {3500, 3700, 3900},  // St Georges
            {6200, 5000, 5200}   // Wanderers
        };

        // --- Display the data in sentence form ---
        System.out.println("\nRUNS SCORED REPORT");
        System.out.println("------------------------");
        for (int j = 0; j < batsmen.length; j++) {
            for (int i = 0; i < stadiums.length; i++) {
                System.out.println(batsmen[j] + " runs scored at " + stadiums[i] +
                        ": " + runs[i][j]);
            }
            System.out.println(); // blank line after each batsman
        }

        // --- Total runs at each stadium ---
        System.out.println("------------------------");
        System.out.println("TOTAL RUNS AT STADIUMS");
        System.out.println("------------------------");
        int highestStadiumTotal = 0;
        String topStadium = stadiums[0];

        for (int i = 0; i < stadiums.length; i++) {
            int stadiumTotal = 0;
            for (int j = 0; j < batsmen.length; j++) {
                stadiumTotal += runs[i][j];
            }
            System.out.println(stadiums[i] + ": " + stadiumTotal );

            // Track the stadium with the most runs
            if (stadiumTotal > highestStadiumTotal) {
                highestStadiumTotal = stadiumTotal;
                topStadium = stadiums[i];
            }
        }

        // Stadium with most runs scored overall
        System.out.println("\nSTADIUM WITH THE MOST RUNS SCORED");
        System.out.println("Stadium with the most runs: " + topStadium);
        System.out.println("------------------------");
    }
}
