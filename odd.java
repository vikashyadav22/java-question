import java.util.Scanner;
class odd{
    public static void main(String[] args) {
        System.out.println(" welcome to coding world!");
Scanner input = new Scanner(System.in);
System.out.println("Enter your number:");
int  num = input.nextInt();
int sum = oddSum(num);
System.out.println("OddSum till " + num + "is :" +sum);

    }
    public static int oddSum(int num){
int sum = 0;
int i = 1;
while (i<=num){
    sum += i;
    i += 2;
}

   return sum; 

}
    }
