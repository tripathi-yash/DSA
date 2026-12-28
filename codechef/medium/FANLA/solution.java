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
		
	
		int n = sc.nextInt();
		int[] arr = new int[n];
		
		for(int i=0; i<n; i++){
		    arr[i] = sc.nextInt();
		}
		
		HashMap<Integer, int[]> tracker = new HashMap<>();
		
		for(int i=0; i<n; i++){
		    
		    if(!tracker.containsKey(arr[i])){
		        int[] temp = new int[2];
		        temp[0] = temp[1] = i;
		        tracker.put(arr[i],temp);
		    }
		    else{
		        int[] temp = tracker.get(arr[i]);
		        temp[1] = i;
		    }
		}
		
		long sum = 0;
		for(int[] val : tracker.values()){
		    sum += Math.abs(val[0]-val[1]);
		}
	    
	    System.out.println(sum);
	}
}
