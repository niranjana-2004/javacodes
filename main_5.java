import java.util.*;
class Circle{
    double radius;
    void calArea(int radius){
        double area=3.14*radius*radius;
        System.out.println("Area of the circle="+area);
    }
    void calCircum(int radius){
        double circum=2*3.14*radius;
        System.out.println("Circumference of the circle="+circum);
    }
}
public class main_5 {
    public static void main(String[] args) {
        Circle c=new Circle();
        System.out.println("Enter the radius=");
        Scanner sc=new Scanner(System.in);
        int radius = sc.nextInt();

        c.calArea(radius);
        c.calCircum(radius);
    }
}
