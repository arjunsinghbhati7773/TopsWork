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
    public void showCard() 
    {
        System.out.println("Member ID: " + memberId +"Name: " + name +"City: " + city + "Monthly Fee: Rs. " + monthlyFee);
    }
    public double monthlyCharge() 
    {
        return monthlyFee;
    }
}
