class Solution {
    public int threeSumClosest(int[] nums, int target) {
        Arrays.sort(nums);
        int sum1 = nums[0]+nums[1]+nums[2];
        for(int i=0; i<nums.length-2; i++){
           int l=i+1;
           int r=nums.length-1;
            
            while(l<r){
                int sum2 = nums[i]+nums[l]+nums[r];

                if(Math.abs(target-sum2)<Math.abs(target-sum1)){
                    sum1 = sum2;
                
            }
                if(sum2 == target){
                    return sum2;
                }else if(sum2<target){
                    l++;
                }else{
                    r--;
                }
            }
        }
        return sum1;
    }
}