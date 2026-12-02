import java.util.*;
import java.lang.*;
import java.io.*;

class Codechef
{
    public static boolean serve(int x, int y, int z){
        return !((x < 35) || (y < 35) || (z < 35)) && (x + y + z >= 120);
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
		
		System.out.println(serve(x,y,z)? "PASS" : "FAIL");
    
	}
}
