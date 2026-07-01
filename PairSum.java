import java.util.Scanner;

public class PairSum {

    public static void main(String[] args) {
        Scanner scanner = new Scanner(System.in);

        // Step 1: Get array size from user
        System.out.print("Enter the number of elements: ");
        int size = scanner.nextInt();

        // Step 2: Create the array
        int[] array = new int[size];

        // Step 3: Get each element from user
        System.out.println();
        for (int i = 0; i < size; i++) {
            System.out.print("Enter element " + (i + 1) + ": ");
            array[i] = scanner.nextInt();
        }

        // Step 4: Get the target sum from user
        System.out.println();
        System.out.print("Enter target sum: ");
        int target = scanner.nextInt();
        System.out.println();

        // Step 5: Brute Force search for a pair
        boolean found = false;

        for (int i = 0; i < array.length - 1; i++) {
            for (int j = i + 1; j < array.length; j++) {
                if (array[i] + array[j] == target) {
                    System.out.println("===== Pair Found =====");
                    System.out.println("Index " + i + " and Index " + j);
                    System.out.println("Values: " + array[i] + " and " + array[j]);
                    System.out.println("Equation: " + array[i] + " + " + array[j] + " = " + target);
                    found = true;
                    break;
                }
            }
            if (found) break;
        }

        // Step 6: If no pair found
        if (!found) {
            System.out.println("No pair found that adds up to " + target);
        }

        scanner.close();
    }
}