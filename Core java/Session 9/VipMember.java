public class VipMember extends PremiumMember {
    boolean hasSteamAccess;
    public VipMember(int memberId, String name, String city,double monthlyFee, int lockerNumber,String trainerName, boolean hasSteamAccess) 
    {
        super(memberId, name, city, monthlyFee + 400, lockerNumber, trainerName);
        this.hasSteamAccess = hasSteamAccess;
    }
}
