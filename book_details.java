import java.util.Scanner;
class book {
    String title;
    String author;
    int price;
    
    book(){
        title="Unknown";
        author="Unknown";
        price=0;
    }
    book(String t,String a){
        title=t;
        author=a;
        price=0;
    }
    book(String t,String a,int p){
        title=t;
        author=a;
        price=p;
    }

    void displayDetails(){
        System.out.println("Title: "+title);
        System.out.println("Author: "+author);
        System.out.println("Price: "+price);
    }
}
class book_details{
    public static void main(String[] args) {
        Scanner sc=new Scanner(System.in);
        System.out.println("Default Constructor:");
        book b1=new book();
        b1.displayDetails();

        System.out.println("Parameterized constructor 1:");
        String t2=sc.nextLine();
        String a2=sc.nextLine();
        book b2=new book(t2,a2);
        b2.displayDetails();

        System.out.println("Parameterized constructor 2:");
        String t3=sc.nextLine();
        String a3=sc.nextLine();
        int p3=sc.nextInt();
        book b3=new book(t3,a3,p3);
        b3.displayDetails();
    }
}
