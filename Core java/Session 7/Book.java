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
