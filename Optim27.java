public class Optim27 {
     public static void main(String[] args) {
        int n = 28;
        int sum = 1;

        if (n <= 1) {
            sum = 0;
        } else {
            for (int i = 2; i * i <= n; i++) {
                if (n % i == 0) {
                    sum = sum + i;

                    if (i != n / i) {
                        sum = sum + (n / i);
                    }
                }
            }
        }

        if (sum == n)
            System.out.println("Perfect number");
        else
            System.out.println("Not a perfect number");
    }
    
}
