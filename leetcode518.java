/*Leetcode- 518. Coin Change II
You are given an integer array coins representing coins of different denominations and an integer amount representing a total amount of money.

Return the number of combinations that make up that amount. If that amount of money cannot be made up by any combination of the coins, return 0.

You may assume that you have an infinite number of each kind of coin.

The final answer is guaranteed to fit into a signed 32-bit integer.

Example 1:
Input: amount = 5, coins = [1,2,5]
Output: 4
Explanation: there are four ways to make up the amount:
5=5
5=2+2+1
5=2+1+1+1
5=1+1+1+1+1

Example 2:
Input: amount = 3, coins = [2]
Output: 0
Explanation: the amount of 3 cannot be made up just with coins of 2.

Example 3:
Input: amount = 10, coins = [10]
Output: 1

Constraints:
1 <= coins.length <= 300
1 <= coins[i] <= 5000
All the values of coins are unique.
0 <= amount <= 5000
*/

class Solution {
    // Method-1 -> It will give TLE for large testcases
    static int solve(int amount, int[] coins, int index){
        //base case
        if(amount == 0){
            return 1;
        }
        if(amount<0){
            return 0;
        }
        if(index >= coins.length){
            return 0;
        }
        //solve 1 case, remaining recursion will handle
        //if coins value is 5 and amt value is 40, if I include 5 coin then it mean remaining amt 40-5 i.e. 35
        int includeAns = solve(amount-coins[index], coins, index);
        //suppose amt is 40 and I didn't use curr coin, it means amt didn't change
        int excludeAns = solve(amount, coins, index+1);

        int finalAns = includeAns + excludeAns;
        return finalAns;
    }
    public int change(int amount, int[] coins) {
        int index = 0;
        int ans = solve(amount, coins, index);
        return ans;
    }

    public static void main(String[] args) {
        int amount = 5;
        int[] coins = {1,2,5};

        Solution obj = new Solution();
        int ans = obj.change(amount, coins);

        System.out.println("Output: " + ans);
    }
}