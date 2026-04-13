import java.util.Scanner;

public class WEEK78PROBS {

    public static int countDigits(int number) {
        int count = 0;
        int temp  = Math.abs(number);
        if (temp == 0) return 1;
        while (temp != 0) {
            count++;
            temp /= 10;
        }
        return count;
    }

    public static int[] getDigits(int number) {
        int count      = countDigits(number);
        int[] digits   = new int[count];
        int temp       = Math.abs(number);

        for (int i = count - 1; i >= 0; i--) {
            digits[i] = temp % 10;
            temp      /= 10;
        }
        return digits;
    }

    public static boolean isDuckNumber(int[] digits) {
        for (int digit : digits) {
            if (digit != 0) {
                return true;
            }
        }
        return false;
    }

    public static boolean isArmstrongNumber(int number, int[] digits) {
        int count      = digits.length;
        double sum     = 0;
        for (int digit : digits) {
            sum += Math.pow(digit, count);
        }
        return sum == Math.abs(number);
    }

    public static int[] findLargestTwo(int[] digits) {
        int largest       = Integer.MIN_VALUE;
        int secondLargest = Integer.MIN_VALUE;

        for (int digit : digits) {
            if (digit > largest) {
                secondLargest = largest;
                largest       = digit;
            } else if (digit > secondLargest && digit != largest) {
                secondLargest = digit;
            }
        }
        return new int[]{largest, secondLargest};
    }

    public static int[] findSmallestTwo(int[] digits) {
        int smallest       = Integer.MAX_VALUE;
        int secondSmallest = Integer.MAX_VALUE;

        for (int digit : digits) {
            if (digit < smallest) {
                secondSmallest = smallest;
                smallest       = digit;
            } else if (digit < secondSmallest && digit != smallest) {
                secondSmallest = digit;
            }
        }
        return new int[]{smallest, secondSmallest};
    }

    public static void main(String[] args) {
        Scanner input = new Scanner(System.in);

        int number = input.nextInt();

        int[] digits = getDigits(number);
        System.out.print("Digits of " + number + ": ");
        for (int d : digits) {
            System.out.print(d + " ");
        }
        System.out.println();

        System.out.println("Count of digits: " + countDigits(number));
        System.out.println("Is Duck Number: " + isDuckNumber(digits));

        System.out.println("Is Armstrong Number: " + isArmstrongNumber(number, digits));

        int[] largestTwo = findLargestTwo(digits);
        System.out.println("Largest digit: "        + largestTwo[0]);
        System.out.println("Second Largest digit: " + largestTwo[1]);

        int[] smallestTwo = findSmallestTwo(digits);
        System.out.println("Smallest digit: "        + smallestTwo[0]);
        System.out.println("Second Smallest digit: " + smallestTwo[1]);

        input.close();
    }
}