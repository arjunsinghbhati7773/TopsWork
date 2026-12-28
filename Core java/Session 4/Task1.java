public class MaintenanceRegister {
    public static void main(String[] args) {
        String flatNumber = "A-101";
        int totalPaid = 0;
        int amount;
        System.out.println("Flat Number: " + flatNumber);
        System.out.printf("%-10s %-15s %-15s%n","Month", "Amount (₹)", "Running Total");
        for (int month = 1; month <= 12; month++) {
            if (month <= 6) 
            {
                amount = 1800;
            }
            else 
            {
                amount = 2000;
            }
            totalPaid = totalPaid + amount;
            System.out.printf("%-10d %-15d %-15d%n", month, amount, totalPaid);
        }
        System.out.println("Total Maintenance: ₹" + totalPaid);
    }
}
