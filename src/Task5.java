// Task 5: Minimum coins for refund - Greedy vs Dynamic Programming
public class Task5 {

    // Greedy: eppavum periya coin-a first edukkum (coins descending-a irukkanum)
    static int greedy(int[] coins, int amount) {
        int count = 0;
        for (int i = 0; i < coins.length; i++) {
            count = count + amount / coins[i];   // evlo coin podalam
            amount = amount % coins[i];          // meethi evlo
        }
        return count;
    }

    // DP: dp[i] = i rupees-ku venum minimum coins
    static int dp(int[] coins, int amount) {
        int[] dp = new int[amount + 1];
        dp[0] = 0;

        for (int i = 1; i <= amount; i++) {
            dp[i] = 999999;                      // first-la periya number
            for (int j = 0; j < coins.length; j++) {
                if (coins[j] <= i && dp[i - coins[j]] + 1 < dp[i]) {
                    dp[i] = dp[i - coins[j]] + 1;
                }
            }
        }
        return dp[amount];
    }

    public static void main(String[] args) {

        // Case 1: normal Indian notes/coins - greedy correct-a work aagum
        int[] normal = {500, 200, 100, 50, 20, 10, 5, 2, 1};
        int refund = 1289;
        System.out.println("Denominations: 500,200,100,50,20,10,5,2,1   Refund: " + refund);
        System.out.println("Greedy result : " + greedy(normal, refund) + " coins");
        System.out.println("DP result     : " + dp(normal, refund) + " coins");
        System.out.println();

        // Case 2: Greedy fail aagura set
        int[] tricky = {4, 3, 1};
        int amount = 6;
        System.out.println("Denominations: 4,3,1   Refund: " + amount);
        System.out.println("Greedy result : " + greedy(tricky, amount) + " coins  (4+1+1)");
        System.out.println("DP result     : " + dp(tricky, amount) + " coins  (3+3)");
    }
}
