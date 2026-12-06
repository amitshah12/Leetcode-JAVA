import java.util.Stack;
/*Leetcode-20. Valid Parentheses
Given a string s containing just the characters '(', ')', '{', '}', '[' and ']', determine if the input string is valid.

An input string is valid if:

Open brackets must be closed by the same type of brackets.
Open brackets must be closed in the correct order.
Every close bracket has a corresponding open bracket of the same type.

Example 1:
Input: s = "()"
Output: true

Example 2:
Input: s = "()[]{}"
Output: true

Example 3:
Input: s = "(]"
Output: false

Example 4:
Input: s = "([])"
Output: true

Example 5:
Input: s = "([)]"
Output: false

Constraints:
1 <= s.length <= 10^4
s consists of parentheses only '()[]{}'.
*/
class Solution {
    //Method-1
    public boolean isValid(String s) {
        Stack<Character>st = new Stack<>();

        for(char ch : s.toCharArray()){
            if(st.empty() || ch == '(' || ch == '{' || ch == '['){
                st.push(ch);
                continue;
            }

            if(ch == ')'){
                if(st.peek() == '('){
                    st.pop();
                } else {
                    return false;
                }
            } else if(ch == '}'){
                if(st.peek() == '{') {
                    st.pop();
                } else {
                    return false;
                }
            } else if (ch == ']'){
                if(st.peek() == '['){
                    st.pop();
                } else {
                    return false;
                }
            }
        }
        return st.empty();
    }

    //Method-2
    // public boolean isValid(String s) {
    //     Stack<Character>st = new Stack<>();

    //     for(char ch : s.toCharArray()){
    //         if(ch == '('){
    //             st.push(')');
    //         } else if(ch == '{'){
    //             st.push('}');
    //         } else if(ch == '['){
    //             st.push(']');
    //         }else if(st.empty() || st.peek() != ch){
    //             return false;
    //         } else {
    //             st.pop();
    //         }
    //     }
    //     return st.empty();
    // }

    public static void main(String[] args) {
        // String s = "()";
        // String s = "()[]{}";
        // String s = "(]";
        String s = "([])";

        Solution obj = new Solution();
        boolean ans = obj.isValid(s);

        System.out.println("Output: " + ans);
    }
}