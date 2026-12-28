import java.util.Scanner;
public class MaintenanceRegister {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        int totalDemand = 12000;
        int totalCollected = 0;
        int amount;
        do 
        {
            System.out.println("Enter amount received (0 to stop)");
            amount = sc.nextInt();
            totalCollected = totalCollected + amount;
            System.out.println("Total Collected: ₹" + totalCollected);
        } while (amount != 0);
        int pendingAmount = totalDemand - totalCollected;
        System.out.println("Total Demand: ₹" + totalDemand);
        System.out.println("Total Collected: ₹" + totalCollected);
        System.out.println("Pending Amount: ₹" + pendingAmount);
        sc.close();
    }
}
