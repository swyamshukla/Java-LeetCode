class Solution {

    void subset(int idx, List<Integer> hold, List<List<Integer>> result,int[] nums){
        if(idx==nums.length){
            result.add(new ArrayList<>(hold));
            return;
        }
        hold.add(nums[idx]); // pick
        subset(idx+1,hold,result,nums);
        hold.remove(hold.size()-1);
        while(idx+1<nums.length && nums[idx]==nums[idx+1]) idx++;
        subset(idx+1,hold,result,nums);

    }
    public List<List<Integer>> subsetsWithDup(int[] nums) {
        Arrays.sort(nums);
        
        List<List<Integer>> result = new ArrayList<>();
        subset(0,new ArrayList<>(),result,nums);
        return result;
    }
}