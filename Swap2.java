import java.util.Scanner;
class Swap2{
    public static void main(String[]args){
        System.out.println(" Welcome to Swapping station");
        Scanner input= new Scanner(System.in);
        System.out.println(" Enter the value of A");
        int A =input.nextInt();
        System.out.println("Enter the value of B");
        int B= input.nextInt();
         int C=A;
        A=B;
        B=C;
        System.out.println(" Swapping is done");
        System.out.println("Value of A:"+A);
        System.out.println("Value of B :"+B);
    }
    }