/*Leetode - 263. Ugly Number
An ugly number is a positive integer which does not have a prime factor other than 2, 3, and 5.

Given an integer n, return true if n is an ugly number.

Example 1:
Input: n = 6
Output: true
Explanation: 6 = 2 × 3

Example 2:
Input: n = 1
Output: true
Explanation: 1 has no prime factors.

Example 3:
Input: n = 14
Output: false
Explanation: 14 is not ugly since it includes the prime factor 7.
 
Constraints:
-2^31 <= n <= 2^31 - 1
*/
class Solution {
    public boolean isUgly(int n) {
        while(n>1){
            if(n%2 ==0){
                n = n/2;
            } else if(n%3 == 0){
                n = n/3;
            } else if(n%5 == 0){
                n = n/5;
            } else {
                return false;
            }
        }

        if(n==1) return true;

        return true;
    }

    public static void main(String[] args) {
        int n = 6;
        // int n = 1;
        // int n = 14;

        Solution obj = new Solution();
        boolean ans = obj.isUgly(n);

        System.out.println("Output: " + ans);
    }
}