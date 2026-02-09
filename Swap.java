import java.util.Scanner;
class Swap{
    public static void main(String[] args) {
      System.out.println("Hello coder! Swap two number");
      Scanner input= new Scanner(System.in);
      System.out.println("Welcome t Swapping station\n");
      System.out.println("Enter Value of A");
      int a= input.nextInt();
      System.out.println("Enter Value of B");
      int b =input.nextInt();
      int c = a;
      a=b;
      b=c;
      System.out.println("Swapping done");
      System.out.println("Value of a is :"+ a);
      System.out.println("Value of b is :"+b);
}
}
