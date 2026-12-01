class Solution {
    public static long gcd(long a, long b){
        
        while(b > 0){
            long t = a % b;
            a = b;
            b = t;
        }

        return a;
    }

    public static long lcm(long a, long b){
        return a * (b / gcd(a,b));
    }

    public static boolean isFeasible(long a, long b, long c , long ab, long bc, long ac, long abc, long k, long n){

        long count = k/a + k/b + k/c - k/ab - k/bc - k/ac + k/abc;
        return count >= n; 
    }

    public int nthUglyNumber(int n, int a, int b, int c) {
        
        long ab = lcm(a,b);
        long bc = lcm(b,c);
        long ac = lcm(a,c);
        long abc = lcm(ab,c);

        long left = 1L, right = 2000000000L;
        long result = -1;

        while(left <= right){

            long mid = left + (right - left) / 2;

            if(isFeasible(a,b,c,ab,bc,ac,abc,mid,n)){
                result = mid;
                right = mid-1;
            }
            else{
                left = mid+1;
            }
        }

        return (int) result;
    }
}