import java.util.Scanner;

public class MaximumDifference {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);

        System.out.print("Enter array size: ");
        int n = sc.nextInt();

        int[] arr = new int[n];

        System.out.println("Enter array elements:");
        for (int i = 0; i < n; i++) {
            arr[i] = sc.nextInt();
        }

        if (n < 2) {
            System.out.println("Maximum difference does not exist");
            return;
        }

        int min = arr[0];
        int maxDifference = Integer.MIN_VALUE;

        for (int i = 1; i < n; i++) {
            int difference = arr[i] - min;

            if (difference > maxDifference) {
                maxDifference = difference;
            }

            if (arr[i] < min) {
                min = arr[i];
            }
        }

        if (maxDifference <= 0) {
            System.out.println("No positive difference exists");
        } else {
            System.out.println("Maximum difference = " + maxDifference);
        }
    }
}
