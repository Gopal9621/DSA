
class Solution {
    public int findNthDigit(int n) {
        long d = 1, s = 1, c = 9;
        while (n > d * c) {
            n -= d++ * c;
            s *= 10;
            c *= 10;
        }
        long num = s + (n - 1) / d;
        return ("" + num).charAt((int)((n - 1) % d)) - '0';
    }
}
