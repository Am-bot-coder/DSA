class Solution {
    public ArrayList<ArrayList<Integer>> printGraph(int V, int edges[][]) {
       int matrix[][] = new int[V][V];
       for(int i=0;i<edges.length;i++){
           int node1 = edges[i][0];
           int node2 = edges[i][1];

           matrix[node1][node2] = 1;
           matrix[node2][node1] = 1;

       }

       ArrayList<ArrayList<Integer>> res = new ArrayList<>();
       for(int i = 0;i<V;i++){
           ArrayList<Integer>temp = new ArrayList<>();
           for(int j=0;j<V;j++){
               if(matrix[i][j]==1){
                   temp.add(j);
               }
           }
           res.add(temp);
       }

       return res;

    }
}

//this is failed for large problems






class Solution {
    public ArrayList<ArrayList<Integer>> printGraph(int V, int edges[][]) {
      

       ArrayList<ArrayList<Integer>> res = new ArrayList<>();
       for(int i = 0;i<V;i++){
           ArrayList<Integer>temp = new ArrayList<>();
           res.add(temp);
       }
       for(int i = 0;i<edges.length;i++){
           int n1 = edges[i][0];
           int n2 = edges[i][1];
           res.get(n1).add(n2);
           res.get(n2).add(n1);
       }

       return res;

    }
}
//correct