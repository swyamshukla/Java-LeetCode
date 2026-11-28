class Solution {
    int ways(int n,int[] arr){
        if(n==0) return 1;
        if(n<0) return 0;
        if(arr[n]!=-1) return arr[n];
        int oneStep = ways(n-1,arr);
        int twoStep = ways(n-2,arr);
        return arr[n]=oneStep+twoStep;
    }
    int ways(int n){
        int[] arr=new int[n+1];
        arr[0]=1;
        arr[1]=1;
        for(int i=2;i<=n;i++){
            arr[i]=arr[i-1]+arr[i-2];
        }
        return arr[n];
    }


    public int climbStairs(int n) {
        int[] arr = new int[n+1];
        Arrays.fill(arr,-1);


        // return ways(n,arr);
        return ways(n);
        
    }
}