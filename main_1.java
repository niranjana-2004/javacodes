class animal {
    void makesound(){
        System.out.println("Animals");
    }
}
class dog extends animal{
    void makesound(){
        System.out.println("Dog");
    }
}
class cat extends animal{
    void makesound(){
        System.out.println("Cat");
    }
}
class main_1{
    public static void main(String[] args) {
        animal a;
        a=new animal();
        a.makesound();
        a=new dog();
        a.makesound();
        a=new cat();
        a.makesound();
    }
}