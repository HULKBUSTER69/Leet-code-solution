class Solution {
    public double findMaxAverage(int[] nums, int k) {
        if(nums.length == 1) return nums[0];
        double sum=0;
        for(int i=0;i<k;i++){
            sum += nums[i];
        }
          double max=Integer.MIN_VALUE;
        for(int i=k;i<nums.length;i++){
            max = Math.max(max,(sum/k));
             sum = sum + (nums[i] - nums[i-k]);
        } max = Math.max(max,(sum/k));
        
        return max;
    }
}