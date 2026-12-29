public class GymApp 
{
    public static void main(String[] args) {
        Member m1 = new Member(101, "Arjun", "Ahmedabad", 1500);
        StudentMember s1 = new StudentMember(102, "Rahul", "Mandsaur",1500, "Mandsaur University");
        StudentMember s2 = new StudentMember(103, "Amit", "Indore",1500, "DAVV University");
        PremiumMember p1 = new PremiumMember(104, "Rohit", "Ahmedabad",1500, 25, "Vijay");
        PremiumMember p2 = new PremiumMember(105, "Karan", "Mandsaur",1500, 30, "Amit");
        VipMember v1 = new VipMember(106, "Vikas", "Ahmedabad",1500, 40, "Raj", true);
        Member[] all = {m1, s1, s2, p1, p2, v1};
        double totalFees = 0;
        Member highestPayer = all[0];
        System.out.println("GYM MEMBERSHIP CARDS");
        for (Member member : all) 
        {
            member.showCard();
            totalFees = totalFees + member.monthlyFee;
            if (member.monthlyFee > highestPayer.monthlyFee) 
            {
                highestPayer = member;
            }
        }
        System.out.println("MONTHLY SUMMARY");
        System.out.println("Total Monthly Fees: Rs. " + totalFees);
        System.out.println("Highest Paying Member: "+ highestPayer.name);
        System.out.println("Highest Monthly Fee: Rs. " + highestPayer.monthlyFee);
    }
}
