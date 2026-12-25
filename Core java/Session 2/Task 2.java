public class TicketFare 
{
    public static void main(String[] args) 
    {
        String passengerName = "Amit";
        int age = 62;
        int distance = 340;
        double farePerKm = 1.45;
        boolean seniorCitizen = true;
        double baseFare = distance * farePerKm;
        double reservationCharge = 40.0;
        double superfastCharge = distance > 300 ? 30.0 : 0.0;
        double subtotal = baseFare + reservationCharge + superfastCharge;
        double gst = subtotal * 0.05;
        double totalFare = subtotal + gst;
        System.out.println("===== RAILWAY TICKET =====");
        System.out.println("Passenger Name: " + passengerName);
        System.out.println("Age: " + age);
        System.out.println("Distance: " + distance + " km");
        System.out.println("Senior Citizen: " + seniorCitizen);
        System.out.println("--------------------------");
        System.out.printf("Base Fare: ₹%.2f%n", baseFare);
        System.out.printf("Reservation Charge: ₹%.2f%n", reservationCharge);
        System.out.printf("Superfast Charge: ₹%.2f%n", superfastCharge);
        System.out.printf("GST (5%%): ₹%.2f%n", gst);
        System.out.println("--------------------------");
        System.out.printf("Total Fare: ₹%.2f%n", totalFare);
    }
}
