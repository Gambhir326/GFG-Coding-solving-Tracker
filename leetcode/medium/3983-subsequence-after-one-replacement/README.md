# Subsequence After One Replacement

![Difficulty](https://img.shields.io/badge/Difficulty-Medium-yellow)

## Problem

You are given two strings `s` and `t` consisting of lowercase English letters.

You may choose  **at most**  one index in `s` and replace the character at that index with any lowercase English letter.

Return `true` if it is possible to make `s` a subsequence of `t`; otherwise, return `false`.

 

Original
Java
 **Example 1:** 

 **Input:**  s = "cat", t = "chat"

 **Output:**  true

 **Explanation:** 

- Replace s[1] from 'a' to 'h'. The resulting string is "cht".
- "cht" is a subsequence of "chat" because we can match 'c', 'h', and 't' in order.

 **Example 2:** 

 **Input:**  s = "plane", t = "apple"

 **Output:**  false

 **Explanation:** 

- The characters 'p', 'l', and 'e' can be matched in t, but the remaining characters cannot be matched while preserving the required order.
- Even after replacing any one character in s, it is impossible to make s a subsequence of t.

 

 **Constraints:** 

- 1 <= s.length, t.length <= 105
- s and t consist only of lowercase English letters.

## Solution

**Language:** Java  
**Runtime:** 21 ms (beats 21.13%)  
**Memory:** 47.9 MB (beats 11.27%)  
**Submitted:** 2026-12-12T00:22:21.769Z  

```java
class Solution {
    public boolean canMakeSubsequence(String s, String t) {
        int n = s.length(), m = t.length();
        int[] pre = new int[n + 1];
        int[] suf = new int[n + 1];
        Arrays.fill(pre, m + 1);
        Arrays.fill(suf, -1);

        pre[0] = 0;
        for (int j = 0, k = 0; j < m && k < n; j++)
            if (t.charAt(j) == s.charAt(k)) pre[++k] = j + 1;

        suf[n] = m;
        for (int j = m - 1, k = n; j >= 0 && k > 0; j--)
            if (t.charAt(j) == s.charAt(k - 1)) suf[--k] = j;

        for (int p = 0; p < n; p++)
            if (pre[p] < suf[p + 1]) return true;

        return false;
    }
}
```

---

[View on LeetCode](https://leetcode.com/problems/subsequence-after-one-replacement/)