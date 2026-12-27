public class ElectrictyBill {
    public static void main(String[] args) {
        String consumerName = "Arjun Singh";
        int units = 180;
        double energyCharge;
        if (units <= 100) 
        {
            energyCharge = units * 3.00;
        }
        else if (units <= 250) 
        {
            energyCharge = (100 * 3.00) + (units - 100) * 4.60;
        } 
        else 
        {
            energyCharge = (100 * 3.00) + (150 * 4.60) + (units - 250) * 6.80;
        }
        System.out.println("Consumer Name: " + consumerName);
        System.out.println("Units Consumed: " + units);
        System.out.println("Energy Charge: "+ energyCharge);
    }
}
