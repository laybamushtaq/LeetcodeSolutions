class Solution {
    public int findMaxConsecutiveOnes(int[] nums) {
        int max = 0;
        int current = 0;
        
        for (int i = 0; i < nums.length; i++){
            if (nums[i]==1){
                current++;
                if (max<current){
                    max = current;
                }

            }
            if (nums[i]==0) {
                if (max<current){
                    max = current;
                }
                current = 0;
            }
        } return max;
    }
