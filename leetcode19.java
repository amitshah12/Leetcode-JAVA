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

    public ListNode removeNthFromEnd(ListNode head, int n) {
        ListNode slow = head;
        ListNode fast = head;
        for(int i=1; i<=n; i++){
            fast = fast.next;
        }

        if(fast == null){
            return head.next;
        }

        while(fast != null && fast.next != null){
            slow = slow.next;
            fast = fast.next;
        }

        ListNode temp = slow.next;
        slow.next = slow.next.next;
        temp = null;

        return head;
    }

    public static void main(String[] args) {
        // Creating linked list: 1 -> 2 -> 3 -> 4 -> 5
        ListNode head = new ListNode(1);
        head.next = new ListNode(2);
        head.next.next = new ListNode(3);
        head.next.next.next = new ListNode(4);
        head.next.next.next.next = new ListNode(5);

        int n = 2;

        Solution obj = new Solution();
        ListNode result = obj.removeNthFromEnd(head, n);

        System.out.println("Output: ");
        while(result != null){
            System.out.print(result.val + "->");
            result = result.next;
        }
        System.out.println();
    }
}