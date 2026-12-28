public class ScoreCard {
    public static void main(String[] args) {
        String[] batter = {"Arjun Singh","Rahul","Rohit","Virat","Hardik","Dhoni"};
        int[] runs = {45, 32, 58, 12, 25, 40};
        System.out.println("Ahmedabad Lions - Score Card");
        for (int i = 0; i < batter.length; i++) 
        {
            System.out.println(batter[i] + " : " + runs[i] + " runs");

        }
    }
}
