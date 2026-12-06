package GFG;
import java.util.*;

/*
GFG Q.Reverse a Stack
Given a stack st[], reverse the order of its elements.

Note: The input array represents the stack from bottom to top, where the last element is the top. The output should display the elements from top to bottom after reversing the stack.

Examples:
Input: st[] = [1, 2, 3, 4]
Output: [1, 2, 3, 4]
Explanation: After reversing, the elements of stack are in opposite order.

Input: st[] = [3, 2, 1]
Output: [3, 2, 1]
Explanation: After reversing, the elements of stack are in opposite order.

Constraints:
1 ≤ st.size() ≤ 100
0 ≤ st[i] ≤ 100
*/
class Solution {
    public static void insertAtBottom(Stack<Integer> st, int value){
        //base case
        if(st.empty()){
            st.push(value);
            return;
        }

        //solve 1 case remaining recursion will handle
        int topValue = st.peek();
        st.pop();

        //recursive call
        insertAtBottom(st, value);

        st.push(topValue);
    }

    public static void reverseStack(Stack<Integer> st) {
        // code here

        //base case
        if(st.empty()){
            return;
        }
        //solve 1 case
        int topValue = st.peek();
        st.pop();
        //recursion call
        reverseStack(st);
        //after recursion call insertion is needed here
        insertAtBottom(st, topValue);
    }

    public static void main(String[] args) {
        Stack<Integer> st = new Stack<>();
        st.push(1);
        st.push(2);
        st.push(3);
        st.push(4);

        //before reverse
        while(!st.isEmpty()){
            System.out.print(st.peek() + ",");
            st.pop();
        }
        System.out.println();

        reverseStack(st);

        //After reverse
        while(!st.isEmpty()){
            System.out.print(st.peek() + ",");
            st.pop();
        }
    }
}
