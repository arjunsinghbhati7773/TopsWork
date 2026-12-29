public class PremiumMember extends Member 
{
    int lockerNumber;
    String trainerName;
    public PremiumMember(int memberId, String name, String city, double monthlyFee, int lockerNumber,String trainerName) {
        super(memberId, name, city, monthlyFee + 800);
        this.lockerNumber = lockerNumber;
        this.trainerName = trainerName;
    }
    @Override
    public double monthlyCharge() {
        return super.monthlyCharge() + 150;
    }
}
