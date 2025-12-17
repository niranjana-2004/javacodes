class animal {
    void makesound(){
        System.out.println("Bow bow");
    }
}
class Dog extends animal{
    void makesoun(){
        @Override
        System.out.println("Bow bow bow");
    }
}
class Cat extends animal{
    void makesound(){
        System.out.println("meow meow");
    }
}

class qwert{
    public static void main(String[] args) {
        animal a=new animal();
        Dog d=new Dog();
        Cat c=new Cat();

        a.makeSound();
        d.makesound();
        c.makesound();
    }
}
