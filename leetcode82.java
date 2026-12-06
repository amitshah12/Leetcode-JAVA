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

    public ListNode deleteDuplicates(ListNode head) {
        ListNode dummy = new ListNode(0);
        dummy.next = head;

        ListNode prev = dummy;
        ListNode curr = head;
        while(curr != null){
            if(curr.next != null && curr.val == curr.next.val){

                // Skip all nodes having the duplicate value
                while(curr.next != null && curr.val == curr.next.val){
                    curr = curr.next;
                }

                // Connect previous unique node to the next node
                prev.next = curr.next;

            } else {
                // Current node is unique, keep it
                prev = curr;
            }
            
            curr = curr.next;
        }
        return dummy.next;
    }

    public static void main(String[] args) {
        // Test case -1 -> Creating linked list: 1 -> 2 -> 3-> 3 -> 4 -> 4 -> 5
        ListNode head = new ListNode(1);
        head.next = new ListNode(2);
        head.next.next = new ListNode(3);
        head.next.next.next = new ListNode(3);
        head.next.next.next.next = new ListNode(4);
        head.next.next.next.next.next = new ListNode(4);
        head.next.next.next.next.next.next = new ListNode(5);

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