package GFG;

/*
GFG Q.Minimum Bracket Reversals to Balance
Given a string s consisting of only opening and closing curly brackets '{' and '}', find out the minimum reversals required to convert the string into a balanced expression. A reversal means changing '{' to '}' or vice-versa.

Examples:
Input: s = "}{{}}{{{"
Output: 3
Explanation: One way to balance is:
"{{{}}{}}". There is no balanced sequence
that can be formed in lesser reversals.

Input: s = "{{}{{{}{{}}{{"
Output: -1
Explanation: There's no way we can balance
this sequence of braces.

Constraints:
1 ≤ |s| ≤ 10^5
*/

import java.util.*;
class Solution {
    // Method-1 -> T(n) = O(n), S(n) = O(n)
    // public int countMinReversals(String s) {
    //     // code here
    //     //if length of string is odd then ans is impossible
    //     if(s.length() % 2 == 1){
    //         return -1;
    //     }

            //we found, {{->1, }}->1, }{->2 reversal

    //     Deque<Character> st = new ArrayDeque<>();
    //     //removing all valid bracket paris and keeping all the unmatched brackets inside the stack only
    //     for(char ch : s.toCharArray()){
    //         //cancel out logic
    //         if(ch == '}' && !st.isEmpty() && st.peek() == '{'){
    //             st.pop();
    //         } else { //push -> {, }
    //             st.push(ch);
    //         }
    //     }

    //     int open = 0;
    //     int close = 0;
    //     while(!st.isEmpty()){
    //         if(st.peek() == '{'){
    //             open++;
    //         } else {
    //             close++;
    //         }
    //         st.pop();
    //     }

    //     //find the total no. of reversal as per formula observed
    //     //even
    //     if(open%2 == 0){
    //         return (open/2) + (close/2);
    //     } else {
    //         //odd
    //         return (close-1)/2 + 2 + (open-1)/2;
    //     }
    // }

    //Method - 2 T(n) = O(n), S(n) = O(1)
    public int countMinReversals(String s) {
        // code here
        if(s.length()%2 == 1){
            return -1;
        }

        int open = 0;
        int close = 0;
        for(char ch : s.toCharArray()){
            if(ch == '}' && open>0){
                open--;
            } else{
                if(ch == '{'){
                    open++;
                } else if(ch == '}'){
                    close++;
                }
            }
        }

        //find the total no. of reversal as per formula observed
        //even
        if(open%2 == 0){
            return (open/2) + (close/2);
        } else {
            //odd
            return (close-1)/2 + 2 + (open-1)/2;
        }

    }
    public static void main(String[] args) {
        String s = "}{{}}{{{";

        Solution obj = new Solution();
        int ans = obj.countMinReversals(s);

        System.out.println("Output: " + ans);
    }
}