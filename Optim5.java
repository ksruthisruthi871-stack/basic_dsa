import java.util.HashSet;

public class Optim5 {
    public static void main(String[] args) {
        int[] arr = {10, 20, 30, 20, 40};
        HashSet<Integer> set = new HashSet<>();
        boolean duplicate = false;

        for (int i = 0; i < arr.length; i++) {
            if (set.contains(arr[i])) {
                duplicate = true;
                break;
            }

            set.add(arr[i]);
        }

        if (duplicate)
            System.out.println("Duplicate elements found");
        else
            System.out.println("No duplicate elements");
    }
    
}
