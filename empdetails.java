//create an employee class with the instance variables empno,empname,designation
class Employee{
    int empno;
    String empname;
    String designation;
}
class empdetails{
    public static void main(String[] args){
    Employee e1=new Employee();
    e1.empno=101;
    e1.empname="Niranjana";
    e1.designation="Manager";

    Employee e2=new Employee();
    e2.empno=102;
    e2.empname="Gowri";
    e2.designation="HR";

    Employee e3=new Employee();
    e3.empno=103;
    e3.empname="Jesine";
    e3.designation="Sales";

    System.out.println(e1.empno);
    System.out.println(e1.empname);
    System.out.println(e1.designation);

    System.out.println(e2.empno);
    System.out.println(e2.empname);
    System.out.println(e2.designation);

    System.out.println(e3.empno);
    System.out.println(e3.empname);
    System.out.println(e3.designation);
    }

}