import java.util.Scanner;
class Simple{
    public static void main(String args[]){
System.out.println("Simple interest calculator ");
Scanner input = new Scanner(System.in);
System.out.println("Enter the value of Princple amount :");
double p = input.nextDouble();
System.out.println("Enter the value of time :");
double t = input.nextDouble();
System.out.println("Enter the value of rate :");
double r = input.nextDouble();
double si= (p*t*r)/100;
System.out.println("Value of simple interest is :" +si);    }
}