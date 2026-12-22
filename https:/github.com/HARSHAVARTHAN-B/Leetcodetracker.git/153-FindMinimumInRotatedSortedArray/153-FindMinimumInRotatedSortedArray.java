// Last updated: 12/22/2026, 2:28:54 PM
class Solution {
    public int findMin(int[] nums) {
        int lt = 0, rt = nums.length - 1;
        int mid = 0;
        int min = Integer.MAX_VALUE;

        while (lt <= rt) {
            mid = (lt + rt) / 2;

            if (nums[mid] <= nums[rt]) {
                min = Math.min(min, nums[mid]);
                rt = mid - 1;
            } else {
                lt = mid + 1;
            }
        }

        return min;
    }
}