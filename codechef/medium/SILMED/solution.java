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
		int y = 0;
		int z = 0; 
		
		if(sc.hasNextInt()){
		    x = sc.nextInt();
		    y = sc.nextInt();
		    z = sc.nextInt();
		}
		
		int first = Integer.MAX_VALUE, second =Integer.MAX_VALUE;
		
		int[] arr = {x,y,z};
		
		for(int i=0; i<3; i++){
		    
    		if(arr[i] < first){
    		    second = first;
    		    first = arr[i];
    		} else if(arr[i] < second){
    		    second=arr[i];
    		}
		}
		
		System.out.println(second);
    
	}
}
