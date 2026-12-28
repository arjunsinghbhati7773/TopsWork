public class ScoreCard {
    public static void main(String[] args) {
        String[] batter = {"Arjun", "Rahul", "Rohit","Virat", "Hardik", "Dhoni"};
        int[] runs = {45, 32, 58, 12, 25, 40};
        int totalRuns = 0;
        for (int score : runs) 
        {
            totalRuns = totalRuns + score;
        }
        System.out.println("Total Runs: " + totalRuns);
        int highestRuns = runs[0];
        String topScorer = batter[0];
        for (int i = 1; i < runs.length; i++) 
        {
            if (runs[i] > highestRuns) 
            {
                highestRuns = runs[i];
                topScorer = batter[i];
            }
        }
        System.out.println("Top Scorer: " + topScorer);
        System.out.println("Highest Runs: " + highestRuns);


        // 3. Average Runs
        double average = (double) totalRuns / runs.length;

        System.out.println("Average Runs: " + average);


        // 4. Count batters scoring 30 or more
        int count = 0;

        for (int i = 0; i < runs.length; i++) {

            if (runs[i] >= 30) {
                count++;
            }
        }

        System.out.println("Batters scoring 30 or more: " + count);
    }
}
