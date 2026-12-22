// Last updated: 12/22/2026, 2:22:06 PM
class Solution {
    public List<Integer> findWordsContaining(String[] words, char x) {
        List<Integer> list=new ArrayList<>(words.length);
        for(int j=0;j<words.length;j++){
            if(words[j].indexOf(x)!=-1){
                list.add(j);
            }
        }    
        return list;
        
    }
}