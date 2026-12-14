import java.util.*;;

/*Leetcode-921. Minimum Add to Make Parentheses Valid
A parentheses string is valid if and only if:

It is the empty string,
It can be written as AB (A concatenated with B), where A and B are valid strings, or
It can be written as (A), where A is a valid string.
You are given a parentheses string s. In one move, you can insert a parenthesis at any position of the string.

For example, if s = "()))", you can insert an opening parenthesis to be "(()))" or a closing parenthesis to be "())))".
Return the minimum number of moves required to make s valid.

Example 1:
Input: s = "())"
Output: 1

Example 2:
Input: s = "((("
Output: 3

Constraints:
1 <= s.length <= 1000
s[i] is either '(' or ')'.
*/

class Solution {
    //Method-1 -> T(n) = O(n), S(n)= O(n)
    // public int minAddToMakeValid(String s) {
    //     Deque<Character> st = new ArrayDeque<>();
    //     int count = 0;

    //     for(char ch : s.toCharArray()){
    //         if(ch == '('){
    //             st.push(ch);
    //         } else if(!st.isEmpty() && ch == ')'){
    //             st.pop();
    //         } else if(st.isEmpty() || ch == ')') {
    //             count++;
    //         }
    //     }
    //     return st.size() + count;
    // }

    //Method-1 -> T(n) = O(n), S(n)= O(1)
    public int minAddToMakeValid(String s) {
        Deque<Character> st = new ArrayDeque<>();
        int open = 0;
        int additions = 0;

        for(char ch : s.toCharArray()){
            if(ch == '('){
                open++;
            } else if (ch == ')'){
                if(open>0){
                    open--;
                } else {
                    additions++;
                }
            }
        }
        return st.size() + additions;
    }

    public static void main(String[] args) {
        // String s = "())";
        String s = "(((";

        Solution obj = new Solution();
        int ans = obj.minAddToMakeValid(s);

        System.out.println("Output: " + ans);
    }
}