public class Loan {
    private final LibraryItem item;
    private final Member member;
    private final int borrowedDay;
    private final int finePerDay;
    private final int dueDay;
    
    public Loan(LibraryItem item, Member member, int borrowedDay, int finePerDay)
    {
        this.item = item;
        this.member = member;
        this.borrowedDay = borrowedDay;
        this.finePerDay = finePerDay;
        this.dueDay = borrowedDay + member.getLoanPeriod();
    }
    int getDueDate()
    {
        return this.dueDay;
    }
    int getDaysLate(int day)
    {
        return day-dueDay;
    }
    int getFine(int day)
    {
        if(!isOverDue(day))return 0;
        else return (day-dueDay)*finePerDay;
    }
    boolean isOverDue(int day)
    {
        return (day > dueDay);
    }
    Member getMember()
    {
        return member;
    }
    LibraryItem getItem() 
    { 
        return item; 
    }
    int getDueDay() 
    { 
        return dueDay; 
    }
} 
