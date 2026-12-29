public class Book 
{
    int bookId;
    String title;
    String author;
    double price;
    int copiesAvailable;

    // Static variable
    static String libraryName = "Knowledge Hub Library";

    // Existing methods
    boolean issueBook() 
    {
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

    double calculateFine(int daysLate)
    {
        if (daysLate <= 0)
        {
            return 0;
        }
        else if (daysLate <= 7)
        {
            return daysLate * 2;
        }
        else
        {
            return 14 + ((daysLate - 7) * 5);
        }
    }

    // Static method
    static int totalCopies(Book[] shelf)
    {
        int total = 0;

        for (int i = 0; i < shelf.length; i++)
        {
            total += shelf[i].copiesAvailable;
        }

        return total;
    }
}
