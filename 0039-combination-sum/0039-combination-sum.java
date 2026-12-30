class Solution {
    public List<List<Integer>> combinationSum(int[] candidates, int target) {
        List<List<Integer>> ans = new ArrayList<>();
        List<Integer> tempRes = new ArrayList<>();
        int sum = 0;
        solve( 0 , sum , target , candidates , tempRes , ans);
        return ans;
    }
    public void solve(int index , int sum , int target , int [] nums ,  List<Integer> tempRes , List<List<Integer>> ans){
        
        if(sum == target){
            ans.add(new ArrayList(tempRes));
            return ;
        }
        
        if(index >= nums.length){
            return ;
        }
        if(sum > target){
            return;
        }
        tempRes.add(nums[index]);
        solve(index , sum + nums[index] , target , nums, tempRes  , ans);
        tempRes.remove(tempRes.size() - 1);
        
        solve(index + 1 , sum , target , nums , tempRes , ans);
    }
}