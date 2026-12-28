class Solution:
    def findDisappearedNumbers(self, nums: list[int]) -> list[int]:
        seen = set(nums)
        arr = []
        for i in range(1,len(nums)+1):
            if i not in seen:
                arr.append(i)
        return arr