import java.util.Scanner;

public class WEEK78PROBS {

    public static int checkSign(int number) {
        if (number < 0) {
            return -1;
        } else if (number > 0) {
            return 1;
        } else {
            return 0;
        }
    }

    public static void main(String[] args) {
        Scanner input = new Scanner(System.in);

        int number = input.nextInt();

        int result = checkSign(number);

        if (result == 1) {
            System.out.println(number + " is a Positive number");
        } else if (result == -1) {
            System.out.println(number + " is a Negative number");
        } else {
            System.out.println(number + " is Zero");
        }

        input.close();
    }
}