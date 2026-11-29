/*Leetcode-9. Palindrome Number
Given an integer x, return true if x is a palindrome, and false otherwise.

Example 1:
Input: x = 121
Output: true
Explanation: 121 reads as 121 from left to right and from right to left.

Example 2:
Input: x = -121
Output: false
Explanation: From left to right, it reads -121. From right to left, it becomes 121-. Therefore it is not a palindrome.

Example 3:
Input: x = 10
Output: false
Explanation: Reads 01 from right to left. Therefore it is not a palindrome.

Constraints:
-2^31 <= x <= 2^31 - 1
*/

class Solution {
    int reversed(int x){
        int rev = 0;
        int remainder = 0;

        while(x>0){
            remainder = x%10;
            rev = rev*10 + remainder;
            x = x/10;
        }
        return rev;
    }
    public boolean isPalindrome(int x) {
        int rev = reversed(x);

        return rev == x;
    }

    public static void main(String[] args) {
        // int x = 121;
        int x = 10;

        Solution obj = new Solution();
        boolean ans = obj.isPalindrome(x);

        System.out.println("Output: " + ans);
    }
}