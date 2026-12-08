public class Brute17 {
     public static void main(String[] args) {
        int[] arr = {10, 20, 30, 40, 50};
        int maxSum = Integer.MIN_VALUE;

        for (int i = 0; i < arr.length; i++) {
            for (int j = i + 1; j < arr.length; j++) {
                int sum = arr[i] + arr[j];

                if (sum > maxSum) {
                    maxSum = sum;
                }
            }
        }

        System.out.println("Maximum pair sum = " + maxSum);
    }
    
}
