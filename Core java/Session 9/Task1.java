public class GymApp 
{
    public static void main(String[] args) 
    {
        Member m1 = new Member(101, "Arjun", "Ahmedabad", 1200);
        Member m2 = new Member(102, "Rahul", "Mandsaur", 1500);
        m1.showCard();
        m2.showCard();
    }
}
