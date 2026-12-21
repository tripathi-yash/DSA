import java.util.*;
import java.lang.*;
import java.io.*;

class Codechef
{
	public static void main (String[] args) throws java.lang.Exception
	{
		// your code goes here
		Scanner sc = new Scanner(System.in);
		
		int t = sc.nextInt();
		
		while(t-- > 0){
		    
    		int x = 0;
    		
    		if(sc.hasNextInt()){
    		    x = sc.nextInt();
    		}
    		
    		int[] taraReads = new int[x];
    		int[] neelReads = new int[x];
    		
    		int taraStreak = 0, neelStreak = 0;
    		int taraMax = 0, neelMax = 0;
    		
    		for(int i=0; i<x; i++){
    		    
    		    taraReads[i] =sc.nextInt();
    		    if (taraReads[i] != 0) {
    		        taraStreak++;
    		    }
    		    else taraStreak = 0;
    		    
	    	    taraMax = Math.max(taraStreak, taraMax);
    		}
    		
    		for(int j=0; j<x; j++){
    		    
    		    neelReads[j] =sc.nextInt();
    		    if (neelReads[j] != 0) {
    		        neelStreak++;
    		    }
    		    else neelStreak = 0;
    		    
    		    neelMax = Math.max(neelStreak, neelMax);
    		}
    		
    		if (taraMax > neelMax) System.out.println("TARA");
    		else if(taraMax < neelMax) System.out.println("NEEL");
    		else System.out.println("DRAW");
		}
    
	}
}
