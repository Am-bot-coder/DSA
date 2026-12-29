class Solution {
    public String removeDuplicates(String s, int k) {
        ArrayDeque<Character> charStack  = new ArrayDeque<>();
        ArrayDeque<Integer> countStack  = new ArrayDeque<>();
        int n = s.length();
        if(k==1){
            return "";
        }
        for(int i = 0;i<n;i++){
            Character temp = s.charAt(i);
            if(charStack.size()==0){
                charStack.push(temp);
                countStack.push(1);
            }
            else{
                if(temp!=charStack.peek()){
                    charStack.push(temp);
                    countStack.push(1);
                }
                else{
                    charStack.push(temp);
                    countStack.push(countStack.peek()+1);
                }

                if(countStack.peek()==k){
                    for(int j=0;j<k;j++){
                        charStack.pop();
                        countStack.pop();
                    }
                }
            }
        }


        StringBuilder sb = new StringBuilder();
        for (Character item : charStack) {
            sb.append(item);
        }

        return sb.reverse().toString();
    }
}