package strings;

import java.util.HashMap;
import java.util.Map;

/**
 * Problem: Find the length of the longest substring without repeating characters.
 * Approach: Sliding window with HashMap tracking last-seen index - O(n) time.
 */
public class LongestSubstringWithoutRepeats {
    public static int lengthOfLongestSubstring(String s) {
        Map<Character, Integer> lastIndex = new HashMap<>();
        int maxLen = 0;
        int windowStart = 0;
        for (int i = 0; i < s.length(); i++) {
            char c = s.charAt(i);
            if (lastIndex.containsKey(c) && lastIndex.get(c) >= windowStart) {
                windowStart = lastIndex.get(c) + 1;
            }
            lastIndex.put(c, i);
            maxLen = Math.max(maxLen, i - windowStart + 1);
        }
        return maxLen;
    }

    public static void main(String[] args) {
        System.out.println(lengthOfLongestSubstring("abcabcbb")); // 3
        System.out.println(lengthOfLongestSubstring("bbbbb"));    // 1
    }
}
