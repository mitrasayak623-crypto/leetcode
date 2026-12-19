class Solution(object):
    def decrypt(self, code, k):
        n = len(code)
        if k==0:
            return [0]*n
        code = code + code
        ans = []
        for i in range(n):
            if k>0:
                ans.append(sum(code[i+1:i+k+1]))
            else:
                ans.append(sum(code[i+n+k:i+n]))
        return ans

        