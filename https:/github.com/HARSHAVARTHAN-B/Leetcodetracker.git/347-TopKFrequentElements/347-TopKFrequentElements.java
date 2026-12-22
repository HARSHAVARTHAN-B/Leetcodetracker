// Last updated: 12/22/2026, 2:26:42 PM
import java.util.*;

class Solution {
    public int[] topKFrequent(int[] nums, int k) {

        HashMap<Integer, Integer> map = new HashMap<>();               // Step 1: Count frequency

        for (int num : nums) {
            map.put(num, map.getOrDefault(num, 0) + 1);
        }

        PriorityQueue<Integer> pq =
            new PriorityQueue<>((a, b) -> map.get(a) - map.get(b));   // Step 2: Create Min Heap

        for (int num : map.keySet()) {                                // Step 3: Add elements to heap
            pq.offer(num);

            if (pq.size() > k) {
                pq.poll();
            }
        }

        int[] result = new int[k];                                    // Step 4: Store result

        for (int i = 0; i < k; i++) {
            result[i] = pq.poll();
        }

        return result;
    }
}