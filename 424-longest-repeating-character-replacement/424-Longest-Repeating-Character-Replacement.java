class Solution {
    public int characterReplacement(String s, int k) {
        int[] Freq = new int[26];
        int left = 0;
        int maxWindow = 0;
        int maxFreq = 0;

        for (int right = 0; right < s.length(); right++) {

            Freq[s.charAt(right) - 'A']++;

            maxFreq = Math.max(maxFreq,
                    Freq[s.charAt(right) - 'A']);

            int Windowlength = right - left + 1;

            if (Windowlength - maxFreq > k) {
                Freq[s.charAt(left) - 'A']--;
                left++;
            }

            Windowlength = right - left + 1;
            maxWindow = Math.max(maxWindow, Windowlength);
        }

        return maxWindow;
    }
}