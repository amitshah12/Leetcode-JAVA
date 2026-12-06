package GFG;

import java.util.ArrayDeque;
import java.util.Deque;

/*
GFG Q.Check Redundant Brackets
Given a string of balanced expression s, check if it contains a redundant parenthesis or not. A set of parenthesis are redundant if the same sub-expression is surrounded by unnecessary or multiple brackets.
Note: Expression may contain + , - , *, and / operators. Given expression is valid and there are no white spaces present.

Examples:
Input: s = "((a+b))"
Output: true 
Explanation: ((a+b)) can reduced to (a+b).

Input: s = "(a+(b)/c)"
Output: true
Explanation: (a+(b)/c) can reduced to (a+b/c) because b is surrounded by () which is redundant.

Input: s = "(a+b+(c+d))"
Output: false
Explanation:(a+b+(c+d)) doesn't have any redundant or multiple brackets.

Constraints:
1 ≤ |s| ≤10^5
*/

class Solution {
    public boolean checkRedundancy(String s) {
        Deque<Character> st = new ArrayDeque<>();

        for(char ch : s.toCharArray()){
            //if ch is opening bracket or operator push it in stack
            if(ch =='('|| ch == '+' || ch == '-' || ch == '*' || ch == '/'){
                st.push(ch);
            } else if (ch ==')'){
                boolean operatorFound = false;
                while(!st.isEmpty()){
                    if(st.peek()=='+' || st.peek()=='-' || st.peek()=='*' || st.peek()=='/'){
                        operatorFound = true;
                    }

                    if(ch ==')' && st.peek() == '('){
                        st.pop();
                        break;
                    }
                    st.pop();
                }

                if(operatorFound == false){
                    return true;
                }
            }
        }
        //redundant not found
        return false;
        
    }

    public static void main(String[] args) {
        // String s = "((a+b))";
        // String s = "(a+(b)/c)";
        String s = "(a+b+(c+d))";

        Solution obj = new Solution();
        boolean ans = obj.checkRedundancy(s);

        System.out.println("Output: " + ans);
    }
}
