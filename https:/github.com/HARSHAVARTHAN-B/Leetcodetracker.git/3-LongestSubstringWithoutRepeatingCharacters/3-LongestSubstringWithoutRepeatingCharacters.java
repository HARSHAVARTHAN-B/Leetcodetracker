// Last updated: 12/22/2026, 2:31:48 PM
    class Solution {
        public int lengthOfLongestSubstring(String s) {

            Map<Character,Integer> map = new HashMap<>();
            int max = 0, left = 0;

            for(int i=0; i<s.length(); i++){
                char c = s.charAt(i);
                //get previous value for that char
                int previous = map.getOrDefault(c, -1); //if this is first occurrence then prev = -1
                //char should have occured and prev is inside the window
                if(previous != -1 && previous >= left){ 
                        left = previous + 1; //remove the repeating char from window
                }
                int diff = i-left+1; //now find the len diff
                max = diff > max ? diff : max; 
                map.put(c, i); //update its new current position
            } 
            return max;
        }
    }