import java.util.Scanner;
class Arithematic3{
    public static void main(String[] args) {
       System.out.println( " welcome to our calculator\n");

       Scanner input = new Scanner(System.in);
       System.out.println("Enter the first nunber :");
       float firstNum = input.nextFloat();
       System.out.println("Enter the second number");
       float secondNum = input.nextFloat();
       float product= firstNum*secondNum;
       System.out.println(" Value of product is:"+product);
    }
}