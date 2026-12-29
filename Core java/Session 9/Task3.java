public class GymApp {
    public static void main(String[] args) {
        Member m1 = new Member(101, "Arjun", "Ahmedabad", 1500);
        PremiumMember p1 = new PremiumMember(102, "Rahul", "Mandsaur",1500, 25, "Amit");
        VipMember v1 = new VipMember(103, "Rohit", "Ahmedabad",1500, 30, "Vijay", true);
        System.out.println("NORMAL MEMBER");
        m1.showCard();
        System.out.println("PREMIUM MEMBER");
        p1.showCard();
        System.out.println("VIP MEMBER");
        v1.showCard();
    }
}
