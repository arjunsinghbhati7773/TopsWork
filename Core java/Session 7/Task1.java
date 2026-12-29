
public class LibraryDesk 
{
    public static void main(String[] args) 
    {
        Book[] books = new Book[3];
        books[0] = new Book();
        books[0].bookId = 101;
        books[0].title = "Java Basics";
        books[0].author = "James";
        books[0].price = 450;
        books[0].copiesAvailable = 5;
        books[1] = new Book();
        books[1].bookId = 102;
        books[1].title = "Python World";
        books[1].author = "Guido";
        books[1].price = 500;
        books[1].copiesAvailable = 1;
        books[2] = new Book();
        books[2].bookId = 103;
        books[2].title = "Clean Code";
        books[2].author = "Robert";
        books[2].price = 600;
        books[2].copiesAvailable = 2;
        Member[] members = new Member[2];
        members[0] = new Member();
        members[0].memberId = 201;
        members[0].memberName = "Meena Trivedi";
        members[0].city = "Ahmedabad";
        members[0].booksIssued = 0;
        members[1] = new Member();
        members[1].memberId = 202;
        members[1].memberName = "Rahul Sharma";
        members[1].city = "Surat";
        members[1].booksIssued = 0;
        System.out.println("Request 1:");
        if (books[1].issueBook()) 
        {
            members[0].booksIssued++;
            System.out.println("Book issued to Meena");
        } 
        else 
        {
            System.out.println("No copy available");
        }
        System.out.println("\nRequest 2:");
        if (books[0].issueBook()) 
        {
            members[1].booksIssued++;
            System.out.println("Book issued to Rahul");
        } 
        else 
        {
            System.out.println("No copy available");
        }
        System.out.println("\nRequest 3:");
        if (books[1].issueBook()) 
        {
            members[1].booksIssued++;
            System.out.println("Book issued to Rahul");
        } 
        else 
        {
            System.out.println("No copy available");
        }
        System.out.println("\nMeena returns Python World");
        books[1].returnBook();
        members[0].booksIssued--;
        System.out.println("\nFinal Book Details:");
        for (int i = 0; i < books.length; i++) 
        {
            System.out.println(books[i].title + "Copies: " + books[i].copiesAvailable);
        }
        System.out.println("\nFinal Member Details:");
        for (int i = 0; i < members.length; i++)
        {
            System.out.println(members[i].memberName + "Books Issued: " + members[i].booksIssued);
            System.out.println("\nLate Return Fine:");
            System.out.println("0 Days: ₹" + books[0].calculateFine(0));
            System.out.println("5 Days: ₹" + books[0].calculateFine(5));
            System.out.println("7 Days: ₹" + books[0].calculateFine(7));
            System.out.println("12 Days: ₹" + books[0].calculateFine(12));
            System.out.println(Book.libraryName);
            System.out.println("Total Copies: " + Book.totalCopies(books));
        }
    }
}
