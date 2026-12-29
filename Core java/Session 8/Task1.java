public class LibraryDesk 
{
    public static void main(String[] args) 
    {
        Book[] books = new Book[6];
        books[0] = new Book(101, "Java Basics", "James", 450, 5);
        books[1] = new Book(102, "Python World", "Guido", 500, 1);
        books[2] = new Book(103, "Clean Code", "Robert", 600, 2);
        books[3] = new Book(104, "C Programming", "Dennis", 350, 3);
        books[4] = new Book(105, "Java Advanced", "Herbert", 550, 4);
        books[5] = new Book();
        System.out.println(Book.libraryName);
        System.out.println("Total Copies: " + Book.totalCopies(books));
        System.out.println("Book Details:");
        for (int i = 0; i < books.length; i++)
        {
            System.out.println("\nBook ID: " + books[i].bookId);
            System.out.println("Title: " + books[i].title);
            System.out.println("Author: " + books[i].author);
            System.out.println("Price: ₹" + books[i].price);
            System.out.println("Copies Available: " + books[i].copiesAvailable);
        }
    }
}
