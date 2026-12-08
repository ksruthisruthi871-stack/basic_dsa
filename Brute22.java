public class Brute22 {
     public static void main(String[] args) {
        String str = "education";
        int count = 0;

        char[] vowels = {'a', 'e', 'i', 'o', 'u'};

        for (int i = 0; i < str.length(); i++) {
            for (int j = 0; j < vowels.length; j++) {
                if (str.charAt(i) == vowels[j]) {
                    count++;
                    break;
                }
            }
        }

        System.out.println("Vowel count = " + count);
    }
    
}
