import java.util.Scanner;
public class pos_neg {
    public static void main(String[] args){
        System.out.println("Enter number:");
        Scanner sc=new Scanner(System.in);
        int number=sc.nextInt();

        if(number>0){
            System.out.println("Positive");
        }
        else if(number<0){
            System.out.println("Negative");
        }
        else{
            System.out.println("Zero");
        }
    }
}
