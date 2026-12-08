
class Solution {
    int mod = 1337;

    public int superPow(int a, int[] b) {
        int ans = 1;
        for (int x : b) {
            ans = (pow(ans, 10) * pow(a, x)) % mod;
        }
        return ans;
    }

    int pow(int a, int b) {
        int res = 1;
        a %= mod;
        while (b > 0) {
            if (b % 2 == 1) res = res * a % mod;
            a = a * a % mod;
            b /= 2;
        }
        return res;
    }
}
