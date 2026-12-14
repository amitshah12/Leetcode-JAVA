import java.util.*;

/*
Leetcode-2301. Match Substring After Replacement
You are given two strings s and sub. You are also given a 2D character array mappings where mappings[i] = [oldi, newi] indicates that you may perform the following operation any number of times:

Replace a character oldi of sub with newi.
Each character in sub cannot be replaced more than once.

Return true if it is possible to make sub a substring of s by replacing zero or more characters according to mappings. Otherwise, return false.

A substring is a contiguous non-empty sequence of characters within a string.

Example 1:
Input: s = "fool3e7bar", sub = "leet", mappings = [["e","3"],["t","7"],["t","8"]]
Output: true
Explanation: Replace the first 'e' in sub with '3' and 't' in sub with '7'.
Now sub = "l3e7" is a substring of s, so we return true.

Example 2:
Input: s = "fooleetbar", sub = "f00l", mappings = [["o","0"]]
Output: false
Explanation: The string "f00l" is not a substring of s and no replacements can be made.
Note that we cannot replace '0' with 'o'.

Example 3:
Input: s = "Fool33tbaR", sub = "leetd", mappings = [["e","3"],["t","7"],["t","8"],["d","b"],["p","b"]]
Output: true
Explanation: Replace the first and second 'e' in sub with '3' and 'd' in sub with 'b'.
Now sub = "l33tb" is a substring of s, so we return true.

Constraints:
1 <= sub.length <= s.length <= 5000
0 <= mappings.length <= 1000
mappings[i].length == 2
oldi != newi
s and sub consist of uppercase and lowercase English letters and digits.
oldi and newi are either uppercase or lowercase English letters or digits.
*/

class Solution {
    public boolean matchReplacement(String s, String sub, char[][] mappings) {
        int m = s.length();
        int n = sub.length();

        // Step 1: Build a HashMap to store allowed replacements.
        // Key   = Original character
        // Value = Set of characters that can replace it.
        Map<Character, Set<Character>> mp = new HashMap<>();
        for(char[] mapping : mappings){
            char from = mapping[0];
            char to = mapping[1];

            // If 'from' doesn't exist, create a new HashSet.
            // Then add the allowed replacement character.
            mp.computeIfAbsent(from, k -> new HashSet<>()).add(to);
        }

        // Step 2: Try every possible starting position in string s.
        // We use m-n because we need at least n characters remaining.
        for(int i=0; i<=m-n; i++){
            
            // Assume the current substring is a valid match.
            boolean found = true;

             // Step 3: Compare each character of sub with
            // the corresponding character in s.
            for(int j=0; j<n; j++){
                // Character from the pattern string.
                char c1 = sub.charAt(j);
                // Corresponding character from string s.
                // i = starting position, j = current position in sub.
                char c2 = s.charAt(i+j);

                // A mismatch is invalid only if no allowed
                // replacement exists from c1 to c2.
                if(c1 != c2 && !mp.getOrDefault(c1, Collections.emptySet()).contains(c2)){
                    // Current substring cannot match.
                    found = false;
                    // No need to check remaining characters.
                    // Exit only the inner loop.
                    break;
                }
            }

            // If all n characters matched (directly or through
            // allowed replacements), we found our answer.
            if(found){
                return true;
            }
        }

        // No valid substring was found.
        return false;
    }

    public static void main(String[] args) {
        String s = "fool3e7bar";
        String sub = "leet";

        char[][] mappings = {{'e','3'}, {'t','7'}, {'t','8'}};

        Solution obj = new Solution();
        boolean ans = obj.matchReplacement(s, sub, mappings);

        System.out.println("Output: " + ans);
    }
}