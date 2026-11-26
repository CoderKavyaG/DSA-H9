import java.util.HashMap;
import java.util.Map;

class Solution {
    public String reorganizeString(String s) {
        int n = s.length();
        Map<Character, Integer> freq = new HashMap<>();
        char maxChar = s.charAt(0);
        int maxFreq = 0;

        for (char c : s.toCharArray()) {
            int count = freq.getOrDefault(c, 0) + 1;
            freq.put(c, count);
            if (count > maxFreq) {
                maxFreq = count;
                maxChar = c;
            }
        }

        if (maxFreq > (n + 1) / 2) {
            return "";
        }

        char[] res = new char[n];
        int idx = 0;

        while (freq.get(maxChar) > 0) {
            res[idx] = maxChar;
            idx += 2;
            freq.put(maxChar, freq.get(maxChar) - 1);
        }

        for (Map.Entry<Character, Integer> entry : freq.entrySet()) {
            char c = entry.getKey();
            int count = entry.getValue();
            while (count > 0) {
                if (idx >= n) {
                    idx = 1;
                }
                res[idx] = c;
                idx += 2;
                count--;
            }
        }

        return new String(res);
    }
}
