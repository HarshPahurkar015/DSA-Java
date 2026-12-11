class Solution {
    public boolean canMakeSubsequence(String s, String t) {
        int n = s.length();
        int m = t.length();

        if(n > m){
            return false;
        }

        int i = 0;  // Without replacement
        int k = 0;  // With at most one replacement
        int j = 0;  // Pointer for string t

        while(k < n && j < m){

            if(s.charAt(k) == t.charAt(j)){
                k++;
            }

            k = Math.max(k, i + 1);

            if(i < n && s.charAt(i) == t.charAt(j)){
                i++;
            }

            j++;
        }

        return k == n;
    }
}