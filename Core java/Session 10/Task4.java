public class GymApp {
    public static void main(String[] args) {
        Member m1 = new Member(101, "Arjun", "Ahmedabad", 1500);
        StudentMember s1 = new StudentMember(102, "Rahul", "Mandsaur" 1500, "Mandsaur University");
        StudentMember s2 = new StudentMember(103, "Amit", "Indore",1500, "DAVV University");
        PremiumMember p1 = new PremiumMember(104, "Rohit", "Ahmedabad",1500, 25, "Vijay");
        PremiumMember p2 = new PremiumMember( 105, "Karan", "Mandsaur",1500, 30, "Amit");
        VipMember v1 = new VipMember(106, "Vikas", "Ahmedabad",1500, 40, "Raj", true);
        Member[] all = {m1, s1, s2, p1, p2, v1};
        double total = 0;
        System.out.println("===== GYM MEMBERSHIP CARDS =====");
        for (Member member : all) {
            member.showCard();
            double charge = member.monthlyCharge();
            System.out.println("Monthly Charge: Rs. " + charge);
            total = total + charge;
        }
        System.out.println("\n===== MONTHLY SUMMARY =====");
        System.out.println("Total Monthly Charges: Rs. " + total);
        for (Member member : all) {
            System.out.println("\n-------------------------");
            System.out.println("Member Name: " + member.name);
            double normal = member.renewalAmount(3);
            double discount = member.renewalAmount(3, "GYM10");
            double wrongCoupon = member.renewalAmount(3, "gym10");
            System.out.println("Without Coupon: Rs. " + normal);
            System.out.println("With GYM10 Coupon: Rs. " + discount);
            System.out.println("With gym10 Coupon: Rs. " + wrongCoupon);
        }
    }
}
