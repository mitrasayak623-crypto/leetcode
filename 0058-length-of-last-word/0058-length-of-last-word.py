class Solution(object):
    def lengthOfLastWord(self, s):
       s = s.split()
       ans = len(s[-1])
       return ans
        