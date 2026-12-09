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
    		
		    List<Integer> list = new ArrayList<>();
    		
    		for(int i=0; i<y; i++){
    		    list.add(sc.nextInt());
    		}
    		
    	    int totalCost = 0;
    	    int minSoFar = Integer.MAX_VALUE;
    	    
    	    for(int i=0; i < list.size(); i++){
    	        
    	        minSoFar = Math.min(minSoFar, list.get(i));
    	        totalCost += minSoFar;
    	    }
    	    
    	    System.out.println(totalCost);
		}    
	}
	
}
