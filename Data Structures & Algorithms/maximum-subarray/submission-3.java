class Solution {
    public int maxSubArray(int[] nums) {

        int N = nums.length;

        int res[] = new int[N];
        res[0]=nums[0];

        int sum = res[0];

        for(int i=1; i<N; i++) {
            
          res[i] = Math.max(nums[i], res[i-1] + nums[i]);

          sum = Math.max(res[i], sum);

        }

        return sum;
        
    }
}
