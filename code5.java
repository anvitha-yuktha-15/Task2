class code5 {
    String name;
}

class Student extends Person {
    int rollNo;

    void display() {
        System.out.println(name + " " + rollNo);
    }
}

class Faculty extends Person {
    String subject;

    void display() {
        System.out.println(name + " " + subject);
    }
}

class Admin extends Person {
    String department;

    void display() {
        System.out.println(name + " " + department);
    }

    public static void main(String[] args) {
        Student s = new Student();
        s.name = "Ravi";
        s.rollNo = 10;
        s.display();

        Faculty f = new Faculty();
        f.name = "Kiran";
        f.subject = "Java";
        f.display();

        Admin a = new Admin();
        a.name = "Manoj";
        a.department = "Accounts";
        a.display();
    }
}