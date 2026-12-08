import java.util.HashSet;

public class Optim16 {
     public static void main(String[] args) {
        int[] arr = {1, 5, 3, 4, 2};
        int k = 2;

        HashSet<Integer> set = new HashSet<>();
        boolean found = false;

        for (int i = 0; i < arr.length; i++) {
            if (set.contains(arr[i] - k) ||
                set.contains(arr[i] + k)) {
                found = true;
                break;
            }

            set.add(arr[i]);
        }

        if (found)
            System.out.println("Pair with difference " + k + " found");
        else
            System.out.println("Pair not found");
    }
    
}
