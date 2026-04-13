import java.util.Scanner;

public class WEEK78PROBS {

    public static int calculateHandshakes(int numberOfStudents) {
        return (numberOfStudents * (numberOfStudents - 1)) / 2;
    }

    public static void main(String[] args) {
        Scanner input = new Scanner(System.in);

        int numberOfStudents = input.nextInt();

        int maxHandshakes = calculateHandshakes(numberOfStudents);

        System.out.println("The maximum number of handshakes among "
                + numberOfStudents + " students is " + maxHandshakes);

        input.close();
    }
}
