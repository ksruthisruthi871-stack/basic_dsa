public class Brute23 {
      public static void main(String[] args) {
        String str = "programming";
        String result = "";

        for (int i = 0; i < str.length(); i++) {
            boolean found = false;

            for (int j = 0; j < i; j++) {
                if (str.charAt(i) == str.charAt(j)) {
                    found = true;
                    break;
                }
            }

            if (!found) {
                result = result + str.charAt(i);
            }
        }

        System.out.println("After removing duplicates = " + result);
    }
}
