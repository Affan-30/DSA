// O[n2] solution
class Solution {
    public int[] productExceptSelf(int[] nums) {
        int n = nums.length;
        int[] prefix = new int[n];

        int[] suffix = new int[n];

        for(int i=0; i<n; i++){
            int a = i+1;
            int prod = 1;
            while(a < n){
                prod = prod * nums[a];
                a++;
            }
            prefix[i] = prod; 
        }

        for(int i=n-1; i>=0; i--){
           int a = i-1;
            int prod = 1;
            while(a >= 0){
                prod = prod * nums[a];
                a--;
            }
            suffix[i] = prod; 
        }

        for(int i=0; i<n; i++){
          nums[i] = prefix[i] * suffix[i];
        }
        return nums;
    }
}

// O[n] SOlution
class Solution {
    public int[] productExceptSelf(int[] nums) {
        int n = nums.length;
        int[] ans = new int[n];
        int prefix = 1;
        for (int i = 0; i < n; i++) {
            ans[i] = prefix;
            prefix *= nums[i];
        }
        int suffix = 1;
        for (int i = n - 1; i >= 0; i--) {
            ans[i] *= suffix;
            suffix *= nums[i];
        }
        return ans;
    }
}
