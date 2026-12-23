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
		
		int x = 0;
	    x = sc.nextInt();
	    
	    while(x-- > 0){
	        
		    int y = 0;
		    y = sc.nextInt();
	        String s = sc.next();
	        
	        boolean[] freqMap = new boolean[26];
	        Arrays.fill(freqMap,true);
	        
	        int i=0;
	        while(i<y){
	            
	            int current = s.charAt(i);
	            int runningLength = 0;
	            
	            while(i<y && current == s.charAt(i)){
	                runningLength++;
	                i++;
	            }
	            
	            if(runningLength %2 != 0){
	                freqMap[current-'a'] = false;
	            }
	        }
	        
	        StringBuilder sb = new StringBuilder();
	        for(int j=0; j<26;j ++){
	            if(freqMap[j]){
	                sb.append((char)(j+'a'));
	            }
	        }
		    
		    System.out.println(sb.toString());
	    }
	}
}
