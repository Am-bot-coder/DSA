class Solution {
    public int[] relativeSortArray(int[] arr1, int[] arr2) {
        
        int n1 = arr1.length;
        int n2 = arr2.length;

        int i = 0;
        int pos =0;
        while(i<n2){

            int temp = arr2[i];
            int idx = pos;
            

            while(idx<n1){
                if(arr1[idx]==temp){
                    int tempChange = arr1[pos];
                    arr1[pos] = arr1[idx];
                    arr1[idx] = tempChange;

                    pos++;
                }                
                idx++;
            }
            i++;
        }

        for(int p = pos;p<n1;p++){
            for(int j = pos;j<n1-1-(p-pos);j++){
                if(arr1[j]>arr1[j+1]){
                    int temp = arr1[j];
                    arr1[j] = arr1[j+1];
                    arr1[j+1] = temp;
                }
            }
        }

        return arr1;
        
    }
}