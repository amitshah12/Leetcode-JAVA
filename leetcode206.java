/*Leetcode - 206. Reverse Linked List
Given the head of a singly linked list, reverse the list, and return the reversed list.

Example 1:
Input: head = [1,2,3,4,5]
Output: [5,4,3,2,1]

Example 2:
Input: head = [1,2]
Output: [2,1]

Example 3:
Input: head = []
Output: []

Constraints:
The number of nodes in the list is the range [0, 5000].
-5000 <= Node.val <= 5000
*/

class Solution {
    /**
    //  Definition for singly-linked list.
    */
    static class ListNode {
        int val;
        ListNode next;
        ListNode() {}
        ListNode(int val) { this.val = val; }
        ListNode(int val, ListNode next) { this.val = val; this.next = next; }
    }

    //Method-1 -> iteratively 
    // public ListNode reverseList(ListNode head) {
    //     if(head == null || head.next == null){
    //         return head;
    //     }

    //     ListNode prev, curr, forward;
    //     prev = null;
    //     curr = head;
    //     while(curr != null){
    //         forward = curr.next;
    //         curr.next = prev;
    //         prev = curr;
    //         curr = forward;
    //     }
    //     //updated prev
    //     return prev;
    // }
    
    // Method-2 -> recursively
    ListNode solve(ListNode prev, ListNode curr){
        //base case
        if(curr == null){
            return prev;
        }
        //solve 1 case remaining recursion will handle
        ListNode forward = curr.next;
        curr.next = prev;
        //move prev and curr to 1step ahead
        prev = curr;
        curr = forward;

        //recursion call
        return solve(prev, curr);
    }
    public ListNode reverseList(ListNode head) {
        ListNode prev = null;
        ListNode curr = head;
        ListNode ans = solve(prev, curr);
        return ans;
    }

    public static void main(String[] args) {
        // Creating linked list: 1 -> 2 -> 3 -> 4 -> 5
        ListNode head = new ListNode(1);
        head.next = new ListNode(2);
        head.next.next = new ListNode(3);
        head.next.next.next = new ListNode(4);
        head.next.next.next.next = new ListNode(5);

        Solution obj = new Solution();
        ListNode result = obj.reverseList(head);

        System.out.println("Output: ");
        while(result != null){
            System.out.print(result.val + "->");
            result = result.next;
        }
        System.out.println();
    }
}