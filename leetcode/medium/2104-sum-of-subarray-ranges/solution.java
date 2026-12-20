class Solution {
    public long subArrayRanges(int[] nums) {
        int n = nums.length;
        long ans = 0;

        for (int left = 0; left < n; left++) {
            int curMin = nums[left];
            int curMax = nums[left];

            for (int right = left; right < n; right++) {
                curMin = Math.min(curMin, nums[right]);
                curMax = Math.max(curMax, nums[right]);
                ans += (long) curMax - curMin;
            }
        }
        return ans;
    }
}