class Solution {
    public boolean hasDuplicate(int[] nums) {
        // Set<Integer> set = new HashSet<>();

        // for(int i = 0; i < nums.length; i++) {
        //     if(set.contains(nums[i])) {
        //         return true;
        //     } else {
        //         set.add(nums[i]);
        //     }
        // } 
            Arrays.sort(nums);

            for (int i = 0; i < nums.length - 1; i++){ 
                if(nums[i] == nums[i + 1]){
                    return true;
                }
            }
        return false;
    }
}