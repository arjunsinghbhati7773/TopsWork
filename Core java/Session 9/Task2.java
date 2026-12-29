public class GymApp 
{
    public static void main(String[] args) 
    {
        StudentMember s1 = new StudentMember(201, "Arjun", "Ahmedabad", 1500, "Mandsaur University");
        StudentMember s2 = new StudentMember(202, "Rahul", "Mandsaur", 1500, "Vikram University");
        s1.showCard();
        s1.showCollege();
        s2.showCard();
        s2.showCollege();
    }
}
