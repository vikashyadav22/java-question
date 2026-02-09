import java.util.Scanner;
class bitwiseor{
    public static void main(String[] args){
        System.out.println("Showcasing bitwise OR operator ");
        Scanner input = new Scanner(System.in);
        System.out.println(" Pleaes enter the first number");
        int first = input.nextInt();
        System.out.println("Please enter the second number");
        int second = input.nextInt();
        int result = first | second;
        System.out.println("Result is :"+result);
            }
}