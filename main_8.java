import java.util.*;
public class main_8 {
    public static void main(String[] args) {
        Scanner sc=new Scanner(System.in);
        try{
            System.out.println("Enter 2 numbers:");
            int a=sc.nextInt();
            int b=sc.nextInt();

            System.out.println("Addition= "+(a+b));
            System.out.println("Sutraction= "+(a-b));
            System.out.println("Multiplition= "+(a*b));
            System.out.println("Division= "+(a/b));
        }
        catch(ArithmeticException e){
            System.out.println("Division by zero cannot be done");
        }
        catch(Exception e){
            System.out.println("Enter valid input");
        }
        finally{
            System.out.println("Program executed...");
        }
    }
}
