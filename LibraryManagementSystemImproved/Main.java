package LibraryManagementSystemImproved;
import java.util.Scanner;

public class Main {
    public static void main(String[] args) {
        System.out.println("---------------LIBRARY MANAGEMENT SYSTEM--------------");
        boolean service=true;
        Library library=new Library();
        while(service){
            System.out.println("1. add book");
            System.out.println("2. add student");
            System.out.println("3. view books");
            System.out.println("4. issue book");
            System.out.println("5. return book");
            System.out.println("6. EXIT");

            Scanner sc= new Scanner(System.in);
            System.out.println("enter choice");
            int choice= sc.nextInt();
            sc.nextLine();

            if(choice==1){
                System.out.println("enter book name");
                String bookName=sc.nextLine();
                Book book =new Book(bookName);
                library.addBook(book);

            }
            else if (choice==2) {
                System.out.println("enter your name");
                String name=sc.nextLine();
                System.out.println("enter you college ID");
                int ID=sc.nextInt();
                sc.nextLine();

                Student student=new Student(ID, name);
                library.addStudent(student);
            }
            else if (choice==3) {
                for(Book b : library.getBooks()){
                    System.out.println(b.getBookID()+ " - "+ b.getBookName());
                }
            }
            else if (choice==4) {
                System.out.println("enter your name");
                String name= sc.nextLine();
                System.out.println("enter book name you want to issue");
                String bookName=sc.nextLine();
                System.out.println("enter issue date (1-30)");
                int issuedDate=sc.nextInt();
                sc.nextLine();

                Book targetBook = null;
                for (Book b : library.getBooks()) {
                    if (b.getBookName().equalsIgnoreCase(bookName)) {
                        targetBook = b;
                        break;
                    }
                }

                if (targetBook == null) {
                    System.out.println("book not in library");
                }
                else {
                    Student targetStudent = null;
                    for (Student s : library.getStudents()) {
                        if (s.getName().equalsIgnoreCase(name)) {
                            targetStudent = s;
                            break;
                        }
                    }

                    if (targetStudent == null) {
                        System.out.println("you are not enrolled in library");
                    }
                    else if (targetBook.isBookIssued()) {
                        System.out.println("book already issued to someone else");
                    }
                    else {
                        Borrow borrow = new Borrow(issuedDate, targetBook, targetStudent);
                        library.addBorrowers(borrow);
                    }
                }

            }
            else if (choice==5) {
                System.out.println("enter your name");
                String name= sc.nextLine();
                System.out.println("enter book name you want to return");
                String bookName=sc.nextLine();
                System.out.println("enter return date (1-30)>Issue Date");
                int returnDate=sc.nextInt();
                sc.nextLine();

                Book targetBook=null;
                Student targetStudent=null;

                for(Book b : library.getBooks()){
                    if(b.getBookName().equalsIgnoreCase(bookName) ){
                        targetBook=b;
                        break;
                    }

                }
                if(targetBook==null){
                    System.out.println("no such book registered in library");
                }
                for(Student s: library.getStudents()){
                    if(s.getName().equalsIgnoreCase(name)){
                        targetStudent=s;
                    }
                }
                if(targetStudent==null){
                    System.out.println("you are not registered in the library");
                }

                if(targetStudent!=null &&targetBook!=null){
                    boolean found= false;
                    for( Borrow b : library.getBorrowers() ){
                        if(!b.isReturned() && b.getBook().getBookName().equalsIgnoreCase(bookName) && b.getStudent().getName().equalsIgnoreCase(name)){
                            b.returnBook(returnDate);
                            found=true;
                            break;

                        }

                    }
                    if(!found){
                        System.out.println("You were not issued this book or already returned it");
                    }
                }
            }

            else if (choice==6){
                service=false;
                System.out.println("YOU HAVE EXITED PROGRAM");
            }

        }
    }
}
