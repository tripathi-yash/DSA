import java.util.*;
import java.lang.*;
import java.io.*;

class Codechef
{
   
	public static void main (String[] args) throws java.lang.Exception
	{
		// your code goes here
		Scanner sc = new Scanner(System.in);
		
		
		int x = 0;
		int y = 0;
		
		if(sc.hasNextInt()){
		    x = sc.nextInt();
		}
		
		
		while(x-- > 0){
		    
		    y = sc.nextInt();
		    int count = 0;
		    
		    boolean[] seen = new boolean[101];
		    
    		int[] arr = new int[y];
		    
    		for(int i=0; i<y; i++) arr[i] = sc.nextInt();
		    
		    seen[arr[0]] = true;
    		for(int i=1; i<y; i++){
    		    
    		    if(arr[i] != arr[i-1] && seen[arr[i]]) count++;
    		    
    		    seen[arr[i]] = true;
    		}
    		    
    		
		    System.out.println(count);
		}
    
	}
}
