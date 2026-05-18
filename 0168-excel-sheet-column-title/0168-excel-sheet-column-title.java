class Solution {
    public String convertToTitle(int columnNumber) {
       StringBuilder result = new StringBuilder();

        while (columnNumber > 0) {
            // Adjust because Excel columns are 1-based (A=1, ..., Z=26)
            columnNumber--;

            // Get the current character
            char ch = (char) ('A' + (columnNumber % 26));
            result.append(ch);

            // Move to the next position
            columnNumber /= 26;
        }

        // Characters are generated in reverse order
        return result.reverse().toString(); 
    }
}