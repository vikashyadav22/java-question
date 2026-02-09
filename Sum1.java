import java.util.Scanner;
class Sum1{
    public static void main(String[] args){
        System.out.println("Welcome at my Calculator");
        Scanner input= new Scanner( System.in);
        System.out.println(" Enter the FirstNum");
        int firstNum =input .nextInt();
        System.out.println("Enter the secondNum");
        int secondNum = input.nextInt();
        int sum= firstNum + secondNum;
        System.out.println(" Sum of firstNum and secondNum is :"+sum);


    }
}