// Last updated: 12/22/2026, 2:25:20 PM
class Solution {
public:
    bool judgeCircle(string& moves) {
        int H=0, V=0;
        for(char c: moves){
            H+=(c=='R');
            H-=(c=='L');
            V+=(c=='U');
            V-=(c=='D');
        }
        return (H==0) & (V==0);
    }
};