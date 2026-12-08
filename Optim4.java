public class Optim4 {
        public static void main(String[] args) {
        int num = 153;
        int temp = num;
        int count = 0;
        int sum = 0;

        int t = num;

        while (t > 0) {
            count++;
            t = t / 10;
        }

        while (temp > 0) {
            int digit = temp % 10;
            sum = sum + (int) Math.pow(digit, count);
            temp = temp / 10;
        }

        if (sum == num)
            System.out.println("Armstrong number");
        else
            System.out.println("Not an Armstrong number");
    }
}
