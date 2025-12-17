class Person {
    String name;
    int age;
}
public class Demo1{
    public static void main(String[] args) {
        Person p1=new Person();
        p1.name="A";
        p1.age=25;

        Person p2=new Person();
        p2.name="B";
        p2.age=24;

        System.out.println("Name: " +p1.name+ " Age: " +p1.age);
        System.out.println("Name: " +p2.name+ " Age: " +p2.age);
    }
}
