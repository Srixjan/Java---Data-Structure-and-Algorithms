public class mostConsecutiveOnesIII {
    public int longestOnes(int[] nums, int k) {
        int n = nums.length;
        int l = 0, r = 0;
        int zeroes = 0, maxLen = 0;
        while(r < n) {
            if (nums[r] == 0) {
                zeroes++;
            }

            if (zeroes > k) {
                if(nums[l] == 0) {
                    zeroes--;
                }
                l++;
            }

            if (zeroes <= k) {
                int len = r - l + 1;
                maxLen = Math.max(maxLen, len);
            }
            r++;
        }
        return maxLen;
    }

    public static void main(String[] args) {
        int[] input = {1, 1, 1, 0, 0, 0, 1, 1, 1, 1, 0};
        int k = 2;  
        
        mostConsecutiveOnesIII most = new mostConsecutiveOnesIII();

        int length = most.longestOnes(input, k);
        
        System.out.println("Length of longest substring with at most " + k + " zeros: " + length);
    }
}
