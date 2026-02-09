import java.util.Scanner;
class Check{
    public static void main(String... args){
 System.out.println(" check given no is positive, negative, zero");
 Scanner input = new Scanner(System.in);
 int num = input.nextInt();
 if(num>0){
    System.out.println(" num is positive :" +num);
 }
  else if(num<0) {
    System.out.println(" num is negative :" +num);
 }
 else {
    System.out.println( " num is zero " +num);
 }

    }
}

