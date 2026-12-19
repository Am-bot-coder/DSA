class Solution {
    public int nthMagicalNumber(int n, int a, int b) {
        long left = Math.min(a,b);
        long right = left * n;
        long lcmAB = LCM(a,b);

        long res = right;

        while(left<=right){
            long mid = (right+left)/2;
            long Aa = mid/a;
            long Bb = mid/b;
            long ab = mid/lcmAB;

            long nE = Aa+Bb-ab;

            if(nE>=n){
                res = mid;
                right = mid-1;
            }
            else{
                left = mid+1;
            }

        }

        return (int)(res % 1_000_000_007L);
        
    }
    public long GCD(long a,long b){
        while(true){
            if(b==0){
                return a;
            }
            long temp = a%b;
            a = b;
            b = temp;
        }
          
        
    }

    public long LCM(long a,long b){
        long mul = a*b;
        long g = GCD(a,b);

        return mul/g;
    }
}