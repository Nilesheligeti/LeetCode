class Solution {
    public boolean isIsomorphic(String s, String t) {
        if (s.length() != t.length()) {
            return false;
        }

        // Arrays to store character mappings for all ASCII characters
        char[] mapST = new char[256]; // s -> t
        char[] mapTS = new char[256]; // t -> s

        for (int i = 0; i < s.length(); i++) {
            char c1 = s.charAt(i);
            char c2 = t.charAt(i);

            // If both characters are not mapped yet, create the mapping
            if (mapST[c1] == 0 && mapTS[c2] == 0) {
                mapST[c1] = c2;
                mapTS[c2] = c1;
            }
            // If existing mapping does not match, strings are not isomorphic
            else if (mapST[c1] != c2 || mapTS[c2] != c1) {
                return false;
            }
        }

        return true;
    }
}