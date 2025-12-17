package testcal;
import mymath.calculator;
import java.util.Scanner;

public class testcal {
    public static void main(String[] args) {
        calculator cal=new calculator();
        Scanner sc=new Scanner(System.in);
        System.out.println("Enter 2 numbers:");
        int a=sc.nextInt();
        int b=sc.nextInt();

        int sum=cal.addition(a, b);
        int diff=cal.subtraction(a, b);
        int prod=cal.multiplication(a, b);
        int res=cal.division(a, b);

        System.out.println("sum: "+sum);
        System.out.println("difference: "+diff);
        System.out.println("product: "+prod);
        System.out.println("result: "+res);
    }
}
