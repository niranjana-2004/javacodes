class Person {
    String name;
    Person(String n){
        this.name=n;
    }
    String getName(){
        return name;
    }
}
class Employee{
    int id;
    Employee(int Id,String n){
        super(name);
        this.id=Id;
    }
    int getId(){
        return id;
    }
}
public class main_2 {
    public static void main(String[] args) {
        Employee e=new Employee(101, "ABC");
        System.out.println("Name:"+e.getName());
        System.out.println("ID:"+e.getId());
    }
}
