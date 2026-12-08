import java.util.HashSet;

public class Optim15 {
       public static void main(String[] args) {
        int[] arr = {2, 7, 11, 15};
        int target = 9;

        HashSet<Integer> set = new HashSet<>();
        boolean found = false;

        for (int i = 0; i < arr.length; i++) {
            int complement = target - arr[i];

            if (set.contains(complement)) {
                System.out.println(complement + " + " + arr[i] + " = " + target);
                found = true;
                break;
            }

            set.add(arr[i]);
        }

        if (!found) {
            System.out.println("Pair not found");
        }
    }
    
}
