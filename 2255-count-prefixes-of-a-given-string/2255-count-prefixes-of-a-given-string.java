class Solution {
    public int countPrefixes(String[] words, String s) {
        int count =0;
        for(String w : words){
            if(s.startsWith(w,0)){
               count +=1; 
            }
        }
        return count;
        
    }
}