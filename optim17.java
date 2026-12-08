public class optim17 {
      public static void main(String[] args) {
        int[] arr = {10, 20, 30, 40, 50};

        int largest = Integer.MIN_VALUE;
        int second = Integer.MIN_VALUE;

        for (int i = 0; i < arr.length; i++) {
            if (arr[i] > largest) {
                second = largest;
                largest = arr[i];
            } else if (arr[i] > second) {
                second = arr[i];
            }
        }

        System.out.println("Maximum pair sum = " + (largest + second));
    }
    
}
