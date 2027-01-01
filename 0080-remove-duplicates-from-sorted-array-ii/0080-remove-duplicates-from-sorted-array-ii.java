class Solution {
    public int removeDuplicates(int[] nums) {
        if(nums.length <= 2){
            return nums.length;
        }

        int slowPointer = 2;
        for(int fastPointer =2; fastPointer < nums.length; fastPointer++){
            if(nums[slowPointer-2] != nums[fastPointer]){
                nums[slowPointer] = nums[fastPointer];
                slowPointer ++;
            }
        }
        return slowPointer;
    }
}