package LibraryManagementSystemImproved;
import java.util.ArrayList;
import java.util.List;

public class Library {
    private List<Book> books= new ArrayList<>();
    private List<Student> students=new ArrayList<>();
    private List<Borrow> borrowers=new ArrayList<>();

    public List<Book> getBooks() {
        return books;
    }

    public void addBook(Book book){
        books.add(book);
    }

    public List<Student> getStudents(){
        return students;
    }
    public void addStudent(Student student){
        students.add(student);
    }

    public void addBorrowers(Borrow borrow) {
        borrowers.add(borrow);
    }

    public List<Borrow> getBorrowers() {
        return borrowers;
    }
}
