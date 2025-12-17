//with scanner class

import java.util.Scanner;

class Employee{
    int empno;
    String empname;
    String designation;
}
class emp{
    public static void main(String[] args){

    Scanner sc=new Scanner(System.in);
    Employee e1=new Employee();
    System.out.println("Enter the details: ");
    e1.empno=sc.nextInt();
    e1.empname=sc.next();
    e1.designation=sc.next();

    System.out.println(e1.empno);
    System.out.println(e1.empname);
    System.out.println(e1.designation);

    }

}