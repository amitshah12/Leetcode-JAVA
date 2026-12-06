package GFG;

import java.util.Stack;

/* GFG Q. Insert at Bottom of Stack
Given a stack st containing n integers and an integer x, insert x at the bottom of the stack.

Note: While displaying the stack, the bottommost element is printed first.

Examples :
Input: st = [4, 3, 2, 1, 8], x = 2
Output: [2, 4, 3, 2, 1, 8]
Explanation: After insertion of 2, the final stack will be [2,4,3,2,1,8].

Input: st = [5, 3, 1], x = 4
Output: [4, 5, 3, 1]
Explanation: After insertion of 4, the final stack will be [4,5,3,1].

Constraints:
1 ≤ n ≤ 10^5
0 ≤ x, elements of stack ≤ 10^9
*/

class Solution {
    public static void helper(Stack<Integer> st, int value){
        //base case
        if(st.empty()){
            st.push(value);
            return;
        }

        //solve 1 case remaining recursion will handle
        int topValue = st.peek();
        st.pop();

        //recursive call
        helper(st, value);

        st.push(topValue);
    }
    public Stack<Integer> insertAtBottom(Stack<Integer> st, int x) {
        // code here
        int value = x;
        helper(st, value);
        return st;
    }

    public static void main(String[] args) {
        Stack<Integer> st = new Stack<>();
        st.push(4);
        st.push(3);
        st.push(2);
        st.push(1);
        st.push(8);

        int x = 2;

        Solution obj = new Solution();
        Stack<Integer> ans = obj.insertAtBottom(st, x);

        while(!st.isEmpty()){
            System.out.println(ans.peek() + ",");
            st.pop();
        }
    }
}
