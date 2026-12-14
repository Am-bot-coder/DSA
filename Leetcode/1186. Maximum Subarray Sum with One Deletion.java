class Solution {
    public int maximumSum(int[] arr) {
        int n = arr.length;
        int ans = arr[0];
        int b1 = arr[0];
        int b2 = Integer.MIN_VALUE;
        

        for(int i=1;i<n;i++){
            int t1 = b1;
            int t2 = b2;
            
            
            b1 = Math.max(arr[i],t1+arr[i]);
            if(b2==Integer.MIN_VALUE){
                b2 = Math.max(arr[i],arr[0]);
            }
            else{
                b2 = Math.max(t2+arr[i],t1);
            }
            
            

            ans = Math.max(ans,Math.max(b1,b2));

        }

        return ans;
    }
}