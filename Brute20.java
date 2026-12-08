public class Brute20 {
        public static void main(String[] args) {
        String s1 = "listen";
        String s2 = "silent";

        boolean anagram = true;

        if (s1.length() != s2.length()) {
            anagram = false;
        } else {
            for (int i = 0; i < s1.length(); i++) {
                char ch = s1.charAt(i);
                int count1 = 0;
                int count2 = 0;

                for (int j = 0; j < s1.length(); j++) {
                    if (s1.charAt(j) == ch) {
                        count1++;
                    }

                    if (s2.charAt(j) == ch) {
                        count2++;
                    }
                }

                if (count1 != count2) {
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
