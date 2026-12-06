package GFG;

class Solution {
    /* Structure of linked list Node
    */
    static class Node{
        int data;
        Node next;
    
        Node(int x){
            data = x;
            next = null;
        }
    }

    //Revere LL
    public Node reverseLL(Node head){
        if(head == null && head.next == null){
            return head;
        }
        
        Node prev, curr, forward;
        prev = null;
        curr = head;
        
        while(curr != null){
            forward = curr.next;
            curr.next = prev;
            prev = curr;
            curr = forward;
        }
        return prev;
    }
    
    // Method - 1 -> Brute force
    // public Node addOne(Node head) {
    //     // 1. reverse original LL
    //     head = reverseLL(head);

    //     // 2. add 1 to 1st node and shift carry if any to next node
    //     Node curr = head;
    //     curr.data = curr.data+1;
    //     while(curr != null){
    //         if(curr.data >= 10){
    //             curr.data = 0;
                
    //             if(curr.next != null){
    //                 curr.next.data = curr.next.data + 1;
    //             } else {
    //                 Node end = new Node(1);
    //                 curr.next = end;
    //                 curr = curr.next;
    //                 curr.next = null;
    //             }
    //         }
    //         curr = curr .next;
    //     }

    //     // 3. reverse the result and return it
    //     return head = reverseLL(head);
    // }

    // Method-2 -> Optimal
    public Node addOne(Node head) {
        // code here.
        // 1. reverse original LL
        head = reverseLL(head);
        // 2. add 1 to main logic
        Node curr = head;        
        int carry = 1;
        while(curr != null){
            int nodevalue = curr.data;
            int sum = nodevalue + carry;
            int digit = sum % 10;
            //insert this digit into curr node
            curr.data = digit;
            //find out if there is any carry to pass on or not
            carry = sum/10;
            //Move current to next
            if(curr.next == null && carry > 0){
                curr.next = new Node(carry);
                carry = 0;
            }
            curr = curr.next;
        }

        return head = reverseLL(head);
    }

    public static void main(String[] args) {
        // Test case -1 -> Creating linked list: 1 -> 2 -> 3-> 3 -> 4 -> 4 -> 5
        Node head = new Node(8);
        head.next = new Node(9);
        head.next.next = new Node(19);

        Solution obj = new Solution();
        Node result = obj.addOne(head);

        System.out.println("Output: ");
        while(result != null){
            System.out.print(result.data + "->");
            result = result.next;
        }
        System.out.println();
    }
}