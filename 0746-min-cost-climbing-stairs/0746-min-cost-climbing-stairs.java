class Solution {

        int minCost(int[] cost,int idx,int[] dp){

            if(idx==0 || idx==1) return cost[idx];
            if(dp[idx]!=-1) return dp[idx];
            return dp[idx]=cost[idx]+Math.min(minCost(cost,idx-1,dp),minCost(cost,idx-2,dp));

        }


    public int minCostClimbingStairs(int[] cost) {
        int length = cost.length;
        int[] dp = new int[length];
        Arrays.fill(dp,-1);
        return Math.min(minCost(cost,length-1,dp),minCost(cost,length-2,dp));

        
    }
}