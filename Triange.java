import java.util.Scanner;
class Triange{
    public static void main(String args []){
System.out.println(" area of triangle");
Scanner input = new Scanner(System.in);
System.out.println("Enter the base of triangle :");
double base =input.nextDouble();
System.out.println(" enter the height of triangle :");
double height=input.nextDouble();
double area;
area= 0.5*base*height;
System.out.println(" Area of triangle is :"+area);
System.out.println(" Program is compleated");
    }
}