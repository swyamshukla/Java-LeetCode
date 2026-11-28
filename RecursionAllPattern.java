
import java.util.ArrayList;

public class RecursionAllPattern {

static void subsequence(
    int i,
    String s,
    String temp
) {
    // Base case
    if (i == s.length()) {
        System.out.println(temp);
        return;
    }

    // PICK
    subsequence(i+1, s, temp+s.charAt(i));
    // SKIP
    subsequence(i+1, s, temp);
}


static boolean isSubsequenceSum(
    int i,
    int[] arr,
    int sum,
    int target
) {
     // Base case
    if(sum==target){
        return true;
    }
    if(i==arr.length){
        return false;
    }
    // PICK
    boolean pick=isSubsequenceSum(i+1, arr, sum+arr[i], target);
    // SKIP
    if(pick) return true;
    boolean skip=isSubsequenceSum(i+1, arr, sum, target);

    return pick || skip;
}

static boolean findOne(
    int i,
    int[] arr,
    int sum,
    int target,
    ArrayList<Integer> temp
) {
    // Your implementation
    if(sum==target){
        return true;
    }
    if(i==arr.length){
        return false;
    }

    temp.add(arr[i]);
    boolean pick= findOne(i+1, arr, sum+arr[i], target, temp);
    if(pick) return true;
    temp.remove(temp.size()-1);

    boolean skip= findOne(i+1, arr, sum, target, temp);


    return pick || skip ;
}

static void printAll(
    int i,
    int[] arr,
    int sum,
    int target,
    ArrayList<Integer> temp
) {
    // Your implementation
    if(sum==target){
        System.out.println(temp);
        return;
    }
    if(i==arr.length || sum>target){
        return;
    }
    temp.add(arr[i]);
    printAll(i+1, arr, sum+arr[i], target, temp);
    temp.remove(temp.size()-1);
    printAll(i+1, arr, sum, target, temp);

}

static int countSubsequence(
    int i,
    int[] arr,
    int sum,
    int target
) {
    // BASE CASE
    if(i==arr.length){
        if(sum==target){
            return  1;
        }
        return 0;
    }
    // PICK

    int pick = countSubsequence(i+1, arr, sum+arr[i], target);

    // SKIP
    int skip = countSubsequence(i+1, arr, sum, target);


    return pick+skip;

}

static boolean subsetSum(
    int i,
    int[] arr,
    int target
) {
    // BASE CASE
    if(target==0){
        return  true;
    }
    if (i==arr.length) {
        return false;
    }

    // PICK
    boolean pick = subsetSum(i+1, arr, target-arr[i]);
    if(pick) return true;
    // SKIP
    boolean skip = subsetSum(i+1, arr, target);

    return skip;
}

static void combinationSum(
    int i,
    int[] arr,
    int target,
    ArrayList<Integer> temp
) {
    // BASE CASE
    if(target==0){
        System.out.println(temp);
        return ;
    }
    if(target<0) return;
    // PICK
    temp.add(arr[i]);
    combinationSum(i, arr, target-arr[i], temp);
    // BACKTRACK
    temp.remove(temp.size()-1);
    combinationSum(i+1, arr, target, temp);

    // SKIP
}


static void  combinationSumTwo(int idx,ArrayList<Integer> temp,int[] arr,int sum, int target){
    if(sum>target) return;
    if(idx==arr.length){
        if(sum==target){
            System.out.println(temp);
        }
        return ;
    }
    // pick 
    
    temp.add(arr[idx]);
    combinationSumTwo(idx+1, temp, arr, sum+arr[idx], target);
    //skip
    temp.remove(temp.size()-1);

    while(idx<arr.length-1  && arr[idx]==arr[idx+1]) idx++; 

    combinationSumTwo(idx+1, temp, arr, sum, target);

}

static void  subsetTwo(int idx,ArrayList<Integer> temp,int[] arr){

    if(idx==arr.length){
            System.out.println(temp);
        return ;
    }
    // pick 
    
    temp.add(arr[idx]);
    subsetTwo(idx+1, temp, arr);
    //skip
    temp.remove(temp.size()-1);

    while(idx<arr.length-1  && arr[idx]==arr[idx+1]) idx++; 

    subsetTwo(idx+1, temp, arr);

}

static boolean canPartition(int[] nums, int idx, int pickSum, int totalSum ){
        if(idx==nums.length){
            int left = totalSum-pickSum;
            return pickSum==left;
        }
        boolean pick = canPartition(nums,idx+1,pickSum+nums[idx],totalSum);
        if(pick) return true;
        boolean skip = canPartition(nums,idx+1,pickSum,totalSum);
        return skip;
    }

static int findTargetSumWays(
    int[] nums,
    int idx,
    int posSum,
    int negSum,
    int target
) {
    // BASE CASE
    if(idx==nums.length){
        int result =0;
        if(posSum==target) result++;
        if(negSum==target) result++;
        return result;
    }
    // PICK (+)
    int pick = findTargetSumWays(nums, idx+1, posSum+nums[idx], negSum-nums[idx], target);
    int skip = findTargetSumWays(nums, idx, posSum, negSum, target);



    return pick+skip;

}
 


public static void main(String[] args) {

    }
}


/*
    int[] arr = {1, 2, 1};
    int target = 2;
*/

