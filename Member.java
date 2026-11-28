import java.util.*;

abstract public class Member {
    private String id; 
    private String name;
    private Map<String, Loan> borrowed = new HashMap<>();
    Member(String id, String name)
    {
        this.id = id;
        this.name = name;
    }
    String getId()
    {
        return id;
    }
    void addborrow(String itemId, Loan loan)
    {
        borrowed.put(itemId, loan);
    }
    int getborrowed()
    {
        return borrowed.size();
    }
    void getReturn(String itemId)
    {
        borrowed.remove(itemId);
    }
    Collection<Loan> getBorrowedLoans() 
    {
        return borrowed.values();
    }
    abstract int getMaxItems();
    abstract int getLoanPeriod();
}

class Student extends Member{
    Student(String id, String name)
    {
        super(id, name);
    }
    int getMaxItems()
    {
        return 3;
    }
    int getLoanPeriod()
    {
        return 14;
    }
}

class Staff extends Member{
    Staff(String id, String name)
    {
        super(id, name);
    }
    int getMaxItems()
    {
        return 4;
    }
    int getLoanPeriod()
    {
        return 21;
    }
}

class Faculty extends Member{
    Faculty(String id, String name)
    {
        super(id, name);
    }
    int getMaxItems()
    {
        return 5;
    }
    int getLoanPeriod()
    {
        return 30;
    }
}
