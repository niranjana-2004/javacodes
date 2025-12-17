public class OddCheck {

    // Method that throws an exception if number is odd
    static void checkNumber(int num) throws Exception {
        if (num % 2 != 0) {
            throw new Exception("Number is odd!");
        }
        System.out.println("Number is even: " + num);
    }

    public static void main(String[] args) {
        try {
            checkNumber(7);  // change this to test
        }
        catch (Exception e) {
            System.out.println("Exception caught: " + e.getMessage());
        }
    }
}
