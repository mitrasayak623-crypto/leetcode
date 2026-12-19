class Solution(object):
    def thirdMax(self, nums):
       nums = list(set(nums))
       nums.sort()
       nums=nums[::-1]
       if len(nums)>=3:
         return nums[2]
       return nums[0]
    

