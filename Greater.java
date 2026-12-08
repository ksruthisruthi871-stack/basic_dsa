public class Greater {
    public static void main(String[] args) {
        int[] arr = {10, 25, 30, 15, 40};
        int num = 20;
        int count = 0;

        for (int i = 0; i < arr.length; i++) {
            if (arr[i] > num) {
                count++;
            }
        }

        System.out.println("Count = " + count);
    }
}
