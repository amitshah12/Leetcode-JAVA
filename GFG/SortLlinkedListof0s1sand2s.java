package GFG;


class Solution {
    /**
     * Definition for singly-linked list.
    */
    static class Node {
        int data;
        Node next;
    
        Node(int d)
        {
            data = d;
            next = null;
        }
    }

    public Node segregate(Node head) {
        // code here
        Node zeroDummy = new Node(-1);
        Node zeroTail = zeroDummy;
        
        Node oneDummy = new Node(-1);
        Node oneTail = oneDummy;
        
        Node twoDummy = new Node(-1);
        Node twoTail = twoDummy;

        Node curr = head;
        while(curr != null){
            if(curr.data == 0){
                zeroTail.next = curr;
                zeroTail = zeroTail.next;
            } else if(curr.data == 1){
                oneTail.next = curr;
                oneTail = oneTail.next;
            } else {
                twoTail.next = curr;
                twoTail = twoTail.next;
            }
            curr = curr.next;
        }

        // Connect 0s -> 1s (or directly to 2s if no 1s exist) -> 2s -> null
        // zeroTail.next = (oneDummy.next != null) ? oneDummy.next : twoDummy.next;
        if(oneDummy.next != null){
            zeroTail.next = oneDummy.next;
        } else {
            zeroTail.next = twoDummy.next;
        }

        oneTail.next = twoDummy.next;
        twoTail.next = null;

        return zeroDummy.next;
    }

    public static void main(String[] args) {
        // // Creating linked list: 1 -> 2 -> 2 -> 1 -> 2 -> 0 -> 2 -> 2
        // Node head = new Node(1);
        // head.next = new Node(2);
        // head.next.next = new Node(2);
        // head.next.next.next = new Node(1);
        // head.next.next.next.next = new Node(2);
        // head.next.next.next.next.next = new Node(0);
        // head.next.next.next.next.next.next = new Node(2);
        // head.next.next.next.next.next.next.next = new Node(2);

        // Creating linked list: 1 -> 0 -> 0
        Node head = new Node(1);
        head.next = new Node(0);
        head.next.next = new Node(0);

        Solution obj = new Solution();
        Node result = obj.segregate(head);

        System.out.println("Output: ");
        while(result != null){
            System.out.print(result.data + "->");
            result = result.next;
        }
        System.out.println();
    }
}
