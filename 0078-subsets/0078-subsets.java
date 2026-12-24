
class Solution {
    public List<List<Integer>> subsets(int[] nums) {
        List<List<Integer>> ans = new ArrayList<>();
        solve(0, nums, new ArrayList<>(), ans);
        return ans;
    }

    void solve(int i, int[] a, List<Integer> temp, List<List<Integer>> ans) {
        ans.add(new ArrayList<>(temp));

        for (int j = i; j < a.length; j++) {
            temp.add(a[j]);
            solve(j + 1, a, temp, ans);
            temp.remove(temp.size() - 1);
        }
    }
}
