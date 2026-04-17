import java.util.Scanner;

class FriendsComparison {
    public static void main(String[] args) {

        Scanner input = new Scanner(System.in);

        String[] names = {"Amar", "Akbar", "Anthony"};
        int size = names.length;

        int[] ages = new int[size];
        double[] heights = new double[size];

        for (int i = 0; i < size; i++) {

            System.out.print("Enter age of " + names[i] + ": ");
            int age = input.nextInt();

            System.out.print("Enter height of " + names[i] + ": ");
            double height = input.nextDouble();

            if (age <= 0 || height <= 0) {
                System.out.println("Invalid input. Enter again.");
                i--;
                continue;
            }

            ages[i] = age;
            heights[i] = height;
        }

        int youngestIndex = 0;
        int tallestIndex = 0;

        for (int i = 1; i < size; i++) {

            if (ages[i] < ages[youngestIndex]) {
                youngestIndex = i;
            }

            if (heights[i] > heights[tallestIndex]) {
                tallestIndex = i;
            }
        }

        System.out.println("Youngest Friend: " + names[youngestIndex]);
        System.out.println("Tallest Friend: " + names[tallestIndex]);

        input.close();
    }
}