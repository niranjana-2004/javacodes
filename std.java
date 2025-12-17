import java.util.Scanner;
class std_details {
    String name;
    int rollNo;
    int marks;

    void acceptDetails(){
        Scanner sc=new Scanner(System.in);
        System.out.print("Enter name:");
        name=sc.next();
        System.out.print("Enter Rollno:");
        rollNo=sc.nextInt();
        System.out.print("Enter marks:");
        marks=sc.nextInt();
    }
    void checkPass(){
        if(marks>40){
            System.out.println("Pass");
        }
        else{
            System.out.println("Fail");
        }
    }
    void displayDetails(){
        System.out.println("Name: "+name);
        System.out.println("RollNo: "+rollNo);
        System.out.println("Marks: "+marks);
    }
}
class std{
    public static void main(String[] args) {
        std_details s1=new std_details();
        std_details s2=new std_details();
        std_details s3=new std_details();

        System.out.println("Enter student details 1");
        s1.acceptDetails();
        s1.checkPass();
        s1.displayDetails();

        System.out.println("Enter student details 2");
        s2.acceptDetails();
        s2.checkPass();
        s2.displayDetails();

        System.out.println("Enter student details 3");
        s3.acceptDetails();
        s3.checkPass();
        s3.displayDetails();
    }
}