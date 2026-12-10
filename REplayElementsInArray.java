class Solution {
    public int[] arrayChange(int[] nums, int[][] operations) {
        HashMap<Integer, Integer> map = new HashMap<>();
    
        for(int i = operations.length - 1; i >= 0; i--){
            int old = operations[i][0];
            int n = operations[i][1];
             if (map.containsKey(n)) {
                map.put(old, map.get(n));
            } else {
                map.put(old, n);
            }
        }

          for (int i = 0; i < nums.length; i++) {
            if (map.containsKey(nums[i])) {
                nums[i] = map.get(nums[i]);
            }
        }
  return nums;
    }
}
