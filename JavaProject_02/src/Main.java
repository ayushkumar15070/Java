
class Employee {
    int id;
    String name;
    double salary;

    // Constructor 1: No arguments
    Employee() {
        id = 0;
        name = "Unknown";
        salary = 0.0;
    }

    // Constructor 2: Two arguments
    Employee(int id, String name) {
        this.id = id;
        this.name = name;
        salary = 0.0;
    }

    // Constructor 3: Three arguments
    Employee(int id, String name, double salary) {
        this.id = id;
        this.name = name;
        this.salary = salary;
    }

    // Method to display employee details
    void display() {
        System.out.println("Employee ID: " + id);
        System.out.println("Employee Name: " + name);
        System.out.println("Employee Salary: " + salary);
        System.out.println("--------------------");
    }

    public static void main(String[] args) {
        Employee e1 = new Employee();
        Employee e2 = new Employee(101, "Ayush");
        Employee e3 = new Employee(102, "Rahul", 50000.0);

        e1.display();
        e2.display();
        e3.display();
    }
}
