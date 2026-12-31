package LibraryManagementSystemImproved;

public class Borrow {
    private Student student;
    private Book book;
    private int returnDay;
    private int IssuedDay;
    private boolean returned;

    static int allowance=5;

    public boolean isReturned() {
        return returned;
    }

    public Book getBook() {
        return book;
    }

    public Student getStudent() {
        return student;
    }

    public Borrow(int issuedDay, Book book, Student student) {
        if(book.isBookIssued()==true){
            System.out.println("book already issued to someone else");
        }

        else {
            this.IssuedDay = issuedDay;
            this.book = book;
            this.student = student;
            this.book.setBookIssued(true);
            this.returned=false;

            System.out.println(book.getBookName()+" is issued to "+ student.getName());
        }

    }

    public void returnBook(int returnDay){
        if(this.book.isBookIssued() && this.returned==false){
            this.book.setBookIssued(false);
            this.returned=true;
            int delay= returnDay-this.IssuedDay-allowance;
            if(delay>0){
                System.out.println("fine is "+delay*10);

            }
            else{
                System.out.println("no fine");
            }

        }
        else{
            System.out.println("This book was already returned");
        }
    }



}
