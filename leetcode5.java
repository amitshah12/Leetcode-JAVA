/*Leetcode-5. Longest Palindromic Substring
Given a string s, return the longest palindromic substring in s.

Example 1:
Input: s = "babad"
Output: "bab"
Explanation: "aba" is also a valid answer.

Example 2:
Input: s = "cbbd"
Output: "bb"
 
Constraints:
1 <= s.length <= 1000
s consist of only digits and English letters.
*/

class Solution {
    boolean solve(String s, int i, int j){
        if(i >= j){
            return true;
        }

        if(s.charAt(i) == s.charAt(j)){
            return solve(s, i+1, j-1);
        }

        return false;
    }

    public String longestPalindrome(String s) {
        int n = s.length();
        int maxLength = Integer.MIN_VALUE;
        int sp = 0;

        for(int i=0; i<n; i++){
            for(int j=i; j<n; j++){
                if(solve(s, i, j)){
                    if(j-i+1 > maxLength){
                        maxLength = j-i+1;
                        sp = i;
                    }
                }
            }
        }
        return s.substring(sp, sp + maxLength); //s.substring(startIndex, endIndex(exclusive))
    }

    public static void main(String[] args) {
        // String s = "babad";
        String s = "cbbd";

        Solution obj = new Solution();
        String ans = obj.longestPalindrome(s);
        
        System.out.println("Output: " + ans);
    }
}