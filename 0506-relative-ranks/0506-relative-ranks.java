
class Solution {
    public String[] findRelativeRanks(int[] score) {
        int[] a = score.clone();
        Arrays.sort(a);
        String[] ans = new String[score.length];

        for(int i=0; i<score.length; i++) {
            int r = a.length - Arrays.binarySearch(a, score[i]);
            ans[i] = r==1 ? "Gold Medal" : r==2 ? "Silver Medal" :
                     r==3 ? "Bronze Medal" : ""+r;
        }
        return ans;
    }
}
