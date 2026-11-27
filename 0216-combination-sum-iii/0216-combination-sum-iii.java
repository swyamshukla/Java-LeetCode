class Solution {

    public void subset(int k , int n, int idx,int[] nums,List<List<Integer>> result,List<Integer>temp){
        if(n<0) return;
        if(temp.size()==k){
            if(n==0) result.add(new ArrayList<>(temp));
            return;
        }
        if(idx>=nums.length) return;
        temp.add(nums[idx]);
        subset(k,n-nums[idx],idx+1,nums,result,temp);
        temp.remove(temp.size()-1);
        subset(k,n,idx+1,nums,result,temp);
    }
    
    public List<List<Integer>> combinationSum3(int k, int n) {
        List<List<Integer>> result = new ArrayList<>();
        int[] arr=new int[]{1,2,3,4,5,6,7,8,9};
        subset(k,n,0,arr,result,new ArrayList<>());
        return result;


    }
}