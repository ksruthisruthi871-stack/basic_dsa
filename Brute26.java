public class Brute26 {
    public static void main(String[] args) {
        int a = 12;
        int b = 18;

        int lcm = 0;

        for (int i = 1; i <= a; i++) {
            for (int j = 1; j <= b; j++) {
                if (a * i == b * j) {
                    lcm = a * i;
                    break;
                }
            }

            if (lcm != 0) {
                break;
            }
        }

        System.out.println("LCM = " + lcm);
    }
    
}
