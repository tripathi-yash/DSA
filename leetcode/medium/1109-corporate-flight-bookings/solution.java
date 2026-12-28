class Solution {
    public int[] corpFlightBookings(int[][] bookings, int n) {
        int[] arr = new int[n+1];

        for(int i=0; i<bookings.length; i++){
            int left = bookings[i][0]-1;
            int right = bookings[i][1]-1;
            int bookns = bookings[i][2];

            // while(left<=right){
            //     arr[left] += bookns; 
            //     left++;
            // }

            arr[left] += bookns;
            arr[right+1] -=bookns;
        }

        for(int i=1; i<n+1; i++){
            arr[i] = arr[i-1] + arr[i];
        }

        int[] ans = new int[n];
        for(int j=0; j<n; j++){
            ans[j] = arr[j];
        }

        return ans;
    }
}