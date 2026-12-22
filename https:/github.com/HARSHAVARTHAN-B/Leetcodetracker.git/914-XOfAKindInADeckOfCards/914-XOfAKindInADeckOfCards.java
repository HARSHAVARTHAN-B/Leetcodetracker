// Last updated: 12/22/2026, 2:24:06 PM
import java.util.HashMap;

class Solution {
    public boolean hasGroupsSizeX(int[] deck) {
        HashMap<Integer, Integer> map = new HashMap<>();

        // Count the frequency of each card
        for (int card : deck) {
            map.put(card, map.getOrDefault(card, 0) + 1);
        }

        int gcd = 0;

        // Find GCD of all frequencies
        for (int count : map.values()) {
            gcd = gcd(gcd, count);
        }

        return gcd >= 2;
    }

    // Euclidean Algorithm for GCD
    private int gcd(int a, int b) {
        while (b != 0) {
            int temp = b;
            b = a % b;
            a = temp;
        }
        return a;
    }
}