import java.util.Scanner;

public class searchvalue {
    public static void main(String[] args) {
        int arr[] = new int[5];
        Scanner sc = new Scanner(System.in);

        System.out.println("Enter numbers:");
        for (int i = 0; i < 5; i++) {
            arr[i] = sc.nextInt();
        }

        System.out.println("Enter key value to be searched:");
        int key = sc.nextInt();

        boolean found = false; // flag to track if key is found

        for (int i = 0; i < 5; i++) {
            if (arr[i] == key) {
                found = true;
                break; // exit loop once found
            }
        }

        if (found)
            System.out.println("Element found");
        else
            System.out.println("Not found");

        sc.close();
    }
}
