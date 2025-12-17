abstract class Vehicle{
    abstract void startEngine();
    abstract void stopEngine();
}
class car extends Vehicle{
    void startEngine(){
        System.out.println("Starting the vehicle...");
    }
    void stopEngine(){
        System.out.println("Stopping the vehicle...");
    }
}
class Motorcycle extends Vehicle{
    void startEngine(){
        System.out.println("Starting the vehicle...");
    }
    void stopEngine(){
        System.out.println("Stopping the vehicle...");
    }
}
public class main_6{
    public static void main(String[] args) {
        Vehicle v=new car();
        v.startEngine();
        v.stopEngine();

        Vehicle v2=new Motorcycle();
        v2.startEngine();
        v2.stopEngine();
    }
}
