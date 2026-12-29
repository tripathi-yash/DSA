class Solution {
    public int videoStitching(int[][] clips, int time) {
        
        int[] fartherMost = new int[time];

        for(int[] clip : clips){
            int startTime = clip[0];
            int endTime = clip[1];

            if(startTime < time){
                fartherMost[startTime] = Math.max(fartherMost[startTime],endTime);
            }
        }

        int maxReach=0, prevEnd=0,numClips=0;
        for(int currentTime=0; currentTime<time; currentTime++){

            maxReach = Math.max(maxReach, fartherMost[currentTime]);
            
            if(maxReach <= currentTime) return -1;

            if(prevEnd == currentTime) {
                numClips++;
                prevEnd = maxReach;
            }
        }

        return numClips;
    }
}