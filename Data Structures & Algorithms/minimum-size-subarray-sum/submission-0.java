class Solution {
    public int minSubArrayLen(int target, int[] nums) {
        int l=0;
        int sum=0, length =Integer.MAX_VALUE;
        for(int r=0;r<nums.length;r++){
            sum=sum+nums[r];
            while(sum>=target){
                length = Math.min(length,(r-l+1));
                sum=sum-nums[l];
                l++;
            }
        }
        if(length!=Integer.MAX_VALUE) return length;
        else return 0;
        
    }
}
//n
//1