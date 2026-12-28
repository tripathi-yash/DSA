import java.util.*;
import java.lang.*;
import java.io.*;

class Codechef
{
    public static int serve(int x, int y){
        return x * y;
    }
	public static void main (String[] args) throws java.lang.Exception
	{
		// your code goes here
		Scanner sc = new Scanner(System.in);
		
		int t = sc.nextInt();
		
		while(t-->0){
		    
    		int n = sc.nextInt();
    		String s = sc.next();
    		
    		int l=0,r=1,skipIdx=-1;
    		
    		while(r<n){
    		    if(s.charAt(r)-'a' < s.charAt(l)-'a'){
    		        skipIdx=l;
    		        break;
    		    }
    		    r++;
    		    l++;
    		}
    		
    		if(skipIdx == -1){
    		    skipIdx=r-1;
    		}
    		
    		StringBuilder sb = new StringBuilder(n-1);
    		
    		for(int i=0; i<n; i++){
    		    if(i==skipIdx) continue;
    		    sb.append(s.charAt(i));
    		}
    		
    		System.out.println(sb.toString());
		}
	}
}
