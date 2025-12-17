import java.util.Scanner;
class emp {
    int empid;
    String empname;
    int salary;

    void getEmpdata(){
        Scanner sc=new Scanner(System.in);
        System.out.println("Enter id:");
        empid=sc.nextInt();
        System.out.println("Enter name:");
        empname=sc.next();
        System.out.println("Enter salary:");
        salary=sc.nextInt();
    }

    void printEmpData(){
        System.out.println("Emp ID: "+empid);
        System.out.println("Employee name: "+empname);
        System.out.println("Salary: "+ salary);
    }
}
public class Arrobj{
    public static void main(String[] args) {
        Scanner sc=new Scanner(System.in);

        System.out.println("enter no of details:");
        int n=sc.nextInt();

        emp arr[]=new emp[n];

        for(int i=0;i<n;i++){
            System.out.println("Enter emp details " +(i+1)+":");
            arr[i]=new emp();
            arr[i].getEmpdata();
        }

        System.out.println("Emp details:");
        for(int i=0;i<n;i++){
            arr[i].printEmpData();
        }
    }
}