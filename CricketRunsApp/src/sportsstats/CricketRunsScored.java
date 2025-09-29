package sportsstats;

public class CricketRunsScored extends Cricket {

    // Constructor
    public CricketRunsScored(String batsmanName, String stadiumName, int runsScored) {
        super(batsmanName, stadiumName, runsScored);
    }

    // Implement abstract printReport
    @Override
    public void printReport() {
        System.out.println("==========================================");
        System.out.println("Batsman: " + getBatsman());
        System.out.println("Stadium: " + getStadium());
        System.out.println("Total Runs Scored: " + getRunsScored());
        System.out.println("==========================================");
    }
}
