public class ElectricityBill {
    public static void main(String[] args) {
        String consumerName = "Arjun Singh";
        int units = 560;
        char category = 'S';
        boolean summer = true;
        double energyCharge;
        double fixedCharge;
        double peakLoadSurcharge = 0.0;
        if (units <= 100) {
            energyCharge = units * 3.00;
        } else if (units <= 250) {
            energyCharge = (100 * 3.00) + (units - 100) * 4.60;
        } else {
            energyCharge = (100 * 3.00) + (150 * 4.60) + (units - 250) * 6.80;
        }
        switch (category) {
            case 'H':
                fixedCharge = 30.0;
                break;
            case 'S':
                fixedCharge = 90.0;
                break;
            case 'F':
                fixedCharge = 250.0;
                break;
            default:
                System.out.println("Unknown category");
                fixedCharge = 0.0;
                break;
        }
        if ((category == 'S' || category == 'F') && summer) {
            if (units > 500) {
                peakLoadSurcharge = 150.0;
            }
        }
        double totalBill = energyCharge + fixedCharge + peakLoadSurcharge;
        System.out.println("Consumer Name: " + consumerName);
        System.out.println("Units Consumed: " + units);
        System.out.println("Category: " + category);
        System.out.println("Summer: " + summer);
        System.out.printf("Energy Charge: "+ energyCharge);
        System.out.printf("Fixed Charge: "+ fixedCharge);
        System.out.printf("Peak Load Surcharge: "+peakLoadSurcharge);
        System.out.printf("Total Bill: "+ totalBill);
    }
}
