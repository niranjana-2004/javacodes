import java.util.Scanner;
public class day {
    public static void main(String[] args) {
        System.out.println("Enter number:");
        Scanner sc=new Scanner(System.in);
        int number=sc.nextInt();

        switch(number){
            case 1: System.out.println("Mon");break;
            case 2: System.out.println("Tue");break;
            case 3: System.out.println("Wed");break;
            case 4: System.out.println("Thurs");break;
            case 5: System.out.println("Fri");break;
            case 6: System.out.println("Sat");break;
            case 7: System.out.println("Sun");break;
            default: System.out.println("Invalid number");break;
        }
    }
}
