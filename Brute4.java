public class Brute4 {
     public static void main(String[] args) {
        int num = 153;
        int temp = num;
        int[] digits = new int[10];
        int count = 0;

        while (temp > 0) {
            digits[count] = temp % 10;
            count++;
            temp = temp / 10;
        }

        int sum = 0;

        for (int i = 0; i < count; i++) {
            int power = 1;

            for (int j = 1; j <= count; j++) {
                power = power * digits[i];
            }

            sum = sum + power;
        }

        if (sum == num)
            System.out.println("Armstrong number");
        else
            System.out.println("Not an Armstrong number");
    }
}
