class Solution {
    public void merge(int[] nums1, int m, int[] nums2, int n) {
        int firstPointer = m-1;
        int secondPointer = n-1;
        int mergedPointer = m+n-1;

        while(secondPointer >=0){
            if(firstPointer >= 0 && nums1[firstPointer] > nums2[secondPointer]){
                nums1[mergedPointer] = nums1[firstPointer];
                firstPointer --;
            }
            else{
                nums1[mergedPointer] = nums2[secondPointer];
                secondPointer --;
            }
            mergedPointer --;
        }
    }
}