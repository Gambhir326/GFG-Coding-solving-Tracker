# Ugly Number III

![Difficulty](https://img.shields.io/badge/Difficulty-Medium-yellow)

## Problem

An  **ugly number**  is a positive integer that is divisible by `a`, `b`, or `c`.

Given four integers `n`, `a`, `b`, and `c`, return the `nth`  **ugly number**.

 

Original
Java
 **Example 1:** 

```
Input: n = 3, a = 2, b = 3, c = 5
Output: 4
Explanation: The ugly numbers are 2, 3, 4, 5, 6, 8, 9, 10... The 3rd is 4.

```

 **Example 2:** 

```
Input: n = 4, a = 2, b = 3, c = 4
Output: 6
Explanation: The ugly numbers are 2, 3, 4, 6, 8, 9, 10, 12... The 4th is 6.

```

 **Example 3:** 

```
Input: n = 5, a = 2, b = 11, c = 13
Output: 10
Explanation: The ugly numbers are 2, 4, 6, 8, 10, 11, 12, 13... The 5th is 10.

```

 

 **Constraints:** 

- 1 <= n, a, b, c <= 109
- 1 <= a  *b*  c <= 1018
- It is guaranteed that the result will be in range [1, 2 * 109].

## Solution

**Language:** Java  
**Runtime:** 0 ms (beats 100.00%)  
**Memory:** 41.7 MB (beats 52.94%)  
**Submitted:** 2026-12-01T20:19:58.487Z  

```java
class Solution {
    private long ab, bc, ac, abc;

    private long gcd(long x, long y) {
        while (y != 0) {
            long t = x % y;
            x = y;
            y = t;
        }
        return x;
    }

    private long lcm(long x, long y) {
        return x / gcd(x, y) * y;
    }

    private long count(long x, long a, long b, long c) {
        long cnt = x / a + x / b + x / c;
        cnt -= x / ab;
        cnt -= x / bc;
        cnt -= x / ac;
        cnt += x / abc;
        return cnt;
    }

    public int nthUglyNumber(int n, int a, int b, int c) {
        ab = lcm(a, b);
        bc = lcm(b, c);
        ac = lcm(a, c);
        abc = lcm(ab, c);

        long l = 1, r = 2_000_000_000L, result = r;

        while (l <= r) {
            long mid = l + (r - l) / 2;

            if (count(mid, a, b, c) >= n) {
                result = mid;
                r = mid - 1;
            } else {
                l = mid + 1;
            }
        }

        return (int) result;
    }
}
```

---

[View on LeetCode](https://leetcode.com/problems/ugly-number-iii/)