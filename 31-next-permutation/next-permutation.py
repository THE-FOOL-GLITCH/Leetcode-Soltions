class Solution:
    def nextPermutation(self, nums: list[int]) -> None:
        pivot = -1
        for i in range(len(nums)-2,-1,-1):
            if nums[i]<nums[i+1]:
                pivot = i
                break
        if pivot == -1:
            nums.reverse()
            return  
        for j in range(len(nums)-1,pivot,-1):
            if nums[j]>nums[pivot]:
                nums[pivot],nums[j] = nums[j],nums[pivot]   
                break 
        nums[pivot + 1:] = reversed(nums[pivot + 1:])
        