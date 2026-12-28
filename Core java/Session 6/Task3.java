public class LibraryDesk 
{
    public static void main(String[] args) 
    {
        Book b1 = new Book();
        b1.bookId = 101;
        b1.title = "Java Basics";
        b1.author = "James";
        b1.price = 450.50;
        b1.copiesAvailable = 5;
        Book b2 = new Book();
        b2.bookId = 102;
        b2.title = "Python Programming";
        b2.author = "Guido";
        b2.price = 550.00;
        b2.copiesAvailable = 3;
        Book b3 = new Book();
        b3.bookId = 103;
        b3.title = "Clean Code";
        b3.author = "Robert";
        b3.price = 650.00;
        b3.copiesAvailable = 4;
        Member m1 = new Member();
        m1.memberId = 201;
        m1.memberName = "Meena Trivedi";
        m1.city = "Ahmedabad";
        m1.booksIssued = 0;
        System.out.println("Before Borrowing:");
        System.out.println(b1.title + " | Copies: " + b1.copiesAvailable);
        System.out.println(b2.title + " | Copies: " + b2.copiesAvailable);
        System.out.println(b3.title + " | Copies: " + b3.copiesAvailable);
        System.out.println(m1.memberName + " | Books Issued: " + m1.booksIssued);
        Book selectedBook = b1;
        if (b2.copiesAvailable > selectedBook.copiesAvailable) 
        {
            selectedBook = b2;
        }
        if (b3.copiesAvailable > selectedBook.copiesAvailable) 
        {
            selectedBook = b3;
        }
        if (selectedBook.copiesAvailable > 0) 
        {
            selectedBook.copiesAvailable--;
            m1.booksIssued++;
            System.out.println("\nBorrowed Book: " + selectedBook.title);
        }
        else 
        {
            System.out.println("Book not available");
        }
        System.out.println("\nAfter Borrowing:");
        System.out.println(b1.title + "  Copies: " + b1.copiesAvailable);
        System.out.println(b2.title + "  Copies: " + b2.copiesAvailable);
        System.out.println(b3.title + "  Copies: " + b3.copiesAvailable);
        System.out.println(m1.memberName + "  Books Issued: " + m1.booksIssued);
    }
}
