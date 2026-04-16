/*
🔹 Problem: Palindrome Number
🔹 Difficulty: Easy
🔹 Link: https://leetcode.com/problems/palindrome-number/
🔹 Leetcode Problem No: 9


--------------------------------------------------

🧠 Approach:
- Filter Negatives: Immediately return false for any negative input.
- Store Original: Keep a copy of the input in original because the x variable will be reduced to 0 during the process.
- Full Reversal: Use the modulo and division loop to build the complete rev number. 
- Comparison: Check if the reversed number matches the original value.

--------------------------------------------------

⏱️ Complexity:
- Time: O(log n), where n is the value of the number (the loop runs once for every digit).
- Space: O(1), as we are only using two extra integer variables.

--------------------------------------------------

⚠️ Edge Cases:
- Negative Numbers: All return false because the leading minus sign doesn't exist at the end.

--------------------------------------------------

💡 Key Learning:
- Variable Persistence: When you need to compare a result with the starting state, always duplicate your input variable if your algorithm is destructive (like reducing x to 0).
--------------------------------------------------
*/

class Solution {
    public boolean isPalindrome(int x) {
        if(x < 0) return false;

        int original = x;
        int rev = 0;
        while(x != 0) {
            rev = (rev * 10) + (x % 10);
            x /= 10;
        }
        if(rev == original) {
            return true;
        } 
        return false;
    }
}

public class PalindromeNumber {
    public static void main(String[] args) {
        Solution solution = new Solution();
        int input = 121;
        boolean result = solution.isPalindrome(input);
        System.out.println(result); // Output: true
    }
}
