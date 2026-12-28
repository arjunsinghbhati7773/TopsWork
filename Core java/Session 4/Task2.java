public class MaintenanceRegister 
{
    public static void main(String[] args) 
    {
        int arrears = 28000;
        int payment = 2500;
        int months = 0;
        while (arrears > 0) 
        {
            arrears = arrears - payment;
            months++;
            System.out.println("Month " + months +"Remaining Balance: ₹" + arrears);
        }
        int overpaid = -arrears;
        System.out.println("Total Months: " + months);
        System.out.println("Overpaid Amount: ₹" + overpaid);
    }
}
