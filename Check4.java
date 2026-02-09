import java.util.Scanner;
class Check4{
public static void main(String[] args) {
   System.out.println(" To check the given number is positive or negative using bitwise operator") ;
   Scanner input = new Scanner(System.in);
   int num = input.nextInt();
  if((num & 1) ==1){
    System.out.println(" num is odd :"+num);
  }
  else{
    System.out.println("num is even :" +num);
  }

   }
}

