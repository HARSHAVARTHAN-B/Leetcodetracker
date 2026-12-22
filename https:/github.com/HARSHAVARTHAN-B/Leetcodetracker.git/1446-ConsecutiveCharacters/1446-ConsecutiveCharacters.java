// Last updated: 12/22/2026, 2:23:03 PM
class Solution {
    public int maxPower(String s) {
        int count =1;
        int max = 1;

        for(int i=1; i<s.length(); i++){
            if(s.charAt(i-1) == s.charAt(i)){
                count++;
            } else {
                max = Math.max(max, count);
                count = 1;
            }
        }
        return Math.max(max, count);
    }
}