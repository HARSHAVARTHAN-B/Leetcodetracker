// Last updated: 12/22/2026, 2:21:56 PM
class Solution {
    public long maximumSubarraySum(int[] nums, int k) {
        int n = nums.length;
        long sum = 0;
        Map<Long, Long> map = new HashMap<>();
        long ans = Long.MIN_VALUE;
        sum=0;
        for(int i=0; i<n; i++) {
            int num = nums[i];
            sum+= num;
            long key = num+k;
            if(map.containsKey(key)) {
                ans = Math.max(ans, sum - map.get(key));
            }
            key = num-k;
            if(map.containsKey(key)) {
                ans = Math.max(ans, sum - map.get(key));
            }
            key = num;
            if(!map.containsKey(key)) map.put(key, sum-num);
            else {
                long f = map.get(key);
                if(sum-num < f) map.put(key, sum-num);
            }
        }
        return ans == Long.MIN_VALUE ? 0 : ans;
    }
}