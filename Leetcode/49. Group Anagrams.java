class Solution {
    public List<List<String>> groupAnagrams(String[] strs) {
        HashMap<String,List<String>> map  = new HashMap<>();


        List<List<String>>res = new ArrayList<>();
        int n = strs.length;
        for(int i=0;i<n;i++){

            String temp1 = strs[i];
            char[] c = temp1.toCharArray();

            Arrays.sort(c);
            String temp2 = new String(c);

            List<String>tArr = map.getOrDefault(temp2,new ArrayList<String>());
            tArr.add(temp1);
            map.put(temp2,tArr);       
        }

        if(map.size()==0){
            List<String>temp = new ArrayList<>();
            temp.add("");
            res.add(temp);
            return res;
        }

        Set<String>s = map.keySet();
        Iterator itr = s.iterator();
        while(itr.hasNext()){
            res.add(map.get(itr.next()));            
        }

        return res;
    }
    
}