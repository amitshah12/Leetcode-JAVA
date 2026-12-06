import java.util.HashMap;
import java.util.Map;

/*Leetcode - 141. Linked List Cycle
Given head, the head of a linked list, determine if the linked list has a cycle in it.

There is a cycle in a linked list if there is some node in the list that can be reached again by continuously following the next pointer. Internally, pos is used to denote the index of the node that tail's next pointer is connected to. Note that pos is not passed as a parameter.

Return true if there is a cycle in the linked list. Otherwise, return false.

Example 1:
Input: head = [3,2,0,-4], pos = 1
Output: true
Explanation: There is a cycle in the linked list, where the tail connects to the 1st node (0-indexed).

Example 2:
Input: head = [1,2], pos = 0
Output: true
Explanation: There is a cycle in the linked list, where the tail connects to the 0th node.

Example 3:
Input: head = [1], pos = -1
Output: false
Explanation: There is no cycle in the linked list.
 
Constraints:
The number of the nodes in the list is in the range [0, 10^4].
-10^5 <= Node.val <= 10^5
pos is -1 or a valid index in the linked-list.
*/

class Solution {
    /**
     * Definition for singly-linked list.
    */
    static class ListNode {
        int val;
        ListNode next;
        ListNode(int x) {
            val = x;
            next = null;
        }
    }

    // Method -1
    // public boolean hasCycle(ListNode head) {
    //     Map<ListNode, Boolean> mp = new HashMap<>();

    //     ListNode temp = head;

    //     while (temp != null) {
    //         if (mp.containsKey(temp)) {
    //             return true;
    //         }

    //         mp.put(temp, true);
    //         temp = temp.next;
    //     }

    //     return false;
    // }

    // Method -2
    public boolean hasCycle(ListNode head) {
        ListNode slow = head;
        ListNode fast = head;

        while(fast != null && fast.next != null){
            slow = slow.next;
            fast = fast.next.next;

            if(slow == fast){
                return true;
            }
        }
        return false;
    }

    public static void main(String[] args) {
        // Creating nodes: 3 -> 2 -> 0 -> -4
        ListNode head = new ListNode(3);
        ListNode node2 = new ListNode(2);
        ListNode node3 = new ListNode(0);
        ListNode node4 = new ListNode(-4);

        // Connecting nodes
        head.next = node2;
        node2.next = node3;
        node3.next = node4;

        // pos = 1, so last node points back to node at index 1 (value 2)
        node4.next = node2;

        Solution obj = new Solution();

        boolean ans = obj.hasCycle(head);

        System.out.println("Has cycle: " + ans);
    }
}