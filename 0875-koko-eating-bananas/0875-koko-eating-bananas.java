class Solution {
    public static int findMax(int piles[]){
        int maxi = Integer.MIN_VALUE;
        for(int i=0; i<piles.length; i++){
            maxi = Math.max(piles[i], maxi);
        }

        return maxi;
    }
    public static int calculateHour(int piles[], int hourly){
        double totalH = 0;
        for(int i=0; i<piles.length; i++){
            totalH += Math.ceil((double)piles[i]/hourly);
        }
        return (int)totalH;
    }
    public int minEatingSpeed(int[] piles, int h) {
        int low = 1;
        int high = findMax(piles);
        while(low <= high){
            int mid = low + (high-low)/2;
            int totalH = calculateHour(piles, mid);
            if(totalH <= h){
                high = mid-1;
            }else{
                low = mid+1;
            }
        }

        return low;
    }
}