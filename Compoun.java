import java.util.Scanner;
class Compoun{
    public static void main(String[] args) {
        System.out.println(" Compound inetrest calculator");
        Scanner input = new Scanner(System.in);
        System.out.println("Enter the value of Princple amount :");
double p = input.nextDouble();
System.out.println("Enter the value of time :");
double t = input.nextDouble();
System.out.println("Enter the value of rate :");
double r = input.nextDouble();
double compound =  p*Math.pow(( 1+ r/100) , t);
System.out.println(" value of compound interest is :" +compound);
    }
}