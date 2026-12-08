import java.util.HashMap;

public class Optim9 {
    public static void main(String[] args) {
        int[] arr = {10, 20, 10, 30, 10, 20};

        HashMap<Integer, Integer> map = new HashMap<>();

        for (int i = 0; i < arr.length; i++) {
            int value = arr[i];
            map.put(value, map.getOrDefault(value, 0) + 1);
        }

        int target1 = 10;
        int target2 = 20;

        System.out.println("Frequency of " + target1 + " = " +
                map.getOrDefault(target1, 0));

        System.out.println("Frequency of " + target2 + " = " +
                map.getOrDefault(taBrute10.javarget2, 0));
    }
}
