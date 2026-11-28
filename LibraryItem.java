abstract class LibraryItem {
    private String id;
    private String title;

    LibraryItem(String id, String title)
    {
        this.id = id;
        this.title = title;
    }
    String getId()
    {
        return id;
    }
    String getTitle()
    {
        return title;
    }
    abstract String getType();
}

interface Borrowable{
    int getFinePerDay();
}

class Book extends LibraryItem implements Borrowable{
    private String author;
    Book(String id, String title, String author)
    {
        super(id, title);
        this.author = author;
    }
    String getType()
    {
        return "BOOK";
    }
    public int getFinePerDay()
    {
        return 2;
    }
}

class Magazine extends LibraryItem implements Borrowable{
    private String issue;
    Magazine(String id, String title, String issue)
    {
        super(id, title);
        this.issue = issue;
    }
    String getType()
    {
        return "MAGAZINE";
    }
    public int getFinePerDay()
    {
        return 1;
    }
}

class ReferenceBook extends LibraryItem{
    private String author;
    ReferenceBook(String id, String title, String author)
    {
        super(id, title);
        this.author = author;
    }
    String getType()
    {
        return "REFERENCE";
    }
}