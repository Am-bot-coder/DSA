class Solution {
    public int minSubarraySum(int[] arr) {
        
        int best = arr[0];
        int ans = arr[0];
        int n = arr.length;
        
        for(int i=1;i<n;i++){
            
            int temp1 = arr[i];
            int temp2 = arr[i]+best;
            
            if(temp2<temp1){
                best = temp2;
            }
            else{
                best = temp1;
            }
            
            if(best<ans){
                ans = best;
            }
            
        }
        
        return ans;
        
    }
}