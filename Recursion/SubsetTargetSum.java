public class SubsetTargetSum {
    static int findTargetSumWays(
    int[] nums,
    int idx,
    int posSum,
    int negSum,
    int target
) {
    // BASE CASE
    if(idx==nums.length){
        if(posSum==target || negSum==target) return 1;
        return 0;
    }
    // PICK (+)
    int pick = findTargetSumWays(nums, idx+1, posSum+nums[idx], negSum-nums[idx], target);
    int skip = findTargetSumWays(nums, idx+1, posSum, negSum, target);
    return pick+skip;
}
public static void main(String[] args) {
    int[] arr= new int[]{2,2,2,2};
    int target=0;
    int expected= findTargetSumWays(arr, 0, 0, 0, target);
    System.out.println(expected);
}
}
