import java.util.Scanner;
public class reversenum {
    public static void main(String[] args) {
        System.out.println("Enter a number:");
        Scanner sc=new Scanner(System.in);
        int number=sc.nextInt();
        int rev=0;

        while(number!=0){
            int dig=number%10;
            rev=rev*10+dig;
            number=number/10;
        }
        System.out.println("Reverse: "+rev);
    }
}
