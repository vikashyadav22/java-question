import java.util.Scanner;
class Perimeter{
    public static void main(String args[]){
        Scanner input = new Scanner(System.in);
        System.out.println(" Calculate the perimeter of rectangle\n");
        System.out.println("Enter the value of A");
        int A= input.nextInt();
        System.out.println("Enter the value of B");
        int B = input.nextInt();
        System.out.println("Enter the value of C");
        int C = input.nextInt();
        System.out.println("Enter the value of D");
        int D = input.nextInt();
        int perimeter = A+B+C+D;
        System.out.println(" Value of perimeter is :" +perimeter);



    }
}