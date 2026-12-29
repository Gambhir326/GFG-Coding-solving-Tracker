# Find the K-or of an Array

![Difficulty](https://img.shields.io/badge/Difficulty-Easy-green)

## Problem

You are given an integer array `nums`, and an integer `k`. Let's introduce  **K-or** operation by extending the standard bitwise OR. In K-or, a bit position in the result is set to `1` if at least `k` numbers in `nums` have a `1` in that position.

Return *the K-or of* `nums`.

 

Original
Java
 **Example 1:** 

 **Input:** 
int[] nums = new int[]{7, 12, 9, 8, 9, 15};
int k = 4;

 **Output:** 9

 **Explanation:** 

Represent numbers in binary:

 **Number** Bit 3	Bit 2	Bit 1	Bit 0
 **7** 0	1	1	1
 **12** 1	1	0	0
 **9** 1	0	0	1
 **8** 1	0	0	0
 **9** 1	0	0	1
 **15** 1	1	1	1
 **Result = 9** 1	0	0	1

Bit 0 is set in 7, 9, 9, and 15. Bit 3 is set in 12, 9, 8, 9, and 15. Only bits 0 and 3 qualify. The result is `(1001)2 = 9`.

 **Example 2:** 

 **Input:** 
int[] nums = new int[]{2, 12, 1, 11, 4, 5};
int k = 6;

 **Output:** 0

 **Explanation:** No bit appears as 1 in all six array numbers, as required for K-or with `k = 6`. Thus, the result is 0.

 **Example 3:** 

 **Input:** 
int[] nums = new int[]{10, 8, 5, 9, 11, 6, 8};
int k = 1;

 **Output:** 15

 **Explanation:** Since `k == 1`, the 1-or of the array is equal to the bitwise OR of all its elements. Hence, the answer is `10 OR 8 OR 5 OR 9 OR 11 OR 6 OR 8 = 15`.

 

 **Constraints:** 

- `1 <= nums.length <= 50`
- `0 <= nums[i] < 231`
- `1 <= k <= nums.length`

## Solution

**Language:** Java  
**Runtime:** 4 ms (beats 64.23%)  
**Memory:** 44.8 MB (beats 47.97%)  
**Submitted:** 2026-12-29T08:27:12.138Z  

```java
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
```

---

[View on LeetCode](https://leetcode.com/problems/find-the-k-or-of-an-array/)