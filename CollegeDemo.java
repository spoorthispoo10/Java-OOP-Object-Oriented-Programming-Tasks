class Person {
    String name;
    int age;

    Person(String name, int age) {
        this.name = name;
        this.age = age;
    }

    void displayPerson() {
        System.out.println("Name: " + name);
        System.out.println("Age: " + age);
    }
}

class Student extends Person {
    String course;

    Student(String name, int age, String course) {
        super(name, age);
        this.course = course;
    }

    void displayStudent() {
        displayPerson();
        System.out.println("Course: " + course);
    }
}

class Faculty extends Person {
    String subject;

    Faculty(String name, int age, String subject) {
        super(name, age);
        this.subject = subject;
    }

    void displayFaculty() {
        displayPerson();
        System.out.println("Subject: " + subject);
    }
}

class Admin extends Person {
    String department;

    Admin(String name, int age, String department) {
        super(name, age);
        this.department = department;
    }

    void displayAdmin() {
        displayPerson();
        System.out.println("Department: " + department);
    }
}

public class CollegeDemo {
    public static void main(String[] args) {
        Student s = new Student("Spoorthi", 20, "CSBS");
        Faculty f = new Faculty("Dr. Ravi", 40, "Java");
        Admin a = new Admin("Anita", 35, "Administration");

        System.out.println("Student Details");
        s.displayStudent();

        System.out.println("\nFaculty Details");
        f.displayFaculty();

        System.out.println("\nAdmin Details");
        a.displayAdmin();
    }
}