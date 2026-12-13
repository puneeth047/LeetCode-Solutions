class Solution {
    public List<List<Integer>> subsets(int[] nums) {
        List<List<Integer>> ans = new ArrayList<>();
        func(0, nums, nums.length, new ArrayList<>(), ans);
        return ans;
    }

    public void func(int ind, int[] arr, int N, List<Integer> curr, List<List<Integer>> ans) {
        if (ind == N) {
            ans.add(new ArrayList<>(curr)); // copy, not the same list
            return;
        }

        // pick the element
        curr.add(arr[ind]);
        func(ind + 1, arr, N, curr, ans);
        curr.remove(curr.size() - 1); // undo the pick (backtrack)

        // do not pick the element
        func(ind + 1, arr, N, curr, ans);
    }
}