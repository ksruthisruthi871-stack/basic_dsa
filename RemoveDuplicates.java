import java.util.Scanner;

public class RemoveDuplicates {
      public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);

        System.out.print("Enter array size: ");
        int n = sc.nextInt();

        int[] arr = new int[n];

        System.out.println("Enter array elements:");
        for (int i = 0; i < n; i++) {
            arr[i] = sc.nextInt();
        }

        int[] unique = new int[n];
        int count = 0;

        for (int i = 0; i < n; i++) {
            boolean exists = false;

            for (int j = 0; j < count; j++) {
                if (arr[i] == unique[j]) {
                    exists = true;
                    break;
                }
            }

            if (!exists) {
                unique[count] = arr[i];
                count++;
            }
        }

        System.out.println("Array after removing duplicates:");

        for (int i = 0; i < count; i++) {
            System.out.print(unique[i] + " ");
        }
    }
}
