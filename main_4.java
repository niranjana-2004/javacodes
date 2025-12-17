import java.util.*;
class Student{
    String name;
    int rollNumber;
    String course;

    Student(){
        name="NULL";
        rollNumber=0;
        course="NULL";
    }
    Student(String n,int rno,String c){
        this.name=n;
        this.rollNumber=rno;
        this.course=c;
    }

    void displayStudentDetails(){
        System.out.println("Name of the student:"+name);
        System.out.println("RollNo of the student:"+rollNumber);
        System.out.println("Course of the student:"+course);
    }
    void updateCourse(String course){
        System.out.println("Enter the course:");
        Scanner sc=new Scanner(System.in);
        course=sc.nextLine();
        this.course=course;
    }
}
public class main_4 {
    public static void main(String[] args) {
        System.out.println("Enter details for student:");
        Scanner sc=new Scanner(System.in);
        String name=sc.next();
        int rollNumber=sc.nextInt();
        String course=sc.next();

        Student s1=new Student();
        Student s2=new Student(name,rollNumber,course);

        s1.displayStudentDetails();
        s2.displayStudentDetails();
        s2.updateCourse("MCA");

        System.out.println("After updating the course:");
        s2.displayStudentDetails();
    }
}
