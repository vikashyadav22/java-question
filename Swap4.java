import java.util.Scanner;
class Swap4{
    public static void main(String[] args){
        System.out.println(" welcome to Swapping Station");
        Scanner input= new Scanner( System.in);
        System.out.println("Enter the value of A");
        int A = input.nextInt();
        System.out.println("Enter the value of B");
        int B = input.nextInt();
        int C;
        C= B;
        B=A;
        A=C;
        System.out.println("Swapping is done");
        System.out.println(" value of A is :"+A);
        System.out.println("value of B is :"+B);

    }
}