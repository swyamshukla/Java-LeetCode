class Solution {

    static int minCost(int[] cost, int idx,int[] dp){
        if(idx==cost.length) return 0; // Reached----> out of bond
        if(idx>=cost.length) return Integer.MAX_VALUE;
        if(dp[idx]!=-1) return dp[idx];

        int oneStep= minCost(cost,idx+1,dp);
        int twoStep = minCost(cost,idx+2,dp);

        return dp[idx]=cost[idx] + Math.min(oneStep,twoStep);

    }


    static int minWays(int[] cost,int idx,int[] dp){

        if(idx==0|| idx==1) return cost[idx];
        if(dp[idx]!=-1) return dp[idx];
        int oneStep = minWays(cost,idx-1,dp);
        int twoStep = minWays(cost,idx-2,dp);
        return dp[idx] = cost[idx] + Math.min(oneStep,twoStep);
    
    }


    public int minCostClimbingStairs(int[] cost) {
        int[] dp = new int[cost.length+1];
        Arrays.fill(dp,-1);
        
        // int first = minCost(cost,0,dp);
        // int second= minCost(cost,1,dp);

        // int first = minWays(cost,cost.length-1,dp);
        // int second= minWays(cost,cost.length-2,dp);

        dp[0]=cost[0];
        dp[1]=cost[1];

        for(int i=2;i<cost.length;i++){
            dp[i]=cost[i]+Math.min(dp[i-1],dp[i-2]);
        }

        return Math.min(dp[cost.length-1],dp[cost.length-2]);
        
    }
}