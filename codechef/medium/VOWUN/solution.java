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
		
		int t = 0;
		int n = 0;
		int k = 0;
		String s = "";
		
		if(sc.hasNextInt()){
		    t = sc.nextInt();
		}
		
		while(t-- > 0){
		    
    	    n = sc.nextInt();
    	    k = sc.nextInt();
    		sc.nextLine();
    		s = sc.nextLine();
    		
    		List<Integer> vowels = new ArrayList<>();
    		
    		for(int i=0; i<s.length(); i++){
    		    if( s.charAt(i) == 'a' || s.charAt(i) == 'e' ||
        		    s.charAt(i) == 'i' || s.charAt(i) == 'o' || s.charAt(i) == 'u')
        		    {
    		            vowels.add(i);
    		        }
    		}
    		
    		long ans = 1;
    		for(int j=k; j<vowels.size(); j+=k){
    		    
    		    int cuts = vowels.get(j) - vowels.get(j-1);
    		    ans = ((ans * cuts) % 1000000007);
    		}
    		
    		System.out.println(ans);
        
		}
	}
}
