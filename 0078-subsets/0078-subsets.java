import java.util.ArrayList;
import java.util.List;

class Solution {
    public List<List<Integer>> subsets(int[] nums) {
        List<List<Integer>> ans = new ArrayList<>();
        solve(0, nums, new ArrayList<>(), ans);
        return ans;
    }

    private void solve(int index, int[] nums, List<Integer> tempResult, List<List<Integer>> ans) {
        if (index == nums.length) {
            ans.add(new ArrayList<>(tempResult));
            return;
        }

        // Include nums[index]
        List<Integer> includeList = new ArrayList<>(tempResult);
        includeList.add(nums[index]);
        solve(index + 1, nums, includeList, ans);

        // Skip nums[index]
        solve(index + 1, nums, new ArrayList<>(tempResult), ans);
    }
}