class Solution(object):
    def countPrimes(self, n):
        nums = [True] * n

        if n <= 2:
            return 0

        nums[0] = False
        nums[1] = False

        for i in range(2, int(n**0.5) + 1):
            if nums[i]:
                for j in range(i*i, n, i):
                    nums[j] = False

        count = 0

        for i in range(2, n):
            if nums[i]:
                count += 1

        return count