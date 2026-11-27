class Solution {
    public int[] productExceptSelf(int[] nums) {
    /*
    1. Create a left array with product of all left elements except self
    2. Create a right array with product of all right elements except self
    3. Result = left[i] * right[i]
    */
    //nums:   1     2    3     4     5
    //left:   1     1    2     6      24 
    //right:  120   60   20    5      1
    //Result: 120   60   40    30     24
      int len = nums.length;
      int[] left = new int[len];  
      int[] right = new int[len];
      int[] result = new int[len];

      left[0] = 1;
      for(int i=1; i< len; i++) {
        left[i] = left[i-1] * nums[i-1];
      }

      right[len-1] = 1;
      for(int i=len-2; i >= 0; i--) {
        right[i] = right[i+1] * nums[i+1];
      }

      for(int i=0; i<len; i++) {
        result[i] = left[i]* right[i];
      }
      return result;
    }
}
