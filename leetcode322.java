/*Leetcode-322. Coin Change
You are given an integer array coins representing coins of different denominations and an integer amount representing a total amount of money.

Return the fewest number of coins that you need to make up that amount. If that amount of money cannot be made up by any combination of the coins, return -1.

You may assume that you have an infinite number of each kind of coin.

Example 1:
Input: coins = [1,2,5], amount = 11
Output: 3
Explanation: 11 = 5 + 5 + 1

Example 2:
Input: coins = [2], amount = 3
Output: -1

Example 3:
Input: coins = [1], amount = 0
Output: 0
 
Constraints:
1 <= coins.length <= 12
1 <= coins[i] <= 2^31 - 1
0 <= amount <= 10^4
*/
class Solution {
    // Method-1 -> It will give TLE for large testcases
    int solve(int[] coins, int amount){
        //base case
        if(amount == 0){
            return 0;
        }
        if(amount < 0){
            //invalid amount wala case
            return Integer.MAX_VALUE;
        }
        int mini = Integer.MAX_VALUE;
        //I have one amount and I will try each coin for this amount, I will make sure that I am trying each and every possible combination to find the min coins count

        for(int coin : coins){
            int recursionAns = solve(coins, amount-coin);
            if(recursionAns != Integer.MAX_VALUE){
                //valid case -> recursionAns != MAX_VALUE
                int totalCoinsUsed = recursionAns + 1;
                mini = Math.min(mini, totalCoinsUsed);
            }
        }
        return mini;
    }
    public int coinChange(int[] coins, int amount) {
        int ans = solve(coins, amount);
        if(ans == Integer.MAX_VALUE){
            return -1;
        } else {
            return ans;
        }
    }

    public static void main(String[] args) {
        int[] coins = {1,2,5};
        int amount = 11;

        Solution obj = new Solution();
        int ans = obj.coinChange(coins, amount);

        System.out.println("Output: " + ans);
    }
}