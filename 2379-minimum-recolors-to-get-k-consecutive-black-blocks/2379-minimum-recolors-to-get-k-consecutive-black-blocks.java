class Solution {
    public int minimumRecolors(String blocks, int k) {
        char b[] = blocks.toCharArray(); 
        int n = b.length;
        int result = Integer.MAX_VALUE;
        for(int i=0; i<=n-k; i++){
            int w = 0;
            for(int j = i; j-i+1 <= k; j++){
                if(b[j] == 'W'){
                    w++;
                }
            }
            result = Math.min(result, w);
        }
        return result;
    }
}