import java.util.Scanner;
class Student {
    private String name;
    private int rollNumber;
    private String course;
    Student() {
        name = "Unknown";
        rollNumber = 0;
        course = "Not Assigned";
    }
    Student(String name, int rollNumber, String course) {
        this.name = name;
        this.rollNumber = rollNumber;
        this.course = course;
    }
    void displayStudentDetails() {
        System.out.println("Name: " + name);
        System.out.println("Roll Number: " + rollNumber);
        System.out.println("Course: " + course);
    }
    void updateCourse(String newCourse) {
        this.course = newCourse;
        System.out.println("Course updated successfully!");
    }
}

public class Student {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        Student s1 = new Student();
        System.out.println("Default Student Details:");
        s1.displayStudentDetails();
        System.out.println("Enter Student Details:");
        System.out.print("Enter Name: ");
        String name = sc.nextLine();
        System.out.print("Enter Roll Number: ");
        int rollNumber = sc.nextInt();
        sc.nextLine();
        System.out.print("Enter Course: ");
        String course = sc.nextLine();

        Student s2 = new Student(name, rollNumber, course);
        System.out.println("\nStudent Details (Parameterized Constructor):");
        s2.displayStudentDetails();
        System.out.print("Enter new course to update: ");
        String newCourse = sc.nextLine();
        s2.updateCourse(newCourse);

        System.out.println("\nUpdated Student Details:");
        s2.displayStudentDetails();

        sc.close();
    }
}
