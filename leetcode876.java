/*Leetcode -876. Middle of the Linked List
Given the head of a singly linked list, return the middle node of the linked list.

If there are two middle nodes, return the second middle node.

Example 1:
Input: head = [1,2,3,4,5]
Output: [3,4,5]
Explanation: The middle node of the list is node 3.

Example 2:
Input: head = [1,2,3,4,5,6]
Output: [4,5,6]
Explanation: Since the list has two middle nodes with values 3 and 4, we return the second one.

Constraints:
The number of nodes in the list is in the range [1, 100].
1 <= Node.val <= 100
*/

class Solution {
    // Definition for singly-linked list.
    static class ListNode {
        int val;
        ListNode next;
        ListNode() {}
        ListNode(int val) { this.val = val; }
        ListNode(int val, ListNode next) { this.val = val; this.next = next; }
    }

    // Method-1
    // public ListNode middleNode(ListNode head) {
    //     int count = 0;
    //     ListNode temp = head;

    //     while(temp != null){
    //         temp = temp.next;
    //         count++;
    //     }

    //     int mid = count/2;
    //     temp = head;
    //     int cnt = 0;
    //     while(cnt < mid){
    //         temp = temp.next;
    //         cnt++;
    //     }
    //     return temp;
    // }

    // Method-2
    public ListNode middleNode(ListNode head) {
        ListNode slow = head;
        ListNode fast = head;

        // method -1
        // while(fast != null && fast.next != null){
        //     slow = slow.next;
        //     fast = fast.next.next;
        // }

        // method -2
        while(fast != null){
            fast = fast.next;
            if(fast != null){
                slow = slow.next;
                fast = fast.next;
            }
        }
        return slow;
    }

    public static void main(String[] args) {

        // Creating linked list: 1 -> 2 -> 3 -> 4 -> 5
        ListNode head = new ListNode(1);
        head.next = new ListNode(2);
        head.next.next = new ListNode(3);
        head.next.next.next = new ListNode(4);
        head.next.next.next.next = new ListNode(5);

        Solution obj = new Solution();

        ListNode middle = obj.middleNode(head);

        System.out.println("Middle node value: " + middle.val);
    }
}