class Solution {
    public int[] sortedSquares(int[] nums) {
        int n=nums.length;
        int []res=new int[n] ;


int i=0;
int j=n-1;
int k=n-1;
while(i<=j){
    int leftsq=nums[i]* nums[i];
int rightsq=nums[j]*nums[j];
    if(leftsq<rightsq){
        res[k]=rightsq;
        j--;
        k--;
    }
    else{
        res[k]=leftsq;
        i++;
        k--;
    }
}
return res;
    }}
