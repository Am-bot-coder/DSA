class Solution {
    public int pivotIndex(int[] nums) {
        int n = nums.length;
        int prefixArray[] = new int[n]; 
        int suffixArray[] = new int[n]; 

        prefixArray[0] = 0;
        suffixArray[n-1] = 0;

        for(int i=1;i<n;i++){
            prefixArray[i] = prefixArray[i-1]+nums[i-1];
            suffixArray[n-i-1] = suffixArray[n-i]+nums[n-i];
        }

        for(int i=0;i<n;i++){
            if(suffixArray[i]==prefixArray[i]){
                return i;
            }
        }
        return -1;

        
    }
}