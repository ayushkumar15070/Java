
class Person {
    String name;
    int age;

    Person(String name, int age) {
        this.name = name;
        this.age = age;
    }

    void display() {
        System.out.println("Name: " + name);
        System.out.println("Age: " + age);
    }
}

class Employee extends Person {
    int empId;
    double salary;

    Employee(String name, int age, int empId, double salary) {
        super(name, age);
        this.empId = empId;
        this.salary = salary;
    }

    @Override
    void display() {
        super.display();
        System.out.println("Employee ID: " + empId);
        System.out.println("Salary: " + salary);
    }
}

class Manager extends Employee {
    String department;

    Manager(String name, int age, int empId,
            double salary, String department) {
        super(name, age, empId, salary);
        this.department = department;
    }

    @Override
    void display() {
        super.display();
        System.out.println("Department: " + department);
    }
}

public class Main {
    public static void main(String[] args) {

        Employee e = new Employee(
                "Ayush", 20, 101, 40000
        );

        System.out.println("=== Employee Details ===");
        e.display();
        System.out.println("Hello world");
        Manager m = new Manager(
                "Rahul", 30, 102, 70000, "IT"
        );

        System.out.println("\n=== Manager Details ===");
        m.display();

        System.out.println("\n=== Runtime Polymorphism ===");
        Person p = new Manager(
                "Amit", 35, 103, 80000, "HR"
        );

        p.display();
    }
}
