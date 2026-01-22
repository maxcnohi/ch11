public class Date
{
    private int year;
    private int month;
    private int day;
    public Date()
    {
        year = 2000;
        month = 1;
        day = 1;
    }
    
    public Date(int year1, int month1, int day1)
    {
        year = year1;
        month = month1;
        day = day1;
    }
    
    public static void main(String[] args)
    {
        Date birthday = new Date(2007, 06, 13);
    }
}