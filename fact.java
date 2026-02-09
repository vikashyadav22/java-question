import java.util.Scanner;

  class fact {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);

        // Taking input
        System.out.print("Enter value of N: ");
        int N = sc.nextInt();

        System.out.print("Enter value of M: ");
        int M = sc.nextInt();

        // Factorials
        long factN = 1;
        long factM = 1;

        int i = N;
        int j = M;

        // Factorial of N using do-while loop
        if (N == 0) {
            factN = 1;
        } else {
            do {
                factN *= i;
                i--;
            } while (i > 0);
        }

        // Factorial of M using do-while loop
        if (M == 0) {
            factM = 1;
        } else {
            do {
                factM *= j;
                j--;
            } while (j > 0);
        }

        // Output
        System.out.println("Factorial of N = " + factN);
        System.out.println("Factorial of M = " + factM);

        sc.close();
    }
}
