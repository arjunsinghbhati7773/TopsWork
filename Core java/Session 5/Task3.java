public class ScoreCard {
    public static void main(String[] args) {
        int[][] strikersOvers = {{1, 0, 4, 2, 1, 6},{0, 2, 1, 4, 0, 3},{6, 1, 2, 0, 4, 1},{2, 4, 0, 1, 6, 2},{1, 3, 4, 0, 2, 6}};
        int inningsTotal = 0;
        System.out.println("Surat Strikers Scorecard");
        for (int i = 0; i < strikersOvers.length; i++) 
        {
            int overTotal = 0;
            System.out.print("Over " + (i + 1) + ": ");
            for (int j = 0; j < strikersOvers[i].length; j++) 
            {
                int runs = strikersOvers[i][j];
                System.out.print(runs + " ");
                overTotal = overTotal + runs;
            }
            System.out.println("| Total: " + overTotal);
            inningsTotal = inningsTotal + overTotal;
        }
        System.out.println("Innings Total: " + inningsTotal);
    }
}
