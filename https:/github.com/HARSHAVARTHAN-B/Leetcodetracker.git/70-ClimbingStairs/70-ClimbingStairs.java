// Last updated: 12/22/2026, 2:29:57 PM
class Solution {
    public int climbStairs(int n) {
        
        if(n <= 2){
            return n;
        }

        int firstStep = 1;
        int secondStep = 2;
        for(int i = 3; i <= n ; i++){
            int current = firstStep + secondStep;
            firstStep = secondStep;
            secondStep = current; 
        }

        return secondStep;

    }
}