import java.util.Scanner;
class Check3{
    public static void main( String[] vikash){
        System.out.println(" To check greatest of three");
        Scanner input = new Scanner(System.in);

      int a = input.nextInt();
      int b = input.nextInt();
      int c = input.nextInt();
      if(a>b&& a>c ){
        System.out.println("a is greatest number :" +a);
      }
      else if(b>c&&b>a){
        System.out.println("b is greatest number: "+b);
      }
      else{
        System.out.println("c is greatest number: "+c);
      }
      
        
    }
}