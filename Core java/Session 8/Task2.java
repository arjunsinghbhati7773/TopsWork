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
        System.out.println("===== " + Book.libraryName + " =====");
        System.out.println("Total Copies: " + Book.totalCopies(books));    
        System.out.println("\n===== Original Book Details =====");
        for (int i = 0; i < books.length; i++)
        {
            System.out.println("\nBook ID: " + books[i].bookId);
            System.out.println("Title: " + books[i].title);
            System.out.println("Author: " + books[i].author);
            System.out.println("Price: ₹" + books[i].price);
            System.out.println("Copies: " + books[i].copiesAvailable);
        }
        Book secondEdition = new Book(books[0]);
        secondEdition.title = secondEdition.title + " - 2nd Edition";
        secondEdition.price = secondEdition.price + 50;
        System.out.println("\n===== Copy Constructor Test =====");
        System.out.println("\nOriginal Book:");
        System.out.println("Book ID: " + books[0].bookId);
        System.out.println("Title: " + books[0].title);
        System.out.println("Author: " + books[0].author);
        System.out.println("Price: ₹" + books[0].price);
        System.out.println("Copies: " + books[0].copiesAvailable);
        System.out.println("\nSecond Edition:");
        System.out.println("Book ID: " + secondEdition.bookId);
        System.out.println("Title: " + secondEdition.title);
        System.out.println("Author: " + secondEdition.author);
        System.out.println("Price: ₹" + secondEdition.price);
        System.out.println("Copies: " + secondEdition.copiesAvailable);
        System.out.println("\n===== Late Return Fine =====");
        System.out.println("0 Days: ₹" + books[0].calculateFine(0));
        System.out.println("5 Days: ₹" + books[0].calculateFine(5));
        System.out.println("7 Days: ₹" + books[0].calculateFine(7));
        System.out.println("12 Days: ₹" + books[0].calculateFine(12));
    }
}
