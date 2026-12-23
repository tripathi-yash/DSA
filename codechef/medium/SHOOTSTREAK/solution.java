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
		
		if(sc.hasNextInt()){
		    x = sc.nextInt();
		}
		
		while(x-->0){
		    
    		int y = 0;
    	    y = sc.nextInt();
    	    
    		String s = sc.next();
    		
    		boolean lastBitOne = false;
    		int score = 0;
    		
    		for(int i=0; i<y; i++){
    		    
    		    if(i==0 && s.charAt(i)=='1'){
    		        lastBitOne = true;
    		        score++;
    		    }
    		    else if(lastBitOne && s.charAt(i)=='1'){
    		        lastBitOne = true;
    		        score+=2;
    		    }
    		    else if(!lastBitOne && s.charAt(i)=='1'){
    		        lastBitOne = true;
    		        score++;
    		    }
    		    else {
    		        lastBitOne = false;
    		    }
    		}
    		
    		System.out.println(score);
		}
	}
}
