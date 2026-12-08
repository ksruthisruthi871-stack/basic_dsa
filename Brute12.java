public class Brute12 {
    public static void main(String[] args) {
        int[] arr = {1, 1, 2, 2, 3, 4, 4};
        int[] result = new int[arr.length];
        int count = 0;

        for (int i = 0; i < arr.length; i++) {
            boolean found = false;

            for (int j = 0; j < count; j++) {
                if (result[j] == arr[i]) {
                    found = true;
                    break;
                }
            }

            if (!found) {
                result[count] = arr[i];
                count++;
            }
        }

        for (int i = 0; i < count; i++) {
            System.out.print(result[i] + " ");
        }
    }
    
}
