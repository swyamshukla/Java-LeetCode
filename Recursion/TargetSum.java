public class TargetSum {
    static int findTargetSumWays(
    int[] nums,
    int idx,
    int sum,
    int target
) {
    // BASE CASE
    if(idx==nums.length){
        if(sum==target){
            return 1;
        }
        return 0;
    }
    // PICK (+)
        int pick = findTargetSumWays(nums,idx+1,sum+nums[idx],target);
    // SKIP (-)
        int skip = findTargetSumWays(nums,idx+1,sum-nums[idx],target);

    // RETURN
    return pick+skip;
}





    public static void main(String[] args) {
        int[] nums = {1, 1, 1, 1, 1};
        int target = 3;
        int result = findTargetSumWays(nums, 0, 0, target);
        System.out.println(result);
        

        
    }
}


//Partition Equal Subset Sum