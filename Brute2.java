public class Brute2 {
    public static void main(String[] args) {
        int num = 4826;
        String str = "" + num;
        int sum = 0;

        for (int i = 0; i < str.length(); i++) {
            sum = sum + (str.charAt(i) - '0');
        }

        System.out.println("Sum of digits = " + sum);
    }
}
