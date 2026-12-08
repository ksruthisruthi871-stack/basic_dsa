import java.util.HashMap;

public class Optim8 {
    public static void main(String[] args) {
        int[] arr = {10, 20, 30, 20, 10};

        HashMap<Integer, Integer> map = new HashMap<>();

        for (int i = 0; i < arr.length; i++) {
            int value = arr[i];
            map.put(value, map.getOrDefault(value, 0) + 1);
        }

        boolean found = false;

        for (int i = 0; i < arr.length; i++) {
            if (map.get(arr[i]) > 1) {
                System.out.println("First repeating element = " + arr[i]);
                found = true;
                break;
            }
        }

        if (!found) {
            System.out.println("No repeating element");
        }
    }
}
