import java.util.Scanner;

class Student {
    String name;
    int age;
    String department;
    double cgpa;

    void display() {
        System.out.println("Student Details:");
        System.out.println("Name: " + name);
        System.out.println("Age: " + age);
        System.out.println("Department: " + department);
        System.out.println("CGPA: " + cgpa);
    }
}

public class StudentDetails {
    public static void main(String[] args) {

        Scanner sc = new Scanner(System.in);

        Student s = new Student();

        System.out.print("Enter Student Name: ");
        s.name = sc.nextLine();

        System.out.print("Enter Age: ");
        s.age = sc.nextInt();
        sc.nextLine();

        System.out.print("Enter Department: ");
        s.department = sc.nextLine();

        System.out.print("Enter CGPA: ");
        s.cgpa = sc.nextDouble();

        System.out.println();
        s.display();
    }
}