public class MaintananceRegister
{
    public static void main(String[] args) {
        int arrears = 28000;
        int payment = 2500;
        int months = 0;

        System.out.println("\nArrears Payment Details");

        while (arrears > 0) {
            arrears = arrears - payment;
            months++;

            System.out.println("Month " + months +" Balance = Rs. " + arrears);
        }

        int overpaid = -arrears;

        System.out.println("Months Taken = " + months);
        System.out.println("Amount Overpaid = Rs. " + overpaid);
    }
}
