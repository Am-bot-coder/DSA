class Solution {
    public boolean canConstruct(String ransomNote, String magazine) {

        HashMap<Character,Integer>map = new HashMap<>();
        int m = magazine.length();
        int r = ransomNote.length();

        for(int i=0;i<m;i++){
            map.put(magazine.charAt(i),map.getOrDefault(magazine.charAt(i),0)+1);

        }
        for(int i = 0;i<r;i++){
            Integer temp = map.getOrDefault(ransomNote.charAt(i),0)-1;
            if(temp<0){
                return false;
            }
            else{
                map.put(ransomNote.charAt(i),temp);
            }
        }


        return true;

       
    }
}