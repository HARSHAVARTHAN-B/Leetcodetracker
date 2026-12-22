# Last updated: 12/22/2026, 2:22:39 PM
class Solution:
    def sortSentence(self, s: str) -> str:
        words = s.split()
        ans = [""] * len(words)

        for word in words:
            pos = int(word[-1]) - 1
            ans[pos] = word[:-1]

        return " ".join(ans)