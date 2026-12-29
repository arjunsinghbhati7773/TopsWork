public class StudentMember extends Member 
{
    String collegeName;
    public StudentMember(int memberId, String name, String city, double monthlyFee, String collegeName) 
  {
        super(memberId, name, city, monthlyFee * 0.80);
        this.collegeName = collegeName;
    }
    public void showCollege() 
    {
        System.out.println("College Name: " + collegeName);
    }
    @Override
    public void showCard() {
        super.showCard();
        System.out.println("College: " + collegeName);
    }
}
