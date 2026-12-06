/*Leetcode - 2181. Merge Nodes in Between Zeros
You are given the head of a linked list, which contains a series of integers separated by 0's. The beginning and end of the linked list will have Node.val == 0.

For every two consecutive 0's, merge all the nodes lying in between them into a single node whose value is the sum of all the merged nodes. The modified list should not contain any 0's.

Return the head of the modified linked list.

Example 1:
Input: head = [0,3,1,0,4,5,2,0]
Output: [4,11]
Explanation: 
The above figure represents the given linked list. The modified list contains
- The sum of the nodes marked in green: 3 + 1 = 4.
- The sum of the nodes marked in red: 4 + 5 + 2 = 11.

Example 2:
Input: head = [0,1,0,3,0,2,2,0]
Output: [1,3,4]
Explanation: 
The above figure represents the given linked list. The modified list contains
- The sum of the nodes marked in green: 1 = 1.
- The sum of the nodes marked in red: 3 = 3.
- The sum of the nodes marked in yellow: 2 + 2 = 4.

Constraints:
The number of nodes in the list is in the range [3, 2 * 10^5].
0 <= Node.val <= 1000
There are no two consecutive nodes with Node.val == 0.
The beginning and end of the linked list have Node.val == 0.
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
    // public ListNode mergeNodes(ListNode head) {
    //     if (head == null || head.next == null) {
    //         return null;
    //     }

    //     ListNode read = head.next;
    //     ListNode write = null;
    //     ListNode ansTail = null;
    //     int sum = 0;

    //     while(read != null){
    //         if(read.val != 0){
    //             sum += read.val;
    //         } else{
    //             ListNode newNode = new ListNode(sum);
    //             if(write == null){
    //                 write = newNode;
    //                 ansTail = newNode;
    //             } else {
    //                 ansTail.next = newNode;
    //                 ansTail = ansTail.next;
    //             }
    //             sum = 0;
    //         }
    //         read = read.next;
    //     }
    //     return write;
    // }
    
    // Approach - 2 -> T(n) = O(n),  S(n) = O(1)
    public ListNode mergeNodes(ListNode head) {
        if (head == null || head.next == null) {
            return null;
        }

        ListNode read = head.next;
        ListNode write = head;

        while(read != null){
            int sum = 0;
            while(read.val != 0){
                sum += read.val;
                read = read.next;
            }
            write.val = sum;
            write.next = read.next;
            read = read.next;
            write = write.next;
        }
        return head;
    }

    public static void main(String[] args) {
        // Test case-1
        // Creating linked list: 1 -> 2 -> 3 -> 4 -> 5
        // ListNode head = new ListNode(0);
        // head.next = new ListNode(3);
        // head.next.next = new ListNode(1);
        // head.next.next.next = new ListNode(0);
        // head.next.next.next.next = new ListNode(4);
        // head.next.next.next.next.next = new ListNode(5);
        // head.next.next.next.next.next.next = new ListNode(2);
        // head.next.next.next.next.next.next.next = new ListNode(0);
        
        // Test case-2
        // Creating linked list: 1 -> 2 -> 3 -> 4 -> 5
        ListNode head = new ListNode(0);
        head.next = new ListNode(24);
        head.next.next = new ListNode(14);
        head.next.next.next = new ListNode(0);

        Solution obj = new Solution();
        ListNode result = obj.mergeNodes(head);

        System.out.println("Output: ");
        while(result != null){
            System.out.print(result.val + "->");
            result = result.next;
        }
        System.out.println();
    }
}