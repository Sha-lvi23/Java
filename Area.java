import java.util.Scanner;
 class Shape{
    double area(){
        return 0.0;
    }
    void display(){
        System.out.println("This is a shape");
    }
}

class Circle extends Shape{
    double radius;

    Circle(double radius){
        this.radius=radius;
    }

    double area(){
        return Math.PI*radius*radius;
    }

    void display(){
        System.out.println("This is a circle radius: "+radius);

    }
}

class Rectangle extends Shape{
    double length,width;

    Rectangle(double length,double width){
        this.length=length;
        this.width=width;
    }

    double area(){
        return length* width;
    }
    void display(){
        System.out.println("This is a rectangle length: "+length+"this is width: "+width);
    }
}
class Triangle extends Shape{
    double base,height;
    Triangle(double base,double height){
        this.base=base;
        this.height=height;
    }

    double area(){
        return 0.5*base*height;

    }
    void display(){
        System.out.println("This is a triangle with base: "+base+"ans height: "+height);
    }

}

public class Area{
    public static void main(String[] args){
        Scanner sc=new Scanner(System.in);
        System.out.println("Enter the radius of the circle: ");
        double radius=sc.nextDouble();
        Shape shape1=new Circle(radius);

        System.out.println("Enter the length of the rectangle");
        double length=sc.nextInt();
        System.out.println("Enter the width of a rectangle: ");
        double width=sc.nextDouble();
        Shape shape2=new Rectangle(length,width);
        
        System.out.println("Enter the base of the triangle: ");
        double base=sc.nextDouble();
        System.out.println("enter the height of the triangle");
        double height=sc.nextDouble();
        Shape shape3=new Triangle(base,height);

        shape1.display();
        System.out.println("Area: "+shape1.area());

        shape2.display();
        System.out.println("Area: "+shape2.area());

        shape3.display();
        System.out.println("Area: "+shape3.area());

        sc.close();
    }
}