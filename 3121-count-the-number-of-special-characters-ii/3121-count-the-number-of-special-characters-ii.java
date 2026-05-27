class Solution {
    public int numberOfSpecialChars(String word) {
        
        int[] lastSmall = new int[26];
        int[] firstCapital = new int[26];
        
        // initialize
        for(int i = 0; i < 26; i++) {
            lastSmall[i] = -1;
            firstCapital[i] = -1;
        }

        // store last occurrence of lowercase
        // and first occurrence of uppercase
        for(int i = 0; i < word.length(); i++) {
            
            char ch = word.charAt(i);

            if(ch >= 'a' && ch <= 'z') {
                lastSmall[ch - 'a'] = i;
            }
            else {
                int idx = ch - 'A';

                if(firstCapital[idx] == -1) {
                    firstCapital[idx] = i;
                }
            }
        }

        int count = 0;

        // check condition
        for(int i = 0; i < 26; i++) {

            if(lastSmall[i] != -1 &&
               firstCapital[i] != -1 &&
               lastSmall[i] < firstCapital[i]) {

                count++;
            }
        }

        return count;
    }
}