import java.util.Scanner;
class Swap3{
    public static void main(String[] args){
        System.out.println(" welcome at Swapping Station");
        Scanner input = new Scanner(System.in);
        System.out.println("Enter the value of A");
        int A = input.nextInt();
        System.out.println("Enter the value of B");
        int B= input.nextInt();
        int C;
        C=A;
        A=B;
        B=C;
        System.out.println("Swapping done");
        System.out.println(" Value of A is :"+A);
        System.out.println("Value of B is :"+B);
    }
}