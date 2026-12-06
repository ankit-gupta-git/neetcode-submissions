class Solution {
    public int[] twoSum(int[] nums, int target) {
        // for (int i = 0; i < nums.length; i++) {
        //     int first = nums[i];

        //     for(int j = i + 1; j < nums.length; j++) {
        //         int second = nums[j];
        //         int sum = first + second;
        //         if(sum == target) {
        //             return new int[] {i, j};
        //         }
        //     }
        // }

        HashMap<Integer, Integer> map = new HashMap<>();

        for (int i = 0; i < nums.length; i++) {
            int lookingfor = target - nums[i];

            if(map.containsKey(lookingfor)) {
                return new int[] {
                    map.get(lookingfor),
                    i
                };
            }
            map.put(nums[i], i);
        }
        return new int[] {
            -1, -1
        };
    }
}
