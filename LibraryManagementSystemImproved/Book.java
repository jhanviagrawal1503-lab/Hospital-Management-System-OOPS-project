package LibraryManagementSystemImproved;

public class Book {
    private int bookID;
    private String bookName;
    private boolean bookIssued;



    static int counter=0;
    public Book(String bookName) {
        this.bookName = bookName;
        this.bookID=++counter;
        this.bookIssued=false;

    }

    public int getBookID() {
        return bookID;
    }

    public String getBookName() {
        return bookName;
    }

    public boolean isBookIssued() {
        return bookIssued;
    }

    public void setBookIssued(boolean bookIssued) {
        this.bookIssued = bookIssued;
    }
}

