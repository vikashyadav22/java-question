import java.util.Scanner;
class Leap{
    public static void main(String[] args){
        Scanner input = new Scanner(System.in);
        System.out.println("To check given year is leap year or not :");
        int year = input.nextInt();
        if(year%4==0 && year%100!=0){
System.out.println("The given year is leap year" +year);
        }
        else if(year%400==0){
            System.out.println("The given year is leap year :"+year);

        }
        else {
            System.out.println(" The given year is not a leap year :"+year);
        }
    }
}