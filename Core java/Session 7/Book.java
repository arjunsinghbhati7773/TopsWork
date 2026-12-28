public class Book 
{
    int bookId;
    String title;
    String author;
    double price;
    int copiesAvailable;
    boolean issueBook() {
        if (copiesAvailable > 0) 
        {
            copiesAvailable--;
            return true;
        }
        return false;
    }
    void returnBook() 
    {
        copiesAvailable++;
    }
}
