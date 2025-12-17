public class emp2 {

    String name;
    String address;
    String department;

    public emp2(String name, String address, String department) {
        this.name = name;
        this.address = address;
        this.department = department;
    }

    public void displayMessage() {
        System.out.println("Name is: " + name);
        System.out.println("Address: " + address);
        System.out.println("Working: " + department);

    }

    public static void main(String[] args) {
        emp2 e1 = new emp2("Niranjana", "Chennai", "IT");
        emp2 e2 = new emp2("KD", "Bangalore", "IT");
        e1.displayMessage();
        e2.displayMessage();
    }
}
