# Last updated: 12/22/2026, 2:21:43 PM
class Solution:
    def minRotations(self, s: str) -> int:
        total_rotations=0
        current_digit=0
        for char in s:
            target_digit=int(char)
            diff=abs(target_digit-current_digit)
            total_rotations+=min(diff,10-diff)
            current_digit=target_digit
        return total_rotations
        print(minRotations("0192837465"))
        print(minRotations("1200210200"))