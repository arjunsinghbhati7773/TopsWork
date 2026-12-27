public class TicketFare {
    public static void main(String[] args) {
        String passengerName = "Amit";
        int age = 62;
        int distance = 340;
        double farePerKm = 1.45;
        boolean seniorCitizen = true;
        boolean eligible = age >= 60 && seniorCitizen == true;
        double baseFare = distance * farePerKm;
        double concession = eligible ? baseFare * 0.40 : 0.0;
        double discountedFare = baseFare - concession;
        double reservationCharge = 40.0;
        double superfastCharge = distance > 300 ? 30.0 : 0.0;
        double subtotal = discountedFare + reservationCharge + superfastCharge;
        double gst = subtotal * 0.05;
        double totalFare = subtotal + gst;
        int castFare = (int) totalFare;
        int roundedFare = (int) Math.round(totalFare);
        System.out.println("===== RAILWAY TICKET =====");
        System.out.println("Passenger: " + passengerName);
        System.out.println("Age: " + age);
        System.out.println("Distance: " + distance + " km");
        System.out.println("Senior Citizen: " + seniorCitizen);
        System.out.println("Eligible: " + eligible);
        System.out.printf("Base Fare: ₹%.2f%n", baseFare);
        System.out.printf("Concession: ₹%.2f%n", concession);
        System.out.printf("Reservation: ₹%.2f%n", reservationCharge);
        System.out.printf("Superfast: ₹%.2f%n", superfastCharge);
        System.out.printf("GST: ₹%.2f%n", gst);
        System.out.printf("Total Fare: ₹%.2f%n", totalFare);
        System.out.println("Fare using (int) cast: ₹" + castFare);
        System.out.println("Fare using Math.round(): ₹" + roundedFare);
    }
}
