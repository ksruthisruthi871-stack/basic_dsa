public class Brute16 {
        public static void main(String[] args) {
        int[] arr = {1, 5, 3, 4, 2};
        int k = 2;
        boolean found = false;

        for (int i = 0; i < arr.length; i++) {
            for (int j = i + 1; j < arr.length; j++) {
                int difference = arr[i] - arr[j];

                if (difference < 0) {
                    difference = -difference;
                }

                if (difference == k) {
                    found = true;
                    break;
                }
            }

            if (found) {
                break;
            }
        }

        if (found)
            System.out.println("Pair with difference " + k + " found");
        else
            System.out.println("Pair not found");
    }
    
}
