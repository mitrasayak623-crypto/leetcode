class Solution(object):
    def trap(self, height):
        l, r = 0, len(height)-1
        left = right = ans = 0

        while l < r:
            if height[l] < height[r]:
                left = max(left, height[l])
                ans += left - height[l]
                l += 1
            else:
                right = max(right, height[r])
                ans += right - height[r]
                r -= 1

        return ans