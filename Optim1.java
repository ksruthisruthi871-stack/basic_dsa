public class Optim1 {
     public static void main(String[] args) {
        int num = 12321;
        int temp = num;
        boolean palindrome = true;

        if (temp < 0) {
            palindrome = false;
        }

        while (temp >= 10 && palindrome) {
            int last = temp % 10;

            int divisor = 1;
            while (temp / divisor >= 10) {
                divisor = divisor * 10;
            }

            int first = temp / divisor;

            if (first != last) {
                palindrome = false;
            }

            temp = (temp % divisor) / 10;
        }

        if (palindrome)
            System.out.println("Palindrome");
        else
            System.out.println("Not Palindrome");
    }
    
}
