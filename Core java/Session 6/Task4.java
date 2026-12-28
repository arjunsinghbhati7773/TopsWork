public class LibraryDesk 
{
    public static void main(String[] args) 
    {
        Book[] books = new Book[6];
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
        books[1].copiesAvailable = 3;
        books[2] = new Book();
        books[2].bookId = 103;
        books[2].title = "Clean Code";
        books[2].author = "Robert";
        books[2].price = 600;
        books[2].copiesAvailable = 2;
        books[3] = new Book();
        books[3].bookId = 104;
        books[3].title = "Web Development";
        books[3].author = "David";
        books[3].price = 300;
        books[3].copiesAvailable = 4;
        books[4] = new Book();
        books[4].bookId = 105;
        books[4].title = "Data Structures";
        books[4].author = "Mark";
        books[4].price = 550;
        books[4].copiesAvailable = 1;
        books[5] = new Book();
        books[5].bookId = 106;
        books[5].title = "Learn SQL";
        books[5].author = "John";
        books[5].price = 200;
        books[5].copiesAvailable = 5;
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
        System.out.println("Request 1: Meena borrows Data Structures");
        if (books[4].copiesAvailable > 0) 
        {
            books[4].copiesAvailable--;
            members[0].booksIssued++;
            System.out.println("Book issued successfully");
        } 
        else 
        {
            System.out.println("No copy available");
        }
        System.out.println("\nRequest 2: Rahul borrows Java Basics");
        if (books[0].copiesAvailable > 0) 
        {
            books[0].copiesAvailable--;
            members[1].booksIssued++;
            System.out.println("Book issued successfully");
        } 
        else 
        {
            System.out.println("No copy available");
        }
        System.out.println("\nRequest 3: Rahul borrows Data Structures");
        if (books[4].copiesAvailable > 0) 
        {
            books[4].copiesAvailable--;
            members[1].booksIssued++;
            System.out.println("Book issued successfully");
        } 
        else 
        {
            System.out.println("No copy available");
        }
        System.out.println("\nFinal Book Details:");
        for (int i = 0; i < books.length; i++) 
        {
            System.out.println(books[i].title + "Copies Available: " + books[i].copiesAvailable);
        }
        System.out.println("\nFinal Member Details:");
        for (int i = 0; i < members.length; i++) 
        {
            System.out.println(members[i].memberName + "Books Issued: " + members[i].booksIssued);
        }
    }
}
