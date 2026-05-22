class Solution {
    public int rob(int[] nums) {
         if(nums.length == 1){   
         return nums[0];
         }
         if(nums.length ==2) return Math.max(nums[0], nums[1]);
       /*Robbery Round 1: Including First House, Excluding Last House*/
       int[] Round1HouseProfitTracker   = new int[nums.length-1];
        Round1HouseProfitTracker[0]     = nums[0];
        Round1HouseProfitTracker[1]     = Math.max(nums[0], nums[1]);
        for(int i = 2; i< nums.length-1; ++i){

            Round1HouseProfitTracker[i] = 
                Math.max(nums[i] +Round1HouseProfitTracker[i-2], Round1HouseProfitTracker[i-1]);
        }
        int Round1MaxProfit = Round1HouseProfitTracker[nums.length-2];

        /*Robbery Round 2: Exclude First House, Include Last House*/
        int[] Round2HouseProfitTracker     = new int[nums.length-1];
        Round2HouseProfitTracker[0]        = nums[1];
        Round2HouseProfitTracker[1]        = Math.max(nums[1], nums[2]);
        for(int i = 2; i < nums.length-1; ++i){
             Round2HouseProfitTracker[i] = 
                Math.max(nums[i+1] +Round2HouseProfitTracker[i-2], Round2HouseProfitTracker[i-1]);
        }
        int Round2MaxProfit = Round2HouseProfitTracker[nums.length-2];
        /*Now Counting Maximum Profit*/
        int MaximumProfitAchieved = Math.max(Round1MaxProfit , Round2MaxProfit);
        return MaximumProfitAchieved;
    }
}
    
