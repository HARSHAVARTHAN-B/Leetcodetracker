// Last updated: 12/22/2026, 2:22:01 PM
class Solution {
    public int maximumSetSize(int[] nums1, int[] nums2) {
        Set<Integer> set1 = toSet(nums1), set2 = toSet(nums2);
        int common = 0, m1 = set1.size(), m2 = set2.size(), n = nums1.length;
        for (int num : set1) {
            if (set2.contains(num)) common++;
        }
        int uniq1 = m1 - common, uniq2 = m2 - common;;
        if (uniq1 >= n / 2 && uniq2 >= n / 2) return n;
        if (uniq1 < n / 2 && uniq2 < n / 2) return Math.min(n, uniq1 + uniq2 + common);
        if (uniq1 < n / 2) return Math.min(n / 2, uniq1 + common) + n/2;
        return Math.min(n / 2, uniq2 + common) + n/2;
    }
    private Set<Integer> toSet(int[] arr) {
        Set<Integer> set = new HashSet();
        for (int num : arr) set.add(num);
        return set;
    }
}