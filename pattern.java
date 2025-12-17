public class pattern {
    public static void main(String[] args){
        for (int i = 1; i <= 10; i++) {
            // Inner loop for columns
            for (int j = 1; j <= i; j++) {
                System.out.print(j); // print numbers in same line
            }
            System.out.println(); // move to next line after each row
        }
    }
}
