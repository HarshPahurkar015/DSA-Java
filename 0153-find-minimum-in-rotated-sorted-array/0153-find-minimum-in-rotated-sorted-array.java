class Solution {
    public int findMin(int[] arr) {
        int n = arr.length;
        int low = 0;
        int high = n-1;
        int ans = Integer.MAX_VALUE;
        while(low <= high){
            int mid = (low+high)/2;
            if(arr[high] >= arr[low]){
                ans = Math.min(ans, arr[low]);
                break;
            }
            if(arr[mid] >= arr[low]){
                ans = Math.min(ans, arr[low]);
                low = mid+1;
            }else{
                high = mid-1;
                ans = Math.min(ans, arr[mid]);
            }
        }
        return ans;
    }
}