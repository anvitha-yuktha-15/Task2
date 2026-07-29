abstract class Person {
    private String name;

    public Person(String name) {
        this.name = name;
    }

    public String getName() {
        return name;
    }

    abstract void performRole();

    void displayDetails() {
        System.out.println("Name: " + name);
    }
}

class Student extends Person {
    public Student(String name) {
        super(name);
    }

    void performRole() {
        System.out.println("Student borrows books.");
    }

    void displayDetails() {
        System.out.println("Student: " + getName());
    }
}

class Librarian extends Person {
    public Librarian(String name) {
        super(name);
    }

    void performRole() {
        System.out.println("Librarian manages books.");
    }

    void displayDetails() {
        System.out.println("Librarian: " + getName());
    }
}

class code10 {
    private int id;
    private String title;
    private boolean issued;

    public Book(int id, String title) {
        this.id = id;
        this.title = title;
        this.issued = false;
    }

    public String getTitle() {
        return title;
    }

    public boolean isIssued() {
        return issued;
    }

    public void issueBook() {
        issued = true;
    }

    public void returnBook() {
        issued = false;
    }

    public void display() {
        System.out.println(id + " " + title + " Issued: " + issued);
    }
}

class Library {
    Book book = new Book(1, "Java Programming");

    void addBook() {
        System.out.println("Book Added");
    }

    void issueBook() {
        book.issueBook();
        System.out.println("Book Issued");
    }

    void returnBook() {
        book.returnBook();
        System.out.println("Book Returned");
    }

    void searchBook() {
        System.out.println("Found: " + book.getTitle());
    }

    void displayAvailableBooks() {
        if (!book.isIssued())
            book.display();
    }

    public static void main(String[] args) {
        Library lib = new Library();

        Student s = new Student("Rahul");
        Librarian l = new Librarian("Admin");

        s.displayDetails();
        s.performRole();

        l.displayDetails();
        l.performRole();

        lib.addBook();
        lib.searchBook();
        lib.displayAvailableBooks();
        lib.issueBook();
        lib.returnBook();
    }
}