public class Member
{
    int memberId;
    String memberName;
    String city;
    int booksIssued;

    static int nextId = 1001;

    // Constructor 1
    Member(String memberName)
    {
        this(memberName, "Not given");
    }

    // Constructor 2
    Member(String memberName, String city)
    {
        this.memberId = nextId++;
        this.memberName = memberName;
        this.city = city;
        this.booksIssued = 0;
    }

    // Borrow Method
    void borrow(Book book)
    {
        if (book.issueBook())
        {
            booksIssued++;
            System.out.println("Issued: " + book.title);
        }
        else
        {
            System.out.println("Not available: " + book.title);
        }
    }
}
