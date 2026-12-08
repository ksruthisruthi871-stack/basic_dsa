import java.util.HashSet;

public class Optim13 {
    public static void main(String[] args) {
        int[] arr1 = {1, 2, 3, 4};
        int[] arr2 = {3, 4, 5, 6};

        HashSet<Integer> set = new HashSet<>();
        HashSet<Integer> printed = new HashSet<>();

        for (int i = 0; i < arr1.length; i++) {
            set.add(arr1[i]);
        }

        System.out.println("Intersection:");

        for (int i = 0; i < arr2.length; i++) {
            if (set.contains(arr2[i]) && printed.add(arr2[i])) {
                System.out.print(arr2[i] + " ");
            }
        }
    }
}
