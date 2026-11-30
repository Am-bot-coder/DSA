class Solution {
    public int maxRepeating(String sequence, String word) {
        int res = 0;

        res = recurSive(sequence,word,word);

        return res;

    }

    public int recurSive(String sequence, String word,String cc){
        if(!sequence.contains(word)){
            return 0;
        }
        return recurSive(sequence,word.concat(cc),cc)+1;
    }
}