# Valid Elements in an Array

![Difficulty](https://img.shields.io/badge/Difficulty-Easy-green)

## Problem

You are given an integer array `nums`.

An element `nums[i]` is considered **valid** if it satisfies **at least** one of the following conditions:

- It is **strictly greater** than every element to its left.
- It is **strictly greater** than every element to its right.

The first and last elements are always valid.

Return an array of all valid elements in the same order as they appear in `nums`.

 

Original
Java
 **Example 1:** 

 **Input:** nums = [1,2,4,2,3,2]

 **Output:** [1,2,4,3,2]

 **Explanation:** 

- `nums[0]` and `nums[5]` are always valid.
- `nums[1]` and `nums[2]` are strictly greater than every element to their left.
- `nums[4]` is strictly greater than every element to its right.
- Thus, the answer is `[1, 2, 4, 3, 2]`.

 **Example 2:** 

 **Input:** nums = [5,5,5,5]

 **Output:** [5,5]

 **Explanation:** 

- The first and last elements are always valid.
- No other elements are strictly greater than all elements to their left or to their right.
- Thus, the answer is `[5, 5]`.

 **Example 3:** 

 **Input:** nums = [1]

 **Output:** [1]

 **Explanation:** 

Since there is only one element, it is always valid. Thus, the answer is `[1]`.

 

 **Constraints:** 

- `1 <= nums.length <= 100`
- `1 <= nums[i] <= 100`

## Solution

**Language:** Java  
**Runtime:** 2 ms (beats 100.00%)  
**Memory:** 46.2 MB (beats 43.19%)  
**Submitted:** 2026-12-23T17:25:57.591Z  

```java
class Solution {
    public List<Integer> findValidElements(int[] nums) {
        int n = nums.length;
        List<Integer> result = new ArrayList<>();

        if (n == 1) {
            result.add(nums[0]);
            return result;
        }

        int[] maxLeft = new int[n];
        int[] maxRight = new int[n];

        // Prefix max
        maxLeft[0] = nums[0];
        for (int i = 1; i < n; i++) {
            maxLeft[i] = Math.max(maxLeft[i - 1], nums[i]);
        }

        // Suffix max
        maxRight[n - 1] = nums[n - 1];
        for (int i = n - 2; i >= 0; i--) {
            maxRight[i] = Math.max(maxRight[i + 1], nums[i]);
        }

        // First element
        result.add(nums[0]);

        // Middle elements
        for (int i = 1; i < n - 1; i++) {
            if (nums[i] > maxLeft[i - 1] || nums[i] > maxRight[i + 1]) {
                result.add(nums[i]);
            }
        }

        // Last element
        result.add(nums[n - 1]);

        return result;
    }
}
```

---

[View on LeetCode](https://leetcode.com/problems/valid-elements-in-an-array/)