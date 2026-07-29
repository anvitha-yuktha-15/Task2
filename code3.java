class code3 {
    int employeeId;
    String employeeName;
    double salary;

    void displayEmployee() {
        System.out.println(employeeId);
        System.out.println(employeeName);
        System.out.println(salary);
    }
}

class Developer extends Employee {
    String programmingLanguage;

    public static void main(String[] args) {
        Developer d = new Developer();

        d.employeeId = 1;
        d.employeeName = "John";
        d.salary = 60000;
        d.programmingLanguage = "Java";

        d.displayEmployee();
        System.out.println(d.programmingLanguage);
    }
}