class Solution {
    public int minimizeSet(int divisor1, int divisor2, 
                           int uniqueCnt1, int uniqueCnt2) {

        long minm = 1;
        long maxm = 2L * (uniqueCnt1 + uniqueCnt2);

        long lcmAB = LCM(divisor1, divisor2);
        long res = maxm;

        while (minm <= maxm) {

            long mid = minm + (maxm - minm) / 2;

            long nD1 = mid / divisor1;
            long nD2 = mid / divisor2;
            long nLCM = mid / lcmAB;

            long valid1 = mid - nD1;
            long valid2 = mid - nD2;
            long remaining = mid - nLCM;

            if (valid1 >= uniqueCnt1 &&
                valid2 >= uniqueCnt2 &&
                remaining >= (long) uniqueCnt1 + uniqueCnt2) {

                res = mid;
                maxm = mid - 1;
            } 
            else {
                minm = mid + 1;
            }
        }

        return (int) res;
    }

    public long GCD(long a, long b) {
        while (b != 0) {
            long temp = a % b;
            a = b;
            b = temp;
        }
        return a;
    }

    public long LCM(long a, long b) {
        return (a / GCD(a, b)) * b;
    }
}