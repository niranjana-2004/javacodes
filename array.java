import java.util.Scanner;
public class array {
    public static void main(String[] args) {
        System.out.println("Enter size of array:");
        Scanner sc=new Scanner(System.in);
        int n=sc.nextInt();
        int arr[]=new int[n];
        int sum=0;

        System.out.println("Enter numbers");
        for(int i=0;i<n;i++){
            arr[i]=sc.nextInt();
            sum+=arr[i];
        }

        int max=arr[0];
        int min=arr[0];

        for(int i=1;i<n;i++){
            if(arr[i]>max){
                max=arr[i];
            }
            if(arr[i]<min){
                min=arr[i];
            }
        }
        System.out.println("Sum: "+sum);
        System.out.println("Max: "+max);
        System.out.println("Min: "+min);

    }
}
