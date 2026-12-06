/*
Leetcode-61. Rotate List
Given the head of a linked list, rotate the list to the right by k places.

Example 1:
Input: head = [1,2,3,4,5], k = 2
Output: [4,5,1,2,3]

Example 2:
Input: head = [0,1,2], k = 4
Output: [2,0,1]

Constraints:
The number of nodes in the list is in the range [0, 500].
-100 <= Node.val <= 100
0 <= k <= 2 * 10^9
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

    public ListNode rotateRight(ListNode head, int k) {
        //Step 1: make it circular and find length of LL
        if(head == null || k == 0){
            return head;
        }

        //
        int len = 1;
        ListNode curr = head;
        while(curr.next != null){
            len++;
            curr = curr.next;
        }

        //make it circular
        curr.next = head;

        //update k
        k = k % len;

        //step 2: link break and set forward variable
        curr = head;
        for(int i=1; i<=len-k-1; i++){
            curr = curr.next;
        }
        ListNode forward = curr.next;
        // head = curr.next;
        
        //link break
        curr.next = null;

        //Step 3: return newHead of Modified LL
        return forward;
        // return head;

    }

    public static void main(String[] args) {
        // Creating linked list: 1 -> 2 -> 3 -> 4 -> 5
        ListNode head = new ListNode(1);
        head.next = new ListNode(2);
        head.next.next = new ListNode(3);
        head.next.next.next = new ListNode(4);
        head.next.next.next.next = new ListNode(5);

        int k = 2;

        Solution obj = new Solution();
        ListNode result = obj.rotateRight(head, k);

        System.out.println("Output: ");
        while(result != null){
            System.out.print(result.val + "->");
            result = result.next;
        }
        System.out.println();
    }
}