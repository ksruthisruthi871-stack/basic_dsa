public class Brute3 {
     public static void main(String[] args) {
        int num = 5832;
        int temp = num;
        int[] digits = new int[10];
        int count = 0;

        while (temp > 0) {
            digits[count] = temp % 10;
            count++;
            temp = temp / 10;
        }

        int largest = digits[0];

        for (int i = 1; i < count; i++) {
            if (digits[i] > largest) {
                largest = digits[i];
            }
        }

        System.out.println("Largest digit = " + largest);
    }
}
