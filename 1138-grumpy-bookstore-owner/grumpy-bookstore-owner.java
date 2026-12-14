class Solution {
    public int maxSatisfied(int[] customers, int[] grumpy, int minutes) {
        int totalcustomer=0;
        for(int i=0;i<grumpy.length;i++){
         if(grumpy[i] == 0){
            totalcustomer += customers[i];
          }
        }
        int sum=0;
        int left=0;
        int max=0;
        for(int right=0;right<grumpy.length;right++){
            if(grumpy[right] == 1){
                sum += customers[right];
            }
            if((right-left+1) == minutes){
               max = Math.max(sum,max);
               if(grumpy[left]==1){
                sum -= customers[left];
               }left++;
            }
        }
        return totalcustomer+max;
    }
}