class Book{
    String title;
    String author;
    int price;

    Book(){
        title="NULL";
        author="NULL";
        price=0;
    }
    Book(String t,String a){
        this.title=t;
        this.author=a;
    }
    Book(String ti,String au,int pr){
        this.title=ti;
        this.author=au;
        this.price=pr;
    }
    void displayBooks(){
        System.out.println("Title of the Book:"+title);
        System.out.println("Author of the Book:"+author);
        System.out.println("Price of the Book:"+price);
    }
}
public class main_3 {
    public static void main(String[] args) {
        Book b1=new Book();
        Book b2=new Book("Twisted Love","Ana Huang");
        Book b3=new Book("Harry Porter","J K Rowling",399);

        b1.displayBooks();
        b2.displayBooks();
        b3.displayBooks();
    }
}
