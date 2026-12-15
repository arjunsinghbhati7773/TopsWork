public class MaintananceRegister
{
    public static void main(String[] args) {
        int total =0;
        int amount;
        System.out.println("Month\tAmount\tRunning\tRunning Total");
        System.out.println("-------------------------------------");
        for(int i=1;i<=12;i++)
        {
            if(i<=6)
            {
                amount=1800;
            }
            else
            {
                amount=2000;
            }
            total+=amount;
            System.out.println(i+"\t"+amount+"\t"+total);
        }
        System.out.println("-------------------------------------");
        System.out.println("The total maintance is : "+total); 
    }
}