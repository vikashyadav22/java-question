import java.util.Scanner;
class Check2{
    public static void main(String args[]){
 System.out.println(" To check odd or even ");
 Scanner input = new Scanner(System.in);
 int num = input.nextInt();
 if(num%2==0){
    System.out.println(" num is even :" +num);
 }
 else { 
    System.out.println(" num is odd :" +num);
 }
    }
}