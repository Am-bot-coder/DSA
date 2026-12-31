class Solution {
    public int findCircleNum(int[][] isConnected) {

        int n = isConnected.length;
        if(isConnected==null || n==0){
            return 0;
        }
        
        int res = 0;
        for(int i = 0;i<n;i++){
            for(int j = 0;j<n;j++){
                if(isConnected[i][j]==1){
                    res++;
                    process(isConnected,i,j);
                }
            }
        }
        return res;
    }
    public void process(int[][] arr,int i,int j){
        int y = arr.length;
        int x = arr[0].length;
        if(i<0 || j<0 || i>=y || j>=x || arr[i][j]==0){
            return;
        }
        arr[i][j]=0;
        for(int p = 0;p<arr[0].length;p++){
            if(arr[i][p]==1){
                process(arr,p,p);
                arr[i][p]=0;
            }
        }

        
    }
}