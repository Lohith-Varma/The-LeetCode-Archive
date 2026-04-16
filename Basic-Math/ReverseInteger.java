/*
🔹 Problem: Reverse Integer
🔹 Difficulty: Medium
🔹 Link: https://leetcode.com/problems/reverse-integer/
🔹 Leetcode Problem No: 7


--------------------------------------------------

🧠 Approach:
- Initialize rev to 0.
- Loop while x > 0.
- Extract the last digit using % 10.
- Update rev by multiplying it by 10 and adding the extracted digit.
- Update x using integer division / 10.

--------------------------------------------------

⏱️ Complexity:
- Time: O(log n), where n is the value of the number (the loop runs once for every digit).
- Space: O(1), as we only store a few integer variables regardless of the input size.

--------------------------------------------------

⚠️ Edge Cases:
- Single Digit: Numbers 0-9 remain unchanged.
- Trailing Zeros: Numbers like 100 will result in 1 (001), as leading zeros aren't preserved in integers.

--------------------------------------------------

💡 Key Learning:
- Modulo & Division: These two operators are the "Swiss Army knife" for any digit-manipulation problems in programming.

--------------------------------------------------
*/


class Solution {
    public int reverse(int x) {
        long rev = 0;
        while(x != 0) {
            rev = (rev * 10) + x % 10;
            x /= 10;
        }
        return (rev < Integer.MIN_VALUE || rev > Integer.MAX_VALUE) ? 0 : (int) rev;
    }
}

public class ReverseInteger {
    public static void main(String[] args) {
        Solution solution = new Solution();
        int input = 123;
        int result = solution.reverse(input);
        System.out.println(result); // Output: 321
    }    
}
