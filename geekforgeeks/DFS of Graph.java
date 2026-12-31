class Solution {
    public ArrayList<Integer> dfs(ArrayList<ArrayList<Integer>> adj) {
        
        ArrayList<Integer>res = new ArrayList<>();
        Set<Integer>marked = new HashSet<>();
        ArrayDeque<Integer>stack = new ArrayDeque<>();
        
        if(adj.size()==0){
            return res;
        }
        stack.push(0);
        
        
        while(!stack.isEmpty()){
            Integer temp = stack.pop();
            if(!marked.contains(temp)){
                res.add(temp);
                
            }
            
            ArrayList<Integer>sample = adj.get(temp);
            if(!marked.contains(temp)){
                for(int i = sample.size()-1;i>=0;i--){
                
                    Integer x = sample.get(i);
                    stack.push(x);
                    
                }
            }
            marked.add(temp);
        }
        
        return res;
        
    }
}