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
        System.out.println(b1.bookId + " /t " + b1.title + " /t " + b1.author + " /t " + b1.price + " /t " + b1.copiesAvailable);
        System.out.println(b2.bookId + " /t " + b2.title + " /t " + b2.author + " /t " + b2.price + " /t " + b2.copiesAvailable);
        System.out.println(b3.bookId + " /t " + b3.title + " /t " + b3.author + " /t " + b3.price + " /t " + b3.copiesAvailable);
    }
}
