class Solution:
    def minDeletion(self, s: str, k: int) -> int:
        c = sorted(Counter(s).values())
        return sum(c[:-k])