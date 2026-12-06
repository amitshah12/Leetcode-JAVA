/*Leetcode -328. Odd Even Linked List
Given the head of a singly linked list, group all the nodes with odd indices together followed by the nodes with even indices, and return the reordered list.

The first node is considered odd, and the second node is even, and so on.

Note that the relative order inside both the even and odd groups should remain as it was in the input.

You must solve the problem in O(1) extra space complexity and O(n) time complexity.

Example 1:
Input: head = [1,2,3,4,5]
Output: [1,3,5,2,4]

Example 2:
Input: head = [2,1,3,5,6,4,7]
Output: [2,3,6,7,1,5,4]

Constraints:
The number of nodes in the linked list is in the range [0, 10^4].
-10^6 <= Node.val <= 10^6
*/

class Solution {
    /**
     * Definition for singly-linked list.
    */
    public static class ListNode {
        int val;
        ListNode next;
        ListNode() {}
        ListNode(int val) { this.val = val; }
        ListNode(int val, ListNode next) { this.val = val; this.next = next; }
    }

    // Approach - 1 -> Brute force -> T(n) = O(n),  S(n) = O(n)
    // public ListNode oddEvenList(ListNode head) {
    //     if (head == null || head.next == null) {
    //         return head;
    //     }

    //     ListNode temp = head;
    //     int pos = 1;

    //     ListNode nHead = null;
    //     ListNode nTail = null;

    //     // First traversal: Copy odd-position nodes into a new list
    //     while (temp != null) {
    //         if (pos % 2 != 0) {
    //             ListNode newNode = new ListNode(temp.val);
    //             if (nHead == null) {
    //                 nHead = newNode;
    //                 nTail = newNode;
    //             } else {
    //                 nTail.next = newNode;
    //                 nTail = nTail.next;
    //             }
    //         }
    //         pos++;
    //         temp = temp.next;
    //     }

    //     // Reset position and traverse the untouched original list again
    //     temp = head;
    //     pos = 1;

    //     // Second traversal: Copy even-position nodes and append them
    //     while (temp != null) {
    //         if (pos % 2 == 0) {
    //             nTail.next = new ListNode(temp.val);
    //             nTail = nTail.next;
    //         }
    //         pos++;
    //         temp = temp.next;
    //     }

    //     return nHead;
    // }

    // Approach - 2 -> T(n) = O(n),  S(n) = O(1)
    public ListNode oddEvenList(ListNode head) {
        if (head == null || head.next == null) {
            return head;
        }

        ListNode oddHead = head;
        ListNode oddTail = head;

        ListNode evenHead = head.next;
        ListNode evenTail = head.next;

        while(evenTail != null && evenTail.next != null){
            oddTail.next = evenTail.next;
            oddTail = evenTail.next;

            evenTail.next = oddTail.next;
            evenTail = oddTail.next;

            oddTail.next = evenTail.next;
            oddTail = oddTail.next;

            evenTail.next = oddTail.next;
            evenTail = evenTail.next;
        }
        oddTail.next = evenHead;

        return oddHead;
    }

    public static void main(String[] args) {
        // Creating linked list: 1 -> 2 -> 3 -> 4 -> 5
        ListNode head = new ListNode(1);
        head.next = new ListNode(2);
        head.next.next = new ListNode(3);
        head.next.next.next = new ListNode(4);
        head.next.next.next.next = new ListNode(5);

        Solution obj = new Solution();
        ListNode result = obj.oddEvenList(head);

        System.out.println("Output: ");
        while(result != null){
            System.out.print(result.val + "->");
            result = result.next;
        }
        System.out.println();
    }
}