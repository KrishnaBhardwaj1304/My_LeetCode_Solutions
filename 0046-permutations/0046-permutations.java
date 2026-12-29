class Solution {
    public List<List<Integer>> permute(int[] nums) {
        List<List<Integer>> result = new ArrayList<>();
        solve(0 , nums , result);
        return result;
        
    }

    public void solve(int index , int [] nums , List<List<Integer>> result){
        if(index == nums.length){
            List<Integer> tempRes = new ArrayList<>();
            for(int num : nums){
                tempRes.add(num);
            }
            result.add(tempRes);
            return ;
        }

        for(int i = index ; i < nums.length ; i++){
            swap(i , index , nums);
            solve(index + 1 , nums , result);
            swap(index , i , nums);


        }
    }
    public void swap(int x , int y , int [] nums){
            int temp = nums[x];
            nums[x] = nums[y];
            nums[y] = temp;
        }
}