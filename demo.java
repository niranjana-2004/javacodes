class Animal{
    void makesound(){
        System.out.println("Hello");
    }
}

class dog extends Animal{
    @Override
    void makesound(){
        System.out.println("How are you?");
    }
}

class cat extends Animal{
    @Override
    void makesound(){
        System.out.println("Niranjana.");
    }
}

class demo{
    public static void main(String[] args) {
        Animal a;
        a=new Animal();
        a.makesound();

        a = new dog();  
        a.makesound();  

        a = new cat();  
        a.makesound();
    }
}
