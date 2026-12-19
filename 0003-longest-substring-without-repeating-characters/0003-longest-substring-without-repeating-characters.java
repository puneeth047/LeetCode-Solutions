class Solution {
    public int lengthOfLongestSubstring(String s) {
        int[] present = new int[128];

        int left = 0;
        int maxLen = 0;

        for (int right = 0; right < s.length(); right++) {
            int currentIndex = s.charAt(right);

            while (present[currentIndex] == 1) {
                int leftIndex = s.charAt(left);
                present[leftIndex] = 0;
                left++;
            }

            present[currentIndex] = 1;
            maxLen = Math.max(maxLen, right - left + 1);
        }

        return maxLen;
    }
}