package dynamicprogramming;

import java.util.Arrays;

/**
 * Problem: Given coin denominations and a target amount, find the fewest
 * number of coins needed to make that amount.
 * Approach: Bottom-up DP - O(amount * coins.length) time, O(amount) space.
 */
public class CoinChange {
    public static int coinChange(int[] coins, int amount) {
        int[] dp = new int[amount + 1];
        Arrays.fill(dp, amount + 1);
        dp[0] = 0;

        for (int i = 1; i <= amount; i++) {
            for (int coin : coins) {
                if (coin <= i) {
                    dp[i] = Math.min(dp[i], dp[i - coin] + 1);
                }
            }
        }
        return dp[amount] > amount ? -1 : dp[amount];
    }

    public static void main(String[] args) {
        int[] coins = {1, 2, 5};
        System.out.println(coinChange(coins, 11)); // 3 (5+5+1)
        System.out.println(coinChange(coins, 3));  // 2 (2+1)
    }
}
