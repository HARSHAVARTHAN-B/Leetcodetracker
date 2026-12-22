// Last updated: 12/22/2026, 2:22:43 PM
class Solution {
    public String truncateSentence(String s, int k) {
        int c=0;
        for(int i=0;i<s.length();i++){
            if(s.charAt(i)==' '){
                c+=1;
            }
            if(c==k){
                return s.substring(0,i);
            }
        }
        return s;
    }   
}