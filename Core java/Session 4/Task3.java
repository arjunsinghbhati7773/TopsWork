public class MaintenanceRegister {
    public static void main(String[] args) {
        int totalDemand = 0;
        for (int floor = 1; floor <= 3; floor++) {
            for (int flat = 1; flat <= 4; flat++) {
                int flatNumber = floor * 100 + 100 + flat;
                if (flat == 4) {
                    continue;
                }
                int amount = 1800;
                if (floor == 3) {
                    amount = 2200;
                }
                totalDemand += amount;
                System.out.println("Flat " + flatNumber + "Demand: " + amount);
                if (totalDemand > 15000) {
                    break;
                }
            }
            if (totalDemand > 15000) {
                break;
            }
        }
        System.out.println("Total Demand: ₹" + totalDemand);
    }
}
