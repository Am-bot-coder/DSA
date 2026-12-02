class Solution {
    public int shipWithinDays(int[] weights, int days) {
        long left = 1;
        long right = 0;
        int n = weights.length;

        for(int i =0;i<n;i++){
            
                right += weights[i];
            
        }        

        long res = right;

        while(left<=right){
            long mid = (left+right)/2;
            int h = 1;
            int temp = 0;

            for (int i = 0; i < n; i++) {

                if (weights[i] > mid) {
                    h = days + 1;
                    break;
                }

                if (temp + weights[i] > mid) {
                    h++;
                    temp = 0;
                }

                temp += weights[i];
            }
            if(h<=days){
                res = mid;
                right = mid-1;
            }
            else{
                left = mid+1;
            }
        }

        return (int)res;

    }
}