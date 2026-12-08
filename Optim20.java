public class Optim20 {
     public static void main(String[] args) {
        String s1 = "listen";
        String s2 = "silent";

        int[] frequency = new int[256];
        boolean anagram = true;

        if (s1.length() != s2.length()) {
            anagram = false;
        } else {
            for (int i = 0; i < s1.length(); i++) {
                frequency[s1.charAt(i)]++;
                frequency[s2.charAt(i)]--;
            }

            for (int i = 0; i < 256; i++) {
                if (frequency[i] != 0) {
                    anagram = false;
                    break;
                }
            }
        }

        if (anagram)
            System.out.println("Anagram");
        else
            System.out.println("Not Anagram");
    }
}
