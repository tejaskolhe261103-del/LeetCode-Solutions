class Solution {
    public int removeDuplicates(int[] nums) {
        int n = nums.length;
        int j=0;
        int i=1;
        while(i<n){
            if(nums[i]!=nums[j]){
                j++;
                nums[j]=nums[i];
                
            }
            else{
                i++;
            }
        }
        return j+1;
    }
}