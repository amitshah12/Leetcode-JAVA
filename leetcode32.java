/*
Leetcode - 32. Longest Valid Parentheses
Given a string containing just the characters '(' and ')', return the length of the longest valid (well-formed) parentheses substring.

Example 1:
Input: s = "(()"
Output: 2
Explanation: The longest valid parentheses substring is "()".

Example 2:
Input: s = ")()())"
Output: 4
Explanation: The longest valid parentheses substring is "()()".

Example 3:
Input: s = ""
Output: 0

Constraints:
0 <= s.length <= 3 * 10^4
s[i] is '(', or ')'.
*/

import java.util.ArrayDeque;
import java.util.Deque;

class Solution {
    // Method -1 -> T.C : O(n) -> 2pass, S.C : O(1)
    // public int longestValidParentheses(String s) {
    //     int n = s.length();

    //     int open = 0;
    //     int close = 0;

    //     //left to right
    //     int result = 0;
    //     for(int i=0; i<n; i++){
    //         if(s.charAt(i) == '('){
    //             open++;
    //         } else {
    //             close++;
    //         }

    //         if(open == close){
    //             result = Math.max(result, open+close);
    //         } else if(close>open){
    //             open = 0;
    //             close = 0;
    //         }
    //     }

    //     open = 0;
    //     close = 0;
    //     //right to left 
    //     for(int i = n-1; i>=0; i--){
    //         if(s.charAt(i) == ')'){
    //             close++;
    //         } else {
    //             open++;
    //         }

    //         if(open == close){
    //             result = Math.max(result, open+close);
    //         } else if(open>close){
    //             open = 0;
    //             close = 0;
    //         }
    //     }

    //     return result;
    // }

    // Method - 2 -> T.C : O(n), S.C : O(n)
    public int longestValidParentheses(String s) {
        int n = s.length();

        Deque<Integer> st = new ArrayDeque<>();
        st.push(-1);

        int maxL = 0;
        for(int i=0; i<n; i++){
            if(s.charAt(i)=='('){
                st.push(i);
            } else {
                st.pop();
                if(st.isEmpty()){
                    st.push(i);
                } else {
                    maxL = Math.max(maxL, i-st.peek());
                }
            }
        }

        return maxL;
    }

    public static void main(String[] args) {
        // String s = "(()";
        String s = ")()())";

        Solution obj = new Solution();
        int ans = obj.longestValidParentheses(s);

        System.out.println("Output: " + ans);
    }
}