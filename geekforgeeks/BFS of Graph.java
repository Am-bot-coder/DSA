class Solution {
    public ArrayList<Integer> bfs(ArrayList<ArrayList<Integer>> adj) {
        
        ArrayList<Integer>res = new ArrayList<>();
        Set<Integer>marked = new HashSet<>();
        ArrayDeque<Integer>stack = new ArrayDeque<>();

        if(adj.size()==0){
            return res;
        }
        stack.push(0);


        while(!stack.isEmpty()){
            Integer temp = stack.poll();
            if(!marked.contains(temp)){
                res.add(temp);

            }

            ArrayList<Integer>sample = adj.get(temp);
            if(!marked.contains(temp)){
                for(int i = 0;i<sample.size();i++){

                    Integer x = sample.get(i);
                    stack.offer(x);

                }
            }
            marked.add(temp);
        }

        return res;
        
    }
}