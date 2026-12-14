import java.util.Arrays;

/*
Leetcode -3983. Subsequence After One Replacement
You are given two strings s and t consisting of lowercase English letters.

You may choose at most one index in s and replace the character at that index with any lowercase English letter.

Return true if it is possible to make s a subsequence of t; otherwise, return false.

Example 1:
Input: s = "cat", t = "chat"
Output: true
Explanation:
Replace s[1] from 'a' to 'h'. The resulting string is "cht".
"cht" is a subsequence of "chat" because we can match 'c', 'h', and 't' in order.

Example 2:
Input: s = "plane", t = "apple"
Output: false
Explanation:
The characters 'p', 'l', and 'e' can be matched in t, but the remaining characters cannot be matched while preserving the required order.
Even after replacing any one character in s, it is impossible to make s a subsequence of t.

Constraints:
1 <= s.length, t.length <= 10^5
s and t consist only of lowercase English letters.
*/

class Solution {
    public boolean canMakeSubsequence(String s, String t) {
        int n = s.length();
        int m = t.length();

        int[] leftFirstFreeIdx = new int[n];
        Arrays.fill(leftFirstFreeIdx, 100001);
        int j = 0;
        for(int i=0; i<n; i++){
            while(j<m && t.charAt(j) != s.charAt(i)){
                j++;
            }

            if(j == m){
                break;
            }
            leftFirstFreeIdx[i] = j+1;
            j++;
        }

        int[] rightFirstFreeIdx = new int[n];
        Arrays.fill(rightFirstFreeIdx, -1);
        j = m-1;
        for(int i=n-1; i>=0; i--){
            while(j>=0 && t.charAt(j) != s.charAt(i)){
                j--;
            }

            if(j<0){
                break;
            }
            rightFirstFreeIdx[i] = j-1;
            j--;
        }

        for(int i=0; i<n; i++){
            int leftFree = (i-1 >= 0) ? leftFirstFreeIdx[i-1] : 0;
            int rightFree = (i+1 < n) ? rightFirstFreeIdx[i+1] : m-1;

            if(leftFree <= rightFree){
                return true;
            }
        }
        return false;
    }

    public static void main(String[] args) {
        String s = "cat";
        String t = "chat";

        Solution obj = new Solution();
        boolean ans = obj.canMakeSubsequence(s, t);

        System.out.println("Output: " + ans);
    }
}