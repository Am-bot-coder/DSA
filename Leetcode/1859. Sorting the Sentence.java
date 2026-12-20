class Solution {
    public String sortSentence(String s) {
        String temp[] = s.split(" ");
        int n = temp.length;
        String resTemp[] = new String[n];

        for(int i=0;i<n;i++){
            StringBuilder x = new StringBuilder(temp[i]);
            int sz = x.length();
            int idx = (x.charAt(sz-1) - '0'-1);
            x.deleteCharAt(sz-1);
            resTemp[idx] = x.toString(); 
        }

        StringBuilder str = new StringBuilder();

        for(int i=0;i<n;i++){
            str.append(" ").append(resTemp[i]);
        }
        str.deleteCharAt(0);

        return str.toString();



    }
}