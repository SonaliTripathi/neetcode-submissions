class Solution {
    public List<Integer> findClosestElements(int[] arr, int k, int x) {
        int l=0,r=arr.length-1;
        List<Integer> result = new ArrayList<>();

        while(r-l+1>k){
            if(Math.abs(x-arr[l])<= Math.abs(x-arr[r])){
                r--;
            }
            else{
                l++;
            }
        }
        for(int i=l;i<=r;i++){
            result.add(arr[i]);
        }
        System.out.println(result);
        return result;
    }
}
//n-k
//k