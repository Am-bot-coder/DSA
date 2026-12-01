class Solution {
    public int nthUglyNumber(int n, int a, int b, int c) {

        long left = Math.min(Math.min(a,b),c);
        long right = left*n;
        long ab = LCM(a,b);
        long bc = LCM(b,c);
        long ac = LCM(a,c);
        long abc = LCM(ab,c);
        long res = right;
        while(left<=right){
            

            long x = (left+right)/2;

            long nA = x/a;
            long nB = x/b;
            long nC = x/c;
            long nAB = x/ab;
            long nBC = x/bc;
            long nAC = x/ac;
            long nABC = x/abc;

            long uniqueValues = nA+nB+nC-nAB-nAC-nBC+nABC;

            if(uniqueValues>=n){
                res = x;
                right = x-1;
            }
            else{
                left = x+1;
            }

            
        }

        return (int)res;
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