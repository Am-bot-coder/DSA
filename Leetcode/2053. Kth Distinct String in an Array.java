class Solution {
    public String kthDistinct(String[] arr, int k) {
        Map<String,Integer>map = new LinkedHashMap<>();
        int n = arr.length;
        for(int i=0;i<n;i++){
            String temp = arr[i];
            map.put(temp,map.getOrDefault(temp,0)+1);            
        }
        Set<String>keys = map.keySet();
        int i = 0;
        for(String key:keys){
            if(map.get(key)==1){
                i++;
            }
            if(i==k){
                return key;
            }
        }
        return "";
    }
}