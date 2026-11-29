class Solution {
    public int[] twoSum(int[] nums, int target) {

        Map<Integer,Integer> tsMap = new HashMap<>();
        for (int i=0; i < nums.length; i++){
         

            int complement = target - nums[i];
            if (tsMap.containsKey(complement)){
                return new int[]{tsMap.get(complement),i};
            }
               tsMap.put(nums[i],i);

        }
         return new int[]{-1,-1};
        
    }
}
