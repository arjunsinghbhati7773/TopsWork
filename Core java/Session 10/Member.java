public class Member {
    int memberId;
    String name;
    String city;
    double monthlyFee;
    public Member(int memberId, String name, String city, double monthlyFee) {
        this.memberId = memberId;
        this.name = name;
        this.city = city;
        this.monthlyFee = monthlyFee;
    }
    public void showCard() {
        System.out.println("Member ID: " + memberId);
        System.out.println("Name: " + name);
        System.out.println("City: " + city);
        System.out.println("Monthly Fee: Rs. " + monthlyFee);
    }
    public double monthlyCharge() {
        return monthlyFee;
    }
    public double renewalAmount(int months) {
        return months * monthlyCharge();
    }
    public double renewalAmount(int months, String couponCode) {
        double amount = months * monthlyCharge();
        if (couponCode.equals("GYM10")) 
        {
            amount = amount - (amount * 0.10);
        }
        return amount;
    }
}
