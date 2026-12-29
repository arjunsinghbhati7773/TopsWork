public class LibraryDesk
{
    public static void main(String[] args)
    {
        Member[] members = new Member[4];
        members[0] = new Member("Arjun Singh");
        members[1] = new Member("Rahul Sharma");
        members[2] = new Member("Amit Patel");
        members[3] = new Member("Priya Shah");
        System.out.println("Library Members");
        for (int i = 0; i < members.length; i++)
        {
            System.out.println("\nMember ID: " + members[i].memberId);
            System.out.println("Member Name: " + members[i].memberName);
            System.out.println("City: " + members[i].city);
            System.out.println("Books Issued: " + members[i].booksIssued);
        }
    }
}
