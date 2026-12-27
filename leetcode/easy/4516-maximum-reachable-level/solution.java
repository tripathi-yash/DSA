class Solution {
    public int maxLevel(int x, int fastRate, int slowRate, int t) {

        while(t>=fastRate){
            if(x<70){
                x += 1;
            }else break;

            t-=fastRate;
        }

        while(t>=slowRate && x < 100){
            if(x>=70){
                x += 1;
            }else break;

            t-=slowRate;
        }

        return x;
    }
}