import java.util.Scanner;

public class WEEK78PROBS {

    public static int sumRecursive(int n) {
        if (n <= 1) {
            return n;
        }
        return n + sumRecursive(n - 1);
    }

    public static int sumFormula(int n) {
        return n * (n + 1) / 2;
    }

    public static void main(String[] args) {
        Scanner input = new Scanner(System.in);

        int number = input.nextInt();

        if (number < 1) {
            System.out.println(number + " is not a Natural number");
        } else {
            int recursiveResult = sumRecursive(number);
            int formulaResult   = sumFormula(number);

            System.out.println("Sum using Recursion: " + recursiveResult);
            System.out.println("Sum using Formula:   " + formulaResult);
            System.out.println("Both results match:  " + (recursiveResult == formulaResult));
        }

        input.close();
    }
}