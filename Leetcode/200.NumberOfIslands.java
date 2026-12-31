class Solution {
    public int numIslands(char[][] grid) {
        int n1 = grid.length;
        int n2 = grid[0].length;
        int res = 0;
        if (grid == null || grid.length == 0) {
            return 0;
        }
        for(int i = 0;i<n1;i++){
            for(int j = 0;j<n2;j++){
                if(grid[i][j]=='1'){
                    res++;
                    process(grid,i,j);
                }
            }
        }

        return res;

    }
    public void process(char[][] grid,int i,int j){
        int x = grid[0].length;
        int y = grid.length;
        if(i<0 || j<0 || i>=y || j>=x){
            return;
        }
        if(grid[i][j]=='0'){
            return;
        }

        grid[i][j]=0;
        if(i<y-1 && grid[i+1][j]=='1'){
            process(grid,i+1,j);
        }
        if(i>0 && grid[i-1][j]=='1'){
            process(grid,i-1,j);
        }

        if(j<x-1 && grid[i][j+1]=='1'){
            process(grid,i,j+1);
        }
        if(j>0 && grid[i][j-1]=='1'){
            process(grid,i,j-1);
        }
        
          
                 
        

    }
}