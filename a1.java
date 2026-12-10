package AI;
public class a1 {

    public static int longestSubarraySlidingWindow(int[] arr, int k) {

        int left = 0;
        int right = 0;

        long currentSum = 0;
        int maxLength = 0;

        for (left = 0; left < arr.length; left++) {

            currentSum += arr[left];

            while (currentSum > k && right <= left) {
                currentSum -= arr[right];
                right++;
            }

            if (currentSum < 0) {
                currentSum = 0;
                right = left + 1;
            }

            if (currentSum == k) {
                maxLength = Math.max(maxLength, left - right + 1);
            }
        }

        return maxLength;
    }
}