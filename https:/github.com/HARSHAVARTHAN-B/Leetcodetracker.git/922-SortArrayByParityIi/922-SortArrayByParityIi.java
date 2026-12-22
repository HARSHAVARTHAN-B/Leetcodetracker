// Last updated: 12/22/2026, 2:24:01 PM
class Solution {
    public int[] sortArrayByParityII(int[] nums) {
        int i = 0;
        int j = 0;
        int k = 1;
        int[] ans = new int[nums.length];

        while (i < nums.length) {
            if (nums[i] % 2 == 0) {
                ans[j] = nums[i];
                j += 2;
            } else {
                ans[k] = nums[i];
                k += 2;
            }
            i++;
        }

        return ans;
    }
}