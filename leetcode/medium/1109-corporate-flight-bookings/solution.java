class Solution {
    public int[] corpFlightBookings(int[][] bookings, int n) {
        int[] arr = new int[n];

        for(int i=0; i<bookings.length; i++){
            int left = bookings[i][0]-1;
            int right = bookings[i][1]-1;
            int bookns = bookings[i][2];

            while(left<=right){
                arr[left] += bookns; 
                left++;
            }
        }

        return arr;
    }
}