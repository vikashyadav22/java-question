import java.util.Scanner;
class Arithematic2{
    public static void main(String[] args){
        Scanner input= new Scanner(System.in);
        System.out.println("Enter the first number :");
        int first= input.nextInt();
        System.out.println("Enter the second number");
        int second= input.nextInt();

        int add= first + second;
        int mul = first* second;
        int sub = first-second;
        int div = first/second;
        int mod = first%second;
        
        System.out.println(" Addition :"+add);
         System.out.println(" Multiplication :" +mul);
          System.out.println(" Subtration :" + sub);
           System.out.println(" Division: " +div);
            System.out.println( " Modulus :"+ mod);

    }          
}