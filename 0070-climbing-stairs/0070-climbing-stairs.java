class Solution {
    public int climbStairs(int n) {
    int[]dp=new int[n+1];
    return findWaysToClimb(n,dp);
    }

    int findWaysToClimb(int n, int[]dp){
        if(n<=1)return 1;

        if(dp[n]!=0)return dp[n];
        dp[n]=findWaysToClimb(n-1,dp)+findWaysToClimb(n-2,dp);
        return dp[n];
    }

}