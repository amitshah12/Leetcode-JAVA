/*Leetcode - 83. Remove Duplicates from Sorted List
Given the head of a sorted linked list, delete all duplicates such that each element appears only once. Return the linked list sorted as well.

Example 1:
Input: head = [1,1,2]
Output: [1,2]

Example 2:
Input: head = [1,1,2,3,3]
Output: [1,2,3]

Constraints:
The number of nodes in the list is in the range [0, 300].
-100 <= Node.val <= 100
The list is guaranteed to be sorted in ascending order.
*/

class Solution {
    /**
     * Definition for singly-linked list.
    */
    static class ListNode {
        int val;
        ListNode next;
        ListNode() {}
        ListNode(int val) { this.val = val; }
        ListNode(int val, ListNode next) { this.val = val; this.next = next; }
    }


    // Method-1
    // public ListNode deleteDuplicates(ListNode head) {
    //     //empty list
    //     if(head == null){
    //         return head;
    //     }

    //     // non empty list
    //     ListNode curr = head;
    //     while(curr != null){
    //         // equal
    //         if((curr.next != null) && curr.val == curr.next.val){
    //             curr.next = curr.next.next;
    //         } else {
    //             //not equal
    //             curr = curr.next;
    //         }
    //     }
    //     return head;
    // }

    // Method - 2
    public ListNode deleteDuplicates(ListNode head) {
        //empty list
        if(head == null || head.next == null){
            return head;
        }

        // non empty list
        ListNode prev = head;
        ListNode curr = head.next;
        while(curr != null){
            if(prev.val != curr.val){
                prev = prev.next;
                curr = curr.next;
            } else {
                prev.next = curr.next;
                curr = curr.next;
            }
        }
        return head;
    }

    public static void main(String[] args) {
        // Test case -1 -> Creating linked list: 1 -> 1 -> 2
        ListNode head = new ListNode(1);
        head.next = new ListNode(1);
        head.next.next = new ListNode(2);

        Solution obj = new Solution();
        ListNode result = obj.deleteDuplicates(head);

        System.out.println("Output: ");
        while(result != null){
            System.out.print(result.val + "->");
            result = result.next;
        }
        System.out.println();
    }
}