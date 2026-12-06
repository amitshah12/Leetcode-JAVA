import java.util.*;

/* Leetcode - 234. Palindrome Linked List
Given the head of a singly linked list, return true if it is a palindrome or false otherwise.

Example 1:
Input: head = [1,2,2,1]
Output: true

Example 2:
Input: head = [1,2]
Output: false

Constraints:
The number of nodes in the list is in the range [1, 10^5].
0 <= Node.val <= 9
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
    
    // Method - 1
    
    // 1. find mid point -> break
    public ListNode getMidPoint(ListNode head){
        ListNode slow = head;
        ListNode fast = head;
        
        while(fast != null && fast.next != null){
            slow = slow.next;
            fast = fast.next.next;
        }
        return slow;
    }

    // reversing list 2
    public ListNode reverseLL(ListNode head){
        ListNode prev, curr, forward;
        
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
    
    public boolean isPalindrome(ListNode head) {
        if(head == null || head.next == null){
            return true;
        }
        
        // 1. find mid point LL -> break
        ListNode list2 = getMidPoint(head); //slow

        // 2. seperate list 1 and list 2
        ListNode temp = head;
        while(temp.next != list2){
            temp = temp.next;
        }
        temp.next = null;

        // 3. reverse list 2
        ListNode head2 = reverseLL(list2); //head of from slow

        // 4. compare list 1 with list 2
        ListNode temp1 = head;
        ListNode temp2 = head2;
        while(temp1 != null && temp2 != null){
            if(temp1.val != temp2.val){
                return false;
            } else {
                temp1 = temp1.next;
                temp2 = temp2.next;
            }
        }
        // 5. return T or F
        return true;
    }
    

    // Method -2
    /*
    boolean checkPalindrome(List<Integer> arr){
        int n = arr.size();
        int s = 0;
        int e = n-1;

        while(s<=e){
            if(arr.get(s) != arr.get(e)){
                return false;
            }
            s++;
            e--;
        }
        return true;
    }
    public boolean isPalindrome(ListNode head) {
        List<Integer> arr = new ArrayList<>();

        ListNode temp = head;
        while(temp != null){
            arr.add(temp.val);
            temp = temp.next;
        }
        return checkPalindrome(arr);
    }
    */

    public static void main(String[] args) {
        // Test case -1 -> Creating linked list: 1 -> 2 -> 2 -> 1
        ListNode head = new ListNode(1);
        head.next = new ListNode(2);
        head.next.next = new ListNode(2);
        head.next.next.next = new ListNode(1);
        
        // Test case-2 -> Creating linked list: 1 -> 2
        // ListNode head = new ListNode(1);
        // head.next = new ListNode(2);

        Solution obj = new Solution();
        boolean result = obj.isPalindrome(head);

        System.out.println("Output: "+ result);
        
    }
}