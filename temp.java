import java.util.Scanner;
class temp{
    public static void main(String []args){
        System.out.println(" farenheit to celcius conversion");
       Scanner input = new Scanner(System.in);
       System.out.println("Enter the value of Farenheit :");
       double f = input.nextDouble(); 
        double c = (f-32)*5/9;
       System.out.println(" Value of c is :" + c);

    }
}