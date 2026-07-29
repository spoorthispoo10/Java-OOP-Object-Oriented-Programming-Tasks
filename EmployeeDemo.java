class Employee {
    int employeeId;
    String employeeName;
    double salary;

    Employee(int employeeId, String employeeName, double salary) {
        this.employeeId = employeeId;
        this.employeeName = employeeName;
        this.salary = salary;
    }

    void displayEmployee() {
        System.out.println("Employee ID: " + employeeId);
        System.out.println("Employee Name: " + employeeName);
        System.out.println("Salary: $" + salary);
    }
}

class Developer extends Employee {
    String programmingLanguage;

    Developer(int employeeId, String employeeName, double salary,
              String programmingLanguage) {
        super(employeeId, employeeName, salary);
        this.programmingLanguage = programmingLanguage;
    }

    void displayDeveloper() {
        displayEmployee();
        System.out.println("Programming Language: " + programmingLanguage);
    }
}

public class EmployeeDemo {
    public static void main(String[] args) {
        Developer d = new Developer(
            101, "Spoorthi", 50000, "Java"
        );

        d.displayDeveloper();
    }
}