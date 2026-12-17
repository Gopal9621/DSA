
class Solution {
    List<List<Integer>> ans = new ArrayList<>();

    void solve(int[] a, int t, int i, List<Integer> l) {
        if (t == 0) {
            ans.add(new ArrayList<>(l));
            return;
        }

        for (int j = i; j < a.length; j++) {
            if (j > i && a[j] == a[j-1]) continue;
            if (a[j] > t) break;

            l.add(a[j]);
            solve(a, t-a[j], j+1, l);
            l.remove(l.size()-1);
        }
    }

    public List<List<Integer>> combinationSum2(int[] a, int target) {
        Arrays.sort(a);
        solve(a, target, 0, new ArrayList<>());
        return ans;
    }
}
