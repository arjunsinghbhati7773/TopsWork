public class ScoreCard {
    public static void main(String[] args) 
    {
        String[] batter = {"Arjun", "Rahul", "Rohit","Virat", "Hardik", "Dhoni"};
        int[] runs = {45, 32, 58, 12, 25, 40};
        int lionsTotal = 0;
        for (int score : runs) 
        {
            lionsTotal = lionsTotal + score;
        }
        int[][] strikersOvers = {{1, 0, 4, 2, 1, 6},{0, 2, 1, 4, 0, 3},{6, 1, 2, 0, 4, 1},{2, 4, 0, 1, 6, 2},{1, 3, 4, 0, 2, 6}};
        int strikersTotal = 0;
        for (int i = 0; i < strikersOvers.length; i++) 
        {
            for (int j = 0; j < strikersOvers[i].length; j++) 
            {
                strikersTotal += strikersOvers[i][j];
            }
        }
        System.out.println("Lions Total: " + lionsTotal);
        System.out.println("Strikers Total: " + strikersTotal);
        if (lionsTotal > strikersTotal) {
            System.out.println("Ahmedabad Lions won by " + (lionsTotal - strikersTotal) + " runs");
        }
        else if (strikersTotal > lionsTotal) 
        {
            System.out.println("Surat Strikers won by " + (strikersTotal - lionsTotal) + " runs");
        }
        else 
        {
            System.out.println("Match tied");
        }
    }
}
