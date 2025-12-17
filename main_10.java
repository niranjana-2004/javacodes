abstract class Employee{
    String name;
    int Basesal;

    Employee(String n,int bs){
        this.name=n;
        int Basesal=bs;
    }
    abstract void calculateSalary();
    abstract void displayInfo();
}
class Manager extends Employee{
    int bonus;
    Manager(int bonus){
        this.bonus=bonus;
    }
    int calculateSalary(){
        return Basesal+bonus;
    }
    void displayInfo(){
        System.out.println("Name: "+name);
        System.out.println("Base Salary: "+Basesal);
        System.out.println("Bonus: "+bonus);
        System.out.println("Total salary: "+calculateSalary());
    }
}
class Programmer extends Employee{
    int overtimeHours,hourlyRate;
    Programmer(int oh,int hr){
        this.overtimeHours=oh;
        this.hourlyRate=hr;
    }
    int calculateSalary(){
        return Basesal+bonus;
    }
    void displayInfo(){
        System.out.println("Name: "+name);
        System.out.println("Base Salary: "+Basesal);
        System.out.println("Bonus: "+bonus);
        System.out.println("Total salary: "+calculateSalary());
    }
}
public class main_10 {
    
}
