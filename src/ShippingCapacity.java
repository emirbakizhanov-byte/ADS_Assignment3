import java.util.Scanner;

public class ShippingCapacity {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        int n = sc.nextInt();
        int[] weights = new int[n];
        int maxWeight = 0;
        int totalWeight = 0;

        for (int i = 0; i < n; i++) {
            weights[i] = sc.nextInt();
            maxWeight = Math.max(maxWeight, weights[i]);
            totalWeight += weights[i];
        }
        int days = sc.nextInt();


        int low = maxWeight;
        int high = totalWeight;

        while (low < high) {
            int mid = low + (high - low) / 2;
            if (canShip(weights, days, mid)) {
                high = mid;
            } else {
                low = mid + 1;
            }
        }
        System.out.println(low);
    }


    private static boolean canShip(int[] weights, int days, int capacity) {
        int currentDays = 1;
        int currentLoad = 0;
        for (int w : weights) {
            if (currentLoad + w > capacity) {
                currentDays++;
                currentLoad = w;
            } else {
                currentLoad += w;
            }
        }
        return currentDays <= days;
    }
}