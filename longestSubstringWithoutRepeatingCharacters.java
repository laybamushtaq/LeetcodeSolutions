class Solution {
    public int lengthOfLongestSubstring(String s) {
        HashSet<Character> x = new HashSet<>();
        int left = 0;
        int max = 0;

        for (int right = 0; right < s.length(); right++) {

            while (x.contains(s.charAt(right))) {
                x.remove(s.charAt(left));
                left++;
            }

            x.add(s.charAt(right));

            max = Math.max(max, x.size());
        }
            return max;
        }
}
