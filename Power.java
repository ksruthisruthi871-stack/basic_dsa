public class Power {
     public static void main(String[] args) {
        int num = 16;
        int temp = num;

        while (temp > 1 && temp % 2 == 0) {
            temp = temp / 2;
        }

        if (num > 0 && temp == 1) {
            System.out.println(num + " is a power of 2");
        } else {
            System.out.println(num + " is not a power of 2");
        }
    }
}
