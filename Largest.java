import java.util.Scanner;
public class Largest {
    public static void main(String[] args) {
        System.out.println("Enter number 1:");
        Scanner sc=new Scanner(System.in);
        int a=sc.nextInt();

        System.out.println("Enter number 2:");
        int b=sc.nextInt();

        System.out.println("Enter number 3:");
        int c=sc.nextInt();

        if(a>b && a>c){
            System.out.println(a + " is largest");
        }
        else if(b>c){
            System.out.println(b + " is largest");
        }
        else{
            System.out.println(c + " is greatest");
        }
    }
}
