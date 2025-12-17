class Cat {
    String name;
    int age;

    Cat(){
        name="unknown";
        age=0;
    }
    void displayDetails(){
        System.out.println("Name: "+name);
        System.out.println("Age: "+age);
    }
}
class main2{
    public static void main(String[] args) {
        Cat c1=new Cat();
        c1.displayDetails();
    }
}