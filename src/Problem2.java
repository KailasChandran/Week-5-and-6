import java.util.Scanner;

class NumberCheckArray {
    public static void main(String[] args) {

        try (Scanner input = new Scanner(System.in)) {

            int[] numbers = new int[5];

            for (int i = 0; i < numbers.length; i++) {
                System.out.print("Enter number " + (i + 1) + ": ");
                numbers[i] = input.nextInt();
            }

            for (int i = 0; i < numbers.length; i++) {
                if (numbers[i] > 0) {
                    if (numbers[i] % 2 == 0) {
                        System.out.println(numbers[i] + " is Positive and Even");
                    } else {
                        System.out.println(numbers[i] + " is Positive and Odd");
                    }
                } else if (numbers[i] < 0) {
                    System.out.println(numbers[i] + " is Negative");
                } else {
                    System.out.println(numbers[i] + " is Zero");
                }
            }

            int first = numbers[0];
            int last = numbers[numbers.length - 1];

            if (first == last) {
                System.out.println("First and Last are Equal");
            } else if (first > last) {
                System.out.println("First is Greater than Last");
            } else {
                System.out.println("First is Less than Last");
            }
        }
    }
}