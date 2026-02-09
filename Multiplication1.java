import java.util.Scanner;
 public class Multiplication1{
    public static void main(String[] args) {
        System.out.println("welcome to mu second  multiplication table");
        Scanner scanner = new Scanner(System.in);
System.out.println("Enter the number");
int num = scanner.nextInt();
multiplicationTable( num);

    }
    public static void multiplicationTable( int num) {
int i =  1;
while(i<=10){
    System.out.println( +num*i);
i++;
}
    }
    


    }
