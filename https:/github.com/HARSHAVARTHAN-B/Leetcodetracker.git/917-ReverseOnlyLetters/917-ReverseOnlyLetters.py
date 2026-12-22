# Last updated: 12/22/2026, 2:24:03 PM
class Solution(object):
    def reverseOnlyLetters(self, s):
        start = 0
        end = len(s) - 1
        s = list(s)
        while True:
            if start >= end:
                break
            
            if s[start].isalpha() and s[end].isalpha():
                s[start], s[end] = s[end], s[start]
                start += 1
                end -= 1
            
            elif not s[start].isalpha():
                start += 1
            
            else:
                end -= 1
        
        return ''.join(s)