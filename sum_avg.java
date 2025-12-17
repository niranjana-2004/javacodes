import java.util.Scanner;
public class sum_avg {
    public static void main(String[] args) {
        Scanner sc=new Scanner(System.in);
        System.out.println("Enter 5 numbers:");
        int sum=0;
        for(int i=1;i<=5;i++){
            int num=sc.nextInt();
            sum+=num;
        }
        System.out.println(sum);
        double average=sum/5.0;
        System.out.println(average);
    }
}
