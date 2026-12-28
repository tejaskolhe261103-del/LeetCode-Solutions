class Solution {
    public void sortColors(int[] nums) {
        int left = 0;
        int mid=0;
        int right= nums.length - 1;
        while(mid<=right){
            switch(nums[mid]){
                case 0 :
                swap(nums,left,mid);
                mid++;
                left++;
                break;
                case 1:
                mid++;
                break;
                case 2:
                swap(nums,mid,right);
                right--;
                break;
            }
        }
        
    }
        public void swap(int[] nums, int i, int j) {
        int temp = nums[i];
        nums[i] = nums[j];
        nums[j] = temp;

}
}