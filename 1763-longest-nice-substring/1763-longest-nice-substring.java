class Solution {
    public String longestNiceSubstring(String s) {
        String longest = "";
        int n = s.length();

        for (int i = 0; i < n; i++) {
            Set<Character> seen = new HashSet<>();
            for (int j = i; j < n; j++) {
                seen.add(s.charAt(j));
                if (isNice(seen) && (j - i + 1) > longest.length()) {
                    longest = s.substring(i, j + 1);
                }
            }
        }
        return longest;
    }

    private boolean isNice(Set<Character> seen) {
        for (char c : seen) {
            if (!seen.contains(Character.toLowerCase(c)) || 
                !seen.contains(Character.toUpperCase(c))) {
                return false;
            }
        }
        return true;
    }
}
