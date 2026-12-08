public class Optim21 {
        public static void main(String[] args) {
        String str = "swiss";

        int[] frequency = new int[256];

        for (int i = 0; i < str.length(); i++) {
            frequency[str.charAt(i)]++;
        }

        boolean found = false;

        for (int i = 0; i < str.length(); i++) {
            char ch = str.charAt(i);

            if (frequency[ch] == 1) {
                System.out.println("First non-repeating character = " + ch);
                found = true;
                break;
            }
        }

        if (!found) {
            System.out.println("No non-repeating character");
        }
    }

    
}
