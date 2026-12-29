class Solution {
    public int findKOr(int[] nums, int k) {
        int ans = 0;
        
        // Check each bit position from 0 to 31
        for (int i = 0; i < 32; i++) {
            int count = 0;
            
            for (int num : nums) {
                // Shift 'num' right by 'i' and check if the last bit is 1
                if (((num >> i) & 1) == 1) {
                    count++;
                }
            }
            
            // If at least k numbers have a 1 at this position, turn this bit on in ans
            if (count >= k) {
                ans |= (1 << i);
            }
        }
        
        return ans;
    }
}