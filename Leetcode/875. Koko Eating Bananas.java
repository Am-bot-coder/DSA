class Solution {
    public int minEatingSpeed(int[] piles, int h) {
        long left = 1;
        int n = piles.length;

        long right = Arrays.stream(piles).max().orElseThrow();
        long res = right;

        while(left<=right){
            long mid = (left+right)/2;
            long temp = subF(piles,mid);
            if(temp<=h){
                res = mid;
                right = mid-1;
            }
            else{
                left = mid+1;
            }
        }

        return (int)res;
    }

    public long subF(int[] piles,long mid){
        long count = 0;
        for(int i=0;i<piles.length;i++){
            long temp = piles[i];
            if(temp%mid==0){
                count+=temp/mid;
            }
            else{
                count+= (temp/mid)+1;
            }
        }
        return count;
    }
}