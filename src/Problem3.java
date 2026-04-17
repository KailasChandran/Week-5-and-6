import java.util.Scanner;

class MultiplicationTable {
    public static void main(String[] args) {

        try (Scanner input = new Scanner(System.in)) {

            System.out.print("Enter a number: ");
            int number = input.nextInt();

            if (number <= 0) {
                System.out.println("Invalid number");
                System.exit(0);
            }

            int[] table = new int[10];

            for (int i = 0; i < table.length; i++) {
                table[i] = number * (i + 1);
            }

            for (int i = 0; i < table.length; i++) {
                System.out.println(number + " * " + (i + 1) + " = " + table[i]);
            }
        }
    }
}