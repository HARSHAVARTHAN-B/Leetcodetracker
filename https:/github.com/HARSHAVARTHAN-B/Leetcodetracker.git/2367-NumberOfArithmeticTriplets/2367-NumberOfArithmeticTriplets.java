// Last updated: 12/22/2026, 2:22:20 PM
import java.util.HashSet;
import java.util.Set;

class Solution {
    public int arithmeticTriplets(int[] nums, int diff) {
        Set<Integer> seen = new HashSet<>();
        for (int x : nums) {
            seen.add(x);
        }

        int count = 0;
        for (int x : nums) {
            if (seen.contains(x + diff) && seen.contains(x + 2 * diff)) {
                count++;
            }
        }

        return count;
    }
}