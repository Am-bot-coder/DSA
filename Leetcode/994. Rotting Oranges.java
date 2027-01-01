class Solution {
    public int orangesRotting(int[][] grid) {
        ArrayDeque<int[]>q = new ArrayDeque<>();        
        int res = -1;
        boolean flag = false;
        
        for(int i=0;i<grid.length;i++){
            for(int j=0;j<grid[0].length;j++){
                if(grid[i][j]==2){
                    q.offer(new int[]{i,j});
                }
            }
        }

        int n1 = grid.length;
        int n2 = grid[0].length;
        int size = q.size();
        while(!q.isEmpty()){
            for(int i=0;i<size;i++){
                int[] arr = q.poll();
                grid[arr[0]][arr[1]] = 2;
                

                if(arr[0]>0 && grid[arr[0]-1][arr[1]]==1){                    
                    q.offer(new int[]{arr[0]-1,arr[1]});
                    grid[arr[0]-1][arr[1]] = 2;
                    flag = true;
                }

                if(arr[0]<n1-1 && grid[arr[0]+1][arr[1]]==1){
                    grid[arr[0]+1][arr[1]] = 2;
                    q.offer(new int[]{arr[0]+1,arr[1]});
                    flag = true;
                }


                if(arr[1]>0 && grid[arr[0]][arr[1]-1]==1){
                    grid[arr[0]][arr[1]-1] = 2;
                    q.offer(new int[]{arr[0],arr[1]-1});
                    flag = true;
                }

                if(arr[1]<n2-1 && grid[arr[0]][arr[1]+1]==1){
                    grid[arr[0]][arr[1]+1] = 2;
                    q.offer(new int[]{arr[0],arr[1]+1});
                    flag = true;
                }
            }
            res++;
            size = q.size();
        }

        if(check(grid)){
            return -1;
        }
        return flag==false?0:res;
        
    }

    public boolean check(int[][] grid){
        for(int i=0;i<grid.length;i++){
            for(int j=0;j<grid[0].length;j++){
                if(grid[i][j]==1){
                    return true;
                }
            }
        }
        return false;
    }
}