package GFG;

/* GFG Q - Kth from End of Linked List
Given the head of a linked list and an integer k, return the kth node from the end of the linked list. If k is greater than the number of nodes in the list, return -1.

Examples :
Input: k = 2
Output: 8
Explanation: 
The 2nd node from end is 8.

Input: k = 3
Output: 40
The 3rd node from the end is 40.

Input: k = 5
Output: -1
Explanation: The given linked list is 10 -> 5 -> 100 -> 5. Since 'k' is more than the number of nodes, the output is -1.

Constraints:
1 ≤ size of linked list, k ≤ 10^6
0 ≤ Node.data ≤ 10^6
*/

class Solution {
    /* Structure of Linked List Node
    */
   static class Node{
       int data;
       Node next;
       Node(int x){
        data = x;
        next = null;
        } 
    }

    public int getKthFromLast(Node head, int k) {
        // Handle empty list or invalid k
        if (head == null || k <= 0) {
            return -1;
        }

        // Step 1: Find the total length of the linked list
        Node temp = head;
        int cnt =0;
        while(temp != null){
            cnt++;
            temp = temp.next;
        }

        // If k is greater than the number of nodes, kth node from end doesn't exist
        if(k>cnt) return -1;
        
        // Step 2: Create a gap of k nodes between prev and curr
        Node prev = head;
        Node curr = head;
        for(int i=1; i<=k; i++){
            curr = curr.next;
        }
        
        // Step 3: Move both pointers until curr reaches the end;
        // prev will land on the kth node from the last
        while(curr != null){
            prev = prev.next;
            curr = curr.next;
        }
        return prev.data;
    }

    public static void main(String[] args) {
        // Creating linked list: 1 -> 2 -> 3 -> 4 -> 5 -> 6 -> 7 -> 8 ->9 
        Node head = new Node(1);
        head.next = new Node(2);
        head.next.next = new Node(3);
        head.next.next.next = new Node(4);
        head.next.next.next.next = new Node(5);
        head.next.next.next.next.next = new Node(6);
        head.next.next.next.next.next.next = new Node(7);
        head.next.next.next.next.next.next.next = new Node(8);
        head.next.next.next.next.next.next.next.next = new Node(9);

        int k = 2;

        Solution obj = new Solution();
        int result = obj.getKthFromLast(head, k);

        System.out.println("Output: "+ result);
    }
}