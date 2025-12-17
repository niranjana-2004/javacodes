import java.util.Scanner;
public class sumnatural {
    public static void main(String[] args) {
        Scanner sc=new Scanner(System.in);
        System.out.println("Enter n:");
        int n=sc.nextInt();
        int sum=0;

        System.out.println("First 10 natural numbers:");
        for(int i=1;i<=n;i++){
            System.out.println(i);
            sum+=i;
        }
        System.out.println("Sum="+sum);
    }
}
