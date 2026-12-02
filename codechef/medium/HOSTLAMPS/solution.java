import java.util.*;
import java.lang.*;
import java.io.*;

class Codechef
{
    public static int serve(boolean[] x, int n ){
        int count = 0;
        
        for(int i=1; i<n; i++){
            if(x[i]) count++;
        }
        
        return count;
    }
    
	public static void main (String[] args) throws java.lang.Exception
	{
		// your code goes here
		Scanner sc = new Scanner(System.in);
		
		int x = 0;
	    x = sc.nextInt();
		
		
		while(x-- > 0){
    		
    		int y = 0;
    		
    		if(sc.hasNextInt()){
    		    y = sc.nextInt();
    		}
		    
		    boolean[] toggle = new boolean[y+1];
		    
    		for(int i=1; i<=y; i++){
    		    
    		    
    		    for(int j=i; j<=y; j+=i){
    		        
    		        toggle[j] = !toggle[j];
    		    }
    		    
    		    if(i<y && toggle[i])
    		    toggle[i+1] = !toggle[i+1]; 
    		}
    		
	        System.out.println(serve(toggle,toggle.length));
		}
		
    
	}
}
