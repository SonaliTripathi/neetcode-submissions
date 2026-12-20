class Solution {
    public int missingElement(int[] nums, int k) {
        for(int i=1;i<nums.length;i++){
            int missing = nums[i]-nums[i-1]-1;
            if(k<=missing){
                return nums[i-1]+k;
            }
            k=k-missing;
        }
        return nums[nums.length-1]+k;
    }
}
//n//1

//nums[i]-nums[i-1]-1 = number of missing elemnts
//missing <=k -> return nums[i-1]+k
//else -> before going to the next elemnt, update k
//k=k-missing - so that we can directly add k to nums[i-1] to get the kth missing elemnt.