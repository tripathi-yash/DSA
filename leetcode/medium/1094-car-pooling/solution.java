class Solution {
    public boolean carPooling(int[][] trips, int capacity) {
        
        int[] arr = new int[1001];

        for(int i=0; i<trips.length; i++){
            int passengers = trips[i][0];
            int left = trips[i][1];
            int right = trips[i][2];

            arr[left]+=passengers;
            arr[right]-=passengers;
        }

        for(int i=1; i<1001; i++){
            arr[i] += arr[i-1];
        }

        for(int j=0; j<1001; j++){
            if(arr[j] > capacity) return false;
        }

        return true;
    }
}