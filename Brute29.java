public class Brute29 {
     public static void main(String[] args) {
        int n = 16;
        int temp = n;
        boolean power = true;

        if (n <= 0) {
            power = false;
        }

        while (temp > 1 && power) {
            if (temp % 2 != 0) {
                power = false;
                break;
            }

            temp = temp / 2;
        }

        if (power)
            System.out.println(n + " is a power of 2");
        else
            System.out.println(n + " is not a power of 2");
    }
}
